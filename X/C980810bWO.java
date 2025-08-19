package X;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.DslExtKt;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyPendantStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0bWO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980810bWO {
    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r6, java.lang.String r7, com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyPendantStruct r8) {
        /*
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            if (r6 == 0) goto L10
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = X.C979750bUg.LJIIJ(r6)     // Catch: java.lang.Throwable -> L41
            r5.put(r1, r0)     // Catch: java.lang.Throwable -> L41
        L10:
            if (r7 == 0) goto L17
            java.lang.String r0 = "life_homepage_fresh_type"
            r5.put(r0, r7)     // Catch: java.lang.Throwable -> L41
        L17:
            java.lang.String r1 = "tab_city"
            java.lang.String r0 = com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils.LJI()     // Catch: java.lang.Throwable -> L41
            r5.put(r1, r0)     // Catch: java.lang.Throwable -> L41
            if (r8 == 0) goto L3c
            java.lang.String r1 = "activity_id"
            java.lang.String r0 = r8.getActivityId()     // Catch: java.lang.Throwable -> L41
            r5.put(r1, r0)     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = r8.getTrackParams()     // Catch: java.lang.Throwable -> L41
            if (r0 == 0) goto L3c
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L41
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L41
            r0 = 1
            X.C021S.LIZLLL(r5, r1, r0)     // Catch: java.lang.Throwable -> L41
            r0 = r5
            goto L3d
        L3c:
            r0 = 0
        L3d:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L41
            return r5
        L41:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.bi.com.pen1.nea69"
            java.lang.String r2 = "bucomp"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C980810bWO.LIZ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType, java.lang.String, com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyPendantStruct):org.json.JSONObject");
    }

    public final void LIZIZ(final String eventName, final NearbyPageType pageType, final NearbyPendantStruct nearbyPendantStruct, final String feedMode, final Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(feedMode, "feedMode");
        Callable callable = new Callable() { // from class: X.0UoK
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                try {
                    C980810bWO c980810bWO = this.a;
                    NearbyPageType nearbyPageType = pageType;
                    String str = feedMode;
                    NearbyPendantStruct nearbyPendantStruct2 = nearbyPendantStruct;
                    c980810bWO.getClass();
                    JSONObject jSONObjectLIZ = C980810bWO.LIZ(nearbyPageType, str, nearbyPendantStruct2);
                    Map<String, String> map2 = map;
                    if (map2 != null) {
                        for (Map.Entry<String, String> entry : map2.entrySet()) {
                            jSONObjectLIZ.put(entry.getKey(), entry.getValue());
                        }
                    }
                    C1002310c54.LIZLLL(eventName, jSONObjectLIZ);
                    return Unit.INSTANCE;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.com.pen1.NearbyPendantMonitor$report$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    return Unit.INSTANCE;
                }
            }
        };
        Lazy lazy = DslExtKt.LIZ;
        Task.callInBackground(callable);
    }
}
