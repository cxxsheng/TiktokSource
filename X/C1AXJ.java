package X;

import Y.AObjectS139S0300000_46;
import Y.AObjectS96S0200000_46;
import android.content.Intent;
import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.fund.redpacket.settings.IMRedPacketCoverConfig;
import com.ss.android.ugc.aweme.fund.transfer.TransferReceiveActivity;
import com.ss.android.ugc.aweme.fund.transfer.def.TransferDetailStatus;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferDetailResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferReceiveParams;
import com.ss.android.ugc.aweme.fund.transfer.viewmodel.TransferReceiveViewModel;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AXJ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AXJ {
    public static int LIZ = 3;

    public static void LIZ(Message chatMessage, String orderNo, String teaSource) {
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        Intrinsics.checkNotNullParameter(orderNo, "orderNo");
        Intrinsics.checkNotNullParameter(teaSource, "teaSource");
        C1440650nU4 c1440650nU4 = new C1440650nU4(IMRedPacketCoverConfig.LIZ().getSplitBillDetailSchema());
        c1440650nU4.LIZLLL("conversation_id", chatMessage.getConversationId());
        c1440650nU4.LIZLLL("client_msg_id", chatMessage.getUuid());
        c1440650nU4.LIZLLL("tea_source", teaSource);
        c1440650nU4.LIZLLL("split_bill_order_no", orderNo);
        c1440650nU4.LIZLLL("caijing_sdk_version", TTCJPayUtils.Companion.getInstance().getSDKVersion());
        C1726060uuP.LIZIZ(c1440650nU4.LJ(), "transfer_h5");
    }

    public static void LIZIZ(final FragmentActivity ctx, final Message message, final String orderNo, final String teaSource, String str, final String entrance, final NextLiveData nextLiveData) {
        String conversationId;
        final String conversationId2 = str;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(orderNo, "orderNo");
        Intrinsics.checkNotNullParameter(teaSource, "teaSource");
        Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        try {
            LIZ = 3;
            final TransferReceiveViewModel transferReceiveViewModel = (TransferReceiveViewModel) ViewModelProviders.of(ctx).get(TransferReceiveViewModel.class);
            transferReceiveViewModel.al1().observe(ctx, new Observer<TransferDetailResponse>() { // from class: X.1AX4
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) throws Resources.NotFoundException {
                    boolean z;
                    String conversationId3;
                    TransferDetailResponse transferDetailResponse = (TransferDetailResponse) obj;
                    NextLiveData<Boolean> nextLiveData2 = nextLiveData;
                    if (nextLiveData2 != null) {
                        nextLiveData2.setValue(Boolean.FALSE);
                    }
                    if (transferDetailResponse != null && transferDetailResponse.isValid()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("receiveTransfer failed: ");
                        sb.append(transferDetailResponse);
                        C0MRZ.LIZIZ("TransferOpenUtils", StringBuilderCache.release(sb));
                        C1298250jmO.LIZ(ctx, C23435090c.LIZJ(R.string.__res_0x7f1147bb));
                        transferReceiveViewModel.al1().removeObserver(this);
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("openTransfer: ");
                    sb2.append(transferDetailResponse);
                    C0MRZ.LIZ("TransferOpenUtils", StringBuilderCache.release(sb2));
                    int transferStatus = transferDetailResponse.getTransferStatus();
                    if (transferStatus == TransferDetailStatus.STATUS_UNKNOWN.getValue()) {
                        int i = C1AXJ.LIZ;
                        C1AXJ.LIZ = i - 1;
                        if (i > 0) {
                            TransferReceiveViewModel transferReceiveViewModel2 = transferReceiveViewModel;
                            String str2 = orderNo;
                            transferDetailResponse.isGroup();
                            transferReceiveViewModel2.dl1(str2);
                            return;
                        }
                        String bizMsg = transferDetailResponse.getBizMsg();
                        if (!StringUtilsKt.isNonNullOrEmpty(bizMsg) || bizMsg == null) {
                            bizMsg = C23435090c.LIZJ(R.string.__res_0x7f1147ba);
                        }
                        C1298250jmO.LIZ(ctx, bizMsg);
                        transferReceiveViewModel.al1().removeObserver(this);
                        return;
                    }
                    if (transferStatus != TransferDetailStatus.STATUS_NEW.getValue() && transferStatus != TransferDetailStatus.STATUS_SUCCESS.getValue() && transferStatus != TransferDetailStatus.STATUS_REFUSED.getValue() && transferStatus != TransferDetailStatus.STATUS_OVERDUE.getValue()) {
                        String bizMsg2 = transferDetailResponse.getBizMsg();
                        if (!StringUtilsKt.isNonNullOrEmpty(bizMsg2) || bizMsg2 == null) {
                            bizMsg2 = C23435090c.LIZJ(R.string.__res_0x7f1147ba);
                        }
                        C1298250jmO.LIZ(ctx, bizMsg2);
                        transferReceiveViewModel.al1().removeObserver(this);
                        return;
                    }
                    transferReceiveViewModel.al1().removeObserver(this);
                    Message message2 = message;
                    if (message2 == null || (conversationId3 = message2.getConversationId()) == null) {
                        conversationId3 = conversationId2;
                    }
                    TransferReceiveParams transferReceiveParams = new TransferReceiveParams(conversationId3, orderNo);
                    Message message3 = message;
                    String teaSource2 = teaSource;
                    String str3 = entrance;
                    transferReceiveParams.setChatMessage(message3);
                    transferReceiveParams.setDetailResponse(transferDetailResponse);
                    if (teaSource2.length() == 0) {
                        teaSource2 = transferDetailResponse.getTeaSource();
                        if (teaSource2.length() == 0) {
                            teaSource2 = "babus";
                        }
                    }
                    transferReceiveParams.setTeaSource(teaSource2);
                    transferReceiveParams.setEntrance(str3);
                    FragmentActivity context = ctx;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intent intent = new Intent(context, (Class<?>) TransferReceiveActivity.class);
                    intent.putExtra("params", transferReceiveParams);
                    TransferReceiveActivity.g = transferReceiveParams.getChatMessage();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                }
            });
            ((NextLiveData) transferReceiveViewModel.c.getValue()).observe(ctx, new AObjectS139S0300000_46(nextLiveData, ctx, transferReceiveViewModel, 3));
            if (nextLiveData != null) {
                nextLiveData.setValue(Boolean.TRUE);
            } else {
                transferReceiveViewModel.Zk1().observe(ctx, new AObjectS96S0200000_46(new LoadingDialog(ctx), transferReceiveViewModel, 6));
            }
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            if (message != null && (conversationId = message.getConversationId()) != null) {
                conversationId2 = conversationId;
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId2);
            if (conversationLJII != null) {
                conversationLJII.isGroupChat();
            }
            transferReceiveViewModel.dl1(orderNo);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.tra.ut.tra49", "optra3", "java/lang/Throwable", ProfileManager.VERSION);
            if (nextLiveData != null) {
                nextLiveData.setValue(Boolean.FALSE);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openTransfer exception: ");
            sb.append(th.getMessage());
            C0MRZ.LIZIZ("TransferOpenUtils", StringBuilderCache.release(sb));
        }
    }
}
