package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush.ImContinuesChatOpenPushTipDialog;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.strategy.OpenPushContinuesChatStrategy;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideScene;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Hs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20537315Hs {
    public static void LIZIZ(String str, String str2, String str3) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "chat");
        c1849320y7D.LJJIFFI("event_type", str);
        c1849320y7D.LJJIFFI("guide_type", "modal_view");
        c1849320y7D.LJJIFFI("selection_type", "only_friend");
        c1849320y7D.LJJIFFI("show_reason", str2);
        c1849320y7D.LJJIFFI("related_action", "enter_chat");
        if (Intrinsics.areEqual(str, "show_failed")) {
            c1849320y7D.LJJIFFI("failed_reason", str3);
        }
        C1866710yZG.LJFF("out_app_notify_guide", c1849320y7D.builder());
    }

    public static boolean LIZ(C20537315Hs c20537315Hs, Context context, SessionInfo sessionInfo) {
        Boolean boolValueOf;
        IMUser singleChatFromUser;
        IMUser singleChatFromUser2;
        c20537315Hs.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        String str = ImContinuesChatOpenPushTipDialog.pushGuideTag;
        PushGuideScene pushGuideScene = PushGuideScene.CHAT;
        DefaultIMOpenPushService.LJIILIIL().LIZ();
        pushGuideManager.getClass();
        if (!PushGuideManager.LIZLLL(str, true, pushGuideScene, false)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ImContinuesChatOpenPushTipDialog.logTag);
            sb.append(' ');
            sb.append(ImContinuesChatOpenPushTipDialog.TAG);
            sb.append(" PushGuideManager can not show ");
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return false;
        }
        if (sessionInfo != null && sessionInfo.isSingleChat() && (singleChatFromUser2 = sessionInfo.getSingleChatFromUser()) != null && singleChatFromUser2.getFollowStatus() == 2) {
            OpenPushContinuesChatStrategy.LIZ.getClass();
            if (!C20537715Hw.LIZIZ(sessionInfo).LIZ(context, sessionInfo)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(ImContinuesChatOpenPushTipDialog.logTag);
                sb2.append(' ');
                sb2.append(ImContinuesChatOpenPushTipDialog.TAG);
                sb2.append(" continues chat strategy not allow show");
                IMLog.LIZ(StringBuilderCache.release(sb2));
                return false;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(ImContinuesChatOpenPushTipDialog.logTag);
            sb3.append(' ');
            sb3.append(ImContinuesChatOpenPushTipDialog.TAG);
            sb3.append(" can Show Remind Push Dialog ");
            IMLog.LIZ(StringBuilderCache.release(sb3));
            return true;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(ImContinuesChatOpenPushTipDialog.logTag);
        sb4.append(' ');
        sb4.append(ImContinuesChatOpenPushTipDialog.TAG);
        sb4.append(" skip by sessionInfo,");
        Integer numValueOf = null;
        if (sessionInfo != null) {
            boolValueOf = Boolean.valueOf(sessionInfo.isSingleChat());
        } else {
            boolValueOf = null;
        }
        sb4.append(boolValueOf);
        sb4.append(", ");
        if (sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null) {
            numValueOf = Integer.valueOf(singleChatFromUser.getFollowStatus());
        }
        sb4.append(numValueOf);
        IMLog.LIZJ(StringBuilderCache.release(sb4));
        return false;
    }
}
