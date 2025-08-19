package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ll7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C556340Ll7 implements C10XQ {
    public static final C556340Ll7 LIZ = new C556340Ll7();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0007 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(java.lang.String r1) {
        /*
            int r0 = r1.hashCode()
            switch(r0) {
                case 49: goto L1e;
                case 50: goto L13;
                case 51: goto L8;
                default: goto L7;
            }
        L7:
            return r1
        L8:
            java.lang.String r0 = "3"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            java.lang.String r1 = "off"
            return r1
        L13:
            java.lang.String r0 = "2"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            java.lang.String r1 = "customized"
            return r1
        L1e:
            java.lang.String r0 = "1"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            java.lang.String r1 = "on"
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C556340Ll7.LIZJ(java.lang.String):java.lang.String");
    }

    @Override // X.C10XQ
    public final void LIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "others_homepage");
        eventMapBuilderNewBuilder.appendParam("action_type", "show");
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("new_notification_guide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.reminder.panel.FollowUpdateReminderMobHelper", "com.ss.android.ugc.aweme.following.reminder.panel.FollowUpdateReminderMobHelper", "mobNewGuideDialogShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // X.C10XQ
    public final void LIZIZ(String clickType, String uid) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(uid, "uid");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "others_homepage");
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        eventMapBuilderNewBuilder.appendParam("click_type", clickType);
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("new_notification_guide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.reminder.panel.FollowUpdateReminderMobHelper", "com.ss.android.ugc.aweme.following.reminder.panel.FollowUpdateReminderMobHelper", "mobNewGuideDialogClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(String enterFrom, String clickType, String uid) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(uid, "uid");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        eventMapBuilderNewBuilder.appendParam("click_type", clickType);
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_limit_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.reminder.panel.FollowUpdateReminderMobHelper", "com.ss.android.ugc.aweme.following.reminder.panel.FollowUpdateReminderMobHelper", "mobLimitDialogClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJ(int i, String uid, String enterFrom, String toStatus, String enterMethod) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("anchor_id", uid);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("to_status", LIZJ(toStatus));
        eventMapBuilderNewBuilder.appendParam("is_guide", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_notification_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.reminder.panel.FollowUpdateReminderMobHelper", "com.ss.android.ugc.aweme.following.reminder.panel.FollowUpdateReminderMobHelper", "mobLiveStatusChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }

    public static void LJFF(int i, String uid, String enterFrom, String enterMethod, String str) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("is_guide", i);
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("status", LIZJ(str));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("new_video_notification_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.reminder.panel.FollowUpdateReminderMobHelper", "com.ss.android.ugc.aweme.following.reminder.panel.FollowUpdateReminderMobHelper", "mobPanelShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }

    public static void LJI(int i, String uid, String enterFrom, String enterMethod, String status, String toStatus) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("status", LIZJ(status));
        eventMapBuilderNewBuilder.appendParam("to_status", LIZJ(toStatus));
        eventMapBuilderNewBuilder.appendParam("is_guide", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("new_video_notification_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.reminder.panel.FollowUpdateReminderMobHelper", "com.ss.android.ugc.aweme.following.reminder.panel.FollowUpdateReminderMobHelper", "mobVideoStatusChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }
}
