package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ActionInfoType;
import com.bytedance.im.core.proto.ActionPlatform;
import com.bytedance.im.core.proto.ImActionInfo;
import com.bytedance.im.core.proto.LocationType;
import com.bytedance.im.core.proto.UserActionType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.onecard.model.ImOneCardViewContent;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImServiceMedicalChatExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImServiceMedicalChatLyncCardConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v1E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1730290v1E {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(final UserActionType actionType, List<ImActionInfo> actions, final Conversation conversation, final ListLogicApi listLogicApi) {
        ActionPlatform actionPlatform;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(listLogicApi, "listLogicApi");
        boolean z = false;
        for (final ImActionInfo imActionInfo : actions) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("action:");
            sb.append(imActionInfo);
            IMLog.LIZ(StringBuilderCache.release(sb));
            String str4 = null;
            if (Intrinsics.areEqual(imActionInfo.is_v2, Boolean.TRUE)) {
                LocationType locationType = imActionInfo.type;
                if (locationType != null) {
                    int i = C1730300v1F.LIZ[locationType.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
                            QmiHandler.setName2(transmitHandler, "UserActionDealer_doCommandOf");
                            transmitHandler.postDelayed(new Runnable() { // from class: X.0uvx
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z2;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    IMKevaConfig.Companion.getClass();
                                    if (jCurrentTimeMillis - C1750190vXK.LIZ().getMedicalChatCardInsertTime(conversation.getConversationId()) > ((Number) ImServiceMedicalChatLyncCardConfig.LIZ.getValue()).longValue()) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean zShowBulletCardForMedical = listLogicApi.showBulletCardForMedical();
                                    C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                                    String conversationId = conversation.getConversationId();
                                    c20433414qfLIZ.getClass();
                                    boolean zIsConversationForeground = C20433614qh.LJ().isConversationForeground(conversationId);
                                    IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("medical conv showBulletForMedical ");
                                    sb2.append(zShowBulletCardForMedical);
                                    sb2.append(" meetFrequency ");
                                    sb2.append(z2);
                                    sb2.append("  actionType ");
                                    sb2.append(actionType);
                                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                                    if (zShowBulletCardForMedical && zIsConversationForeground && imActionInfo.action_info_type == ActionInfoType.BulletMsg && z2 && ((Number) ImServiceMedicalChatExp.LIZ.getValue()).intValue() == 1) {
                                        ImActionInfo imActionInfo2 = imActionInfo;
                                        Conversation conversation2 = conversation;
                                        InterfaceC557060LmH.LIZ.getClass();
                                        C0MPA.LIZ();
                                        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                                        builderLIZ.conversation(conversation2);
                                        builderLIZ.msgType(110);
                                        builderLIZ.content(imActionInfo2.action_content);
                                        Message messageBuild = builderLIZ.build();
                                        messageBuild.setMsgStatus(2);
                                        messageBuild.setIndex(conversation2.getLastMessageIndex() + 1);
                                        messageBuild.setOrderIndex(conversation2.getLastMessageOrderIndex() + 1);
                                        CommonExtKt.addMessage(messageBuild, null);
                                        C1750190vXK.LIZ().setMedicalChatCardInsertTime(conversation.getConversationId(), System.currentTimeMillis());
                                    }
                                }
                            }, 100L);
                        }
                    } else {
                        Map<String, String> map = imActionInfo.ext_data;
                        if (map != null) {
                            str4 = map.get("screen_show");
                        }
                        EventBusWrapper.post(new C1729940v0f(new C1730280v1D(imActionInfo, conversation.getConversationId()), Intrinsics.areEqual(ProfileManager.VERSION, str4)));
                        z = true;
                    }
                }
            } else {
                LocationType locationType2 = imActionInfo.type;
                if (locationType2 != null && C1730300v1F.LIZ[locationType2.ordinal()] == 2 && (actionPlatform = imActionInfo.platform) != null && C1730300v1F.LIZIZ[actionPlatform.ordinal()] == 1) {
                    InterfaceC557060LmH.LIZ.getClass();
                    C0MPA.LIZ();
                    Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                    builderLIZ.conversation(conversation);
                    builderLIZ.msgType(9984);
                    ImOneCardViewContent imOneCardViewContent = new ImOneCardViewContent();
                    imOneCardViewContent.setType(998401);
                    Map<String, String> map2 = imActionInfo.ext_data;
                    if (map2 != null) {
                        str = map2.get("width");
                    } else {
                        str = null;
                    }
                    imOneCardViewContent.setWidth(str);
                    Map<String, String> map3 = imActionInfo.ext_data;
                    if (map3 != null) {
                        str2 = map3.get("height");
                    } else {
                        str2 = null;
                    }
                    imOneCardViewContent.setHeight(str2);
                    Map<String, String> map4 = imActionInfo.ext_data;
                    if (map4 != null) {
                        str3 = map4.get("hint");
                    } else {
                        str3 = null;
                    }
                    imOneCardViewContent.setDescription(str3);
                    imOneCardViewContent.setSchema(imActionInfo.schema);
                    builderLIZ.content(GsonUtil.LJIIJJI(imOneCardViewContent));
                    Message messageBuild = builderLIZ.build();
                    messageBuild.setMsgStatus(5);
                    C1736770vBg.LIZ(messageBuild, null, null, null);
                }
            }
        }
        return z;
    }
}
