package X;

import Y.ACallableS25S1100000_42;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.guide.ImOpenPushTipDialog;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImShowFriendRemindOpenPushExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideScene;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15IN, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15IN {
    public static String LIZJ(Message message) {
        BaseContent baseContent;
        Integer numValueOf;
        SystemContent systemContent;
        String direction;
        boolean z = true;
        if (message.getMsgType() != 1) {
            z = false;
        }
        if (!z) {
            return null;
        }
        if (message.getContentObj() == null) {
            message.setContentObj(C574440MYd.LIZ(message, null));
        }
        Object contentObj = message.getContentObj();
        if (!(contentObj instanceof SystemContent) || (baseContent = (BaseContent) contentObj) == null || (numValueOf = Integer.valueOf(baseContent.getType())) == null || numValueOf.intValue() != 132) {
            return null;
        }
        Object contentObj2 = message.getContentObj();
        if (!(contentObj2 instanceof SystemContent) || (systemContent = (SystemContent) contentObj2) == null || (direction = systemContent.getDirection()) == null) {
            return "res";
        }
        return direction;
    }

    public static void LIZIZ(String str, String str2) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "chat");
        c1849320y7D.LJJIFFI("event_type", str);
        c1849320y7D.LJJIFFI("guide_type", "modal_view");
        c1849320y7D.LJJIFFI("selection_type", "only_friend");
        c1849320y7D.LJJIFFI("show_reason", "friend_push_open_remind");
        c1849320y7D.LJJIFFI("related_action", "enter_chat");
        if (Intrinsics.areEqual(str, "show_failed")) {
            c1849320y7D.LJJIFFI("failed_reason", str2);
        }
        C1866710yZG.LJFF("out_app_notify_guide", c1849320y7D.builder());
    }

    public final boolean LIZ(boolean z, SessionInfo sessionInfo) {
        IMUser singleChatFromUser;
        boolean z2;
        Object objValueOf = null;
        if (sessionInfo != null && sessionInfo.isSingleChat()) {
            if (ImShowFriendRemindOpenPushExperiment.LIZ()) {
                if (sessionInfo.isSingleChat() && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null && singleChatFromUser.getFollowStatus() == 2) {
                    if (C0HDD.LIZJ(C1740710vI2.LIZJ())) {
                        IMLog.LIZJ("skip by Notification has enable");
                        if (ImShowFriendRemindOpenPushExperiment.LIZ()) {
                            ImTask.callInBackground("ImOpenPushTipDialog_tryLogRemindShowFailed", new ACallableS25S1100000_42(sessionInfo, "unknown", 1));
                        }
                    } else {
                        if (!z) {
                            IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
                            AbstractC1714740uc9 abstractC1714740uc9LJ = ImPreloadHelper.LJ(sessionInfo.getChatRoomId(), 0L, sessionInfo.getConversationId());
                            if (abstractC1714740uc9LJ == null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("skip by messageModel = null, ");
                                sb.append(sessionInfo.toString());
                                IMLog.LIZJ(StringBuilderCache.release(sb));
                                return false;
                            }
                            List<Message> listLIZLLL = abstractC1714740uc9LJ.LIZLLL();
                            if (listLIZLLL.size() > 20 && (listLIZLLL = listLIZLLL.subList(0, 20)) == null) {
                                z2 = false;
                            } else {
                                z2 = false;
                                for (Message message : listLIZLLL) {
                                    if (!message.isRecalled() && message.getMsgType() == 1) {
                                        ImOpenPushTipDialog.Companion.getClass();
                                        String strLIZJ = LIZJ(message);
                                        if (IMExtensionsKt.isNonNullOrEmpty(strLIZJ)) {
                                            if (C470940ISb.LIZ()) {
                                                C559610LqO.LIZJ(message);
                                            }
                                            if (Intrinsics.areEqual(strLIZJ, "inv")) {
                                                z2 = true;
                                            }
                                        }
                                    }
                                }
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("skip by need: ");
                            sb2.append(z2);
                            sb2.append(" ?, ");
                            if (listLIZLLL != null) {
                                objValueOf = Integer.valueOf(listLIZLLL.size());
                            }
                            sb2.append(objValueOf);
                            IMLog.LIZJ(StringBuilderCache.release(sb2));
                            if (!z2) {
                                return false;
                            }
                        }
                        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
                        PushGuideScene pushGuideScene = PushGuideScene.CHAT;
                        pushGuideManager.getClass();
                        return PushGuideManager.LIZLLL("push_remind_dialog", true, pushGuideScene, false);
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("skip by sessionInfo,");
                    sb3.append(Boolean.valueOf(sessionInfo.isSingleChat()));
                    sb3.append(", ");
                    IMUser singleChatFromUser2 = sessionInfo.getSingleChatFromUser();
                    if (singleChatFromUser2 != null) {
                        objValueOf = Integer.valueOf(singleChatFromUser2.getFollowStatus());
                    }
                    sb3.append(objValueOf);
                    IMLog.LIZJ(StringBuilderCache.release(sb3));
                    IMUser singleChatFromUser3 = sessionInfo.getSingleChatFromUser();
                    if ((singleChatFromUser3 == null || singleChatFromUser3.getFollowStatus() != 2) && ImShowFriendRemindOpenPushExperiment.LIZ()) {
                        ImTask.callInBackground("ImOpenPushTipDialog_tryLogRemindShowFailed", new ACallableS25S1100000_42(sessionInfo, "unknown", 1));
                        return false;
                    }
                }
            }
            return false;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("canShowRemindPushDialog skip by sessionInfo: ");
        if (sessionInfo != null) {
            objValueOf = Boolean.valueOf(sessionInfo.isSingleChat());
        }
        sb4.append(objValueOf);
        IMLog.LIZJ(StringBuilderCache.release(sb4));
        return false;
    }
}
