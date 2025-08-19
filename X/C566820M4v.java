package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M4v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566820M4v {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0083  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.HashMap LIZ(com.ss.android.ugc.aweme.profile.model.User r6) {
        /*
            java.lang.String r3 = "clue_track_params"
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            if (r6 == 0) goto L95
            boolean r0 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L86
            if (r0 != 0) goto L95
            java.util.List r0 = r6.getProfileMobParams()     // Catch: java.lang.Throwable -> L86
            if (r0 == 0) goto L83
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L86
        L19:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L86
            if (r0 == 0) goto L81
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L86
            r0 = r1
            com.ss.android.ugc.aweme.profile.model.ProfileMobBean r0 = (com.ss.android.ugc.aweme.profile.model.ProfileMobBean) r0     // Catch: java.lang.Throwable -> L86
            java.lang.String r0 = r0.getEventKey()     // Catch: java.lang.Throwable -> L86
            boolean r0 = android.text.TextUtils.equals(r0, r3)     // Catch: java.lang.Throwable -> L86
            if (r0 == 0) goto L19
        L30:
            com.ss.android.ugc.aweme.profile.model.ProfileMobBean r1 = (com.ss.android.ugc.aweme.profile.model.ProfileMobBean) r1     // Catch: java.lang.Throwable -> L86
            if (r1 == 0) goto L83
            java.lang.String r1 = r1.getMobParams()     // Catch: java.lang.Throwable -> L86
            if (r1 == 0) goto L83
        L3a:
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L86
            if (r0 != 0) goto L95
            java.lang.Class<java.util.HashMap> r0 = java.util.HashMap.class
            java.lang.Object r1 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L86
            java.lang.String r0 = "fromJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L86
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L86
            java.util.Set r0 = r1.entrySet()     // Catch: java.lang.Throwable -> L86
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Throwable -> L86
        L55:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L86
            if (r0 == 0) goto L95
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Throwable -> L86
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L86
            java.lang.Object r0 = r2.getKey()     // Catch: java.lang.Throwable -> L86
            if (r0 == 0) goto L55
            java.lang.Object r0 = r2.getValue()     // Catch: java.lang.Throwable -> L86
            if (r0 == 0) goto L55
            java.lang.Object r0 = r2.getKey()     // Catch: java.lang.Throwable -> L86
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Throwable -> L86
            java.lang.Object r0 = r2.getValue()     // Catch: java.lang.Throwable -> L86
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L86
            r5.put(r1, r0)     // Catch: java.lang.Throwable -> L86
            goto L55
        L81:
            r1 = 0
            goto L30
        L83:
            java.lang.String r1 = ""
            goto L3a
        L86:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pr.uti.pro119"
            java.lang.String r2 = "gpromparbena"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r4)
        L95:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C566820M4v.LIZ(com.ss.android.ugc.aweme.profile.model.User):java.util.HashMap");
    }

    public static void LIZIZ(String eventName, String enterFrom, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("tab_name", str2);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("sub_tab_name", str3);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("action", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.ProfileMobUtil", "com.ss.android.ugc.aweme.profile.util.ProfileMobUtil", "mobProfileErrorView", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
