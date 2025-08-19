package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ePs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092090ePs {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, String eventName, String eventType) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(aweme));
        eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(aweme));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.douplus.DouPlusPopupMobHelper", "com.ss.android.ugc.aweme.commercialize.douplus.DouPlusPopupMobHelper", "event", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r8, java.lang.String r9, java.lang.String r10) {
        /*
            java.lang.String r0 = "eventName"
            r4 = r9
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "eventType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "enter_from"
            r2.appendParam(r0, r10)
            java.lang.String r1 = "group_id"
            java.lang.String r0 = X.C16EO.LIZIZ(r8)
            r2.appendParam(r1, r0)
            java.lang.String r1 = "author_id"
            java.lang.String r0 = X.C16EO.LIZJ(r8)
            r2.appendParam(r1, r0)
            java.lang.String r0 = "target_step"
            r3 = 1
            r2.appendParam(r0, r3)
            java.lang.String r1 = "dou_plus_medium"
            java.lang.String r0 = "popover"
            r2.appendParam(r1, r0)
            java.lang.String r1 = "dou_plus_entrance_type"
            r0 = 0
            r2.appendParam(r1, r0)
            java.lang.String r0 = "dou_plus_entrance_level"
            r2.appendParam(r0, r3)
            java.lang.String r0 = "dou_plus_referer"
            r2.appendParam(r0, r10)
            boolean r0 = X.C21629519e6.LJJJJLL(r8)
            if (r0 == 0) goto L7f
            java.lang.String r1 = "my_group"
        L4b:
            java.lang.String r0 = "dou_plus_serving_type"
            r2.appendParam(r0, r1)
            if (r8 == 0) goto L7c
            int r0 = r8.getAwemeType()
            if (r0 != 0) goto L71
            java.lang.String r1 = "video"
        L5a:
            java.lang.String r0 = "dou_plus_order_type"
            r2.appendParam(r0, r1)
            java.util.Map r5 = r2.builder()
            java.lang.String r6 = "com.ss.android.ugc.aweme.commercialize.douplus.DouPlusPopupMobHelper"
            java.lang.String r7 = "com.ss.android.ugc.aweme.commercialize.douplus.DouPlusPopupMobHelper"
            java.lang.String r8 = "eventWithExtraParams"
            java.lang.String r9 = "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
            return
        L71:
            int r1 = r8.getAwemeType()
            r0 = 68
            if (r1 != r0) goto L7c
            java.lang.String r1 = "photo"
            goto L5a
        L7c:
            java.lang.String r1 = "undefine"
            goto L5a
        L7f:
            java.lang.String r1 = "other_group"
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1092090ePs.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String):void");
    }
}
