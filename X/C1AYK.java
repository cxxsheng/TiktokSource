package X;

import Y.AObjectS34S1300000_46;
import Y.AObjectS70S0200000_13;
import Y.AObjectS83S0200000_28;
import Y.AObjectS88S0200000_34;
import Y.AObjectS96S0200000_46;
import android.app.Activity;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.fund.redpacket.model.PromotionStatus;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketPreConsultResponse;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.api.VideoRedPacketApi;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketChatViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AYK, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AYK {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity fragmentActivity) {
        RedPacketChatViewModel redPacketChatViewModelLIZ = C1733990v7C.LIZ(fragmentActivity);
        if (redPacketChatViewModelLIZ != null) {
            Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type android.app.Activity");
            redPacketChatViewModelLIZ.al1().observe(fragmentActivity, new AObjectS96S0200000_46(new LoadingDialog(fragmentActivity), redPacketChatViewModelLIZ, 4));
        }
    }

    public static boolean LIZLLL(FragmentActivity ctx, Message chatMessage, String orderNumber) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
        String conversationId = chatMessage.getConversationId();
        redPacketUtils.getClass();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (conversationLJII != null && conversationLJII.isGroupChat() && !conversationLJII.isMember()) {
            DuxToast.showText(ctx, R.string.__res_0x7f11488a);
            C0MRZ.LIZIZ("RedPacketOpenUtils", "isNotMember");
            return false;
        }
        RedPacketChatViewModel redPacketChatViewModelLIZ = C1733990v7C.LIZ(ctx);
        if (redPacketChatViewModelLIZ != null) {
            ((LiveData) redPacketChatViewModelLIZ.f.getValue()).observe(ctx, new AObjectS34S1300000_46(redPacketChatViewModelLIZ, ctx, orderNumber, chatMessage, 0));
            ((LiveData) redPacketChatViewModelLIZ.g.getValue()).observe(ctx, new AObjectS83S0200000_28(ctx, redPacketChatViewModelLIZ, 8));
            LIZ(ctx);
            redPacketChatViewModelLIZ.Yk1(orderNumber, chatMessage.getConversationId());
        }
        return true;
    }

    public static void LIZJ(FragmentActivity ctx, Message chatMessage, String orderNumber, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        LIZ(ctx);
        RedPacketChatViewModel redPacketChatViewModelLIZ = C1733990v7C.LIZ(ctx);
        if (redPacketChatViewModelLIZ != null) {
            IMExtKt.LJIIJ((LiveData) redPacketChatViewModelLIZ.d.getValue(), ctx, new AObjectS34S1300000_46(ctx, chatMessage, orderNumber, sessionInfo, 1));
            IMExtKt.LJIIJ((LiveData) redPacketChatViewModelLIZ.e.getValue(), ctx, new AObjectS88S0200000_34(ctx, chatMessage, 2));
            redPacketChatViewModelLIZ.Zk1(orderNumber, chatMessage.getConversationId());
        }
    }

    public static void LIZIZ(FragmentActivity activity, Message message, String orderNo, int i, Function2 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(orderNo, "orderNo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (orderNo.length() > 0) {
            VideoRedPacketApi.Companion companion = VideoRedPacketApi.LIZ;
            ALambdaS268S0300000_46 aLambdaS268S0300000_46 = new ALambdaS268S0300000_46((Activity) activity, (Activity) callback, (Function2<? super Boolean, ? super String, Unit>) message, (Message) 20);
            ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4((Activity) activity, 243);
            companion.getClass();
            VideoRedPacketApi.Companion.LIZIZ(i, orderNo, aLambdaS268S0300000_46, aLambdaS888S0100000_4);
        }
    }

    public static void LJ(final FragmentActivity ctx, final Message chatMessage, String orderNumber, final Function1 successCallback, final Function1 errorCallback) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        LIZ(ctx);
        RedPacketChatViewModel redPacketChatViewModelLIZ = C1733990v7C.LIZ(ctx);
        if (redPacketChatViewModelLIZ != null) {
            IMExtKt.LJIIJ((LiveData) redPacketChatViewModelLIZ.h.getValue(), ctx, new Observer() { // from class: X.0v7T
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) throws Resources.NotFoundException {
                    String strLIZJ;
                    String str;
                    RedPacketPreConsultResponse redPacketPreConsultResponse = (RedPacketPreConsultResponse) obj;
                    if (redPacketPreConsultResponse != null && redPacketPreConsultResponse.LJJLIIIJLLLLLLLZ().length() != 0) {
                        int iLJJLIIJ = redPacketPreConsultResponse.LJJLIIJ();
                        if (iLJJLIIJ == PromotionStatus.PROMOTION_ALREADY.getValue()) {
                            str = "opened";
                        } else if (iLJJLIIJ == PromotionStatus.PROMOTION_DUE.getValue()) {
                            str = "expired";
                        } else {
                            str = "unopened";
                        }
                        final Message message = chatMessage;
                        String str2 = message.getLocalExt().get("a:s_awe_red_packet_state");
                        String str3 = message.getLocalExt().get("a:s_awe_red_packet_tea_source");
                        if (!TextUtils.equals(str, str2) || !TextUtils.equals(str3, "share_c2c")) {
                            Map<String, String> localExt = message.getLocalExt();
                            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                            localExt.put("a:s_awe_red_packet_state", str);
                            Map<String, String> localExt2 = message.getLocalExt();
                            Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
                            localExt2.put("a:s_awe_red_packet_tea_source", "share_c2c");
                            MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
                            IRequestListener<Message> iRequestListener = new IRequestListener<Message>() { // from class: X.0v7P
                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onFailure(IMError iMError) {
                                    String statusMsg;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("updateShareRPtMessage failed: ");
                                    if (iMError != null) {
                                        statusMsg = iMError.getStatusMsg();
                                    } else {
                                        statusMsg = null;
                                    }
                                    sb.append(statusMsg);
                                    C0MRZ.LIZIZ("RedPacketOpenUtils", StringBuilderCache.release(sb));
                                }

                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onSuccess(Message message2) {
                                    String uuid = message.getUuid();
                                    Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
                                    EventBusWrapper.post(new C1734130v7Q(uuid));
                                }
                            };
                            UpdateMessageParam.LJIIIIZZ.getClass();
                            UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
                            builder.LIZLLL = true;
                            messageOperatorImplLIZ.LJIILIIL(message, iRequestListener, builder.LIZ());
                        }
                        C1440650nU4 c1440650nU4 = new C1440650nU4(redPacketPreConsultResponse.LJJLIIIJLLLLLLLZ());
                        Message message2 = chatMessage;
                        c1440650nU4.LIZJ("message_id", message2.getMsgId());
                        c1440650nU4.LIZLLL("conversation_id", message2.getConversationId());
                        c1440650nU4.LIZIZ("is_owner", C568800MCl.LJIIIIZZ(message2.getSecSender()) ? 1 : 0);
                        c1440650nU4.LIZJ("from_user_id", message2.getSender());
                        c1440650nU4.LIZLLL("uid", C0FQE.LIZ());
                        C1726060uuP.LIZIZ(c1440650nU4.LJ(), "redpacket_send_page");
                        successCallback.invoke(Integer.valueOf(redPacketPreConsultResponse.LJJLIIJ()));
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("openShareC2CRedPacket failed: ");
                    sb.append(redPacketPreConsultResponse);
                    C0MRZ.LIZIZ("RedPacketOpenUtils", StringBuilderCache.release(sb));
                    if (redPacketPreConsultResponse == null || (strLIZJ = redPacketPreConsultResponse.getBizMsg()) == null || strLIZJ.length() == 0) {
                        strLIZJ = C23435090c.LIZJ(R.string.__res_0x7f1147ba);
                    }
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, ctx, strLIZJ, null, null, 0, false, null, false, 252, null);
                    Function1<String, Unit> function1 = errorCallback;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("openShareC2CRedPacket failed: ");
                    sb2.append(redPacketPreConsultResponse);
                    function1.invoke(StringBuilderCache.release(sb2));
                }
            });
            IMExtKt.LJIIJ((LiveData) redPacketChatViewModelLIZ.i.getValue(), ctx, new AObjectS70S0200000_13(ctx, errorCallback, 4));
            redPacketChatViewModelLIZ.el1(orderNumber, chatMessage.getConversationId());
        }
    }
}
