package X;

import Y.ACallableS410S0100000_23;
import android.net.Uri;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.gecko.experiment.NearbyGeckoChannelConfig;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0c2s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1000950c2s {
    public static final C1000950c2s LIZ = new C1000950c2s();

    public static void LIZIZ(NearbyPageType nearbyPageType) {
        Object objCallInBackground;
        Integer numLJII;
        try {
            C989920bl5 c989920bl5 = C989930bl6.LIZ;
            if (c989920bl5 != null && (numLJII = c989920bl5.LJII()) != null && numLJII.intValue() == 1) {
                objCallInBackground = Task.callInBackground(new ACallableS410S0100000_23(nearbyPageType, 31));
            } else {
                LIZJ(nearbyPageType);
                objCallInBackground = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCallInBackground);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas1.ge.mob.nea23", "mneageci", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void LIZJ(NearbyPageType nearbyPageType) {
        Unit unit;
        C1000950c2s c1000950c2s = LIZ;
        try {
            List<String> listLIZ = ((C1000970c2u) NearbyGeckoChannelConfig.LIZIZ.getValue()).LIZ();
            if (listLIZ != null) {
                for (String str : listLIZ) {
                    JSONObject jSONObject = new JSONObject();
                    c1000950c2s.getClass();
                    LIZ(jSONObject, str, nearbyPageType);
                    C1002310c54.LIZLLL("nearby_gecko_coverage_monitor", jSONObject);
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas1.ge.mob.nea23", "mneagecinf20", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZLLL(C1000950c2s c1000950c2s, String schema) throws JSONException {
        c1000950c2s.getClass();
        Intrinsics.checkNotNullParameter(schema, "schema");
        String str = "";
        try {
            String queryParameter = Uri.parse(schema).getQueryParameter("channel");
            if (!TextUtils.isEmpty(queryParameter) && queryParameter != null) {
                str = queryParameter;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas1.ge.mob.nea23", "mneagecrel2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        JSONObject jSONObject = new JSONObject();
        LIZ(jSONObject, str, null);
        jSONObject.put("schema", schema);
        jSONObject.put("is_reload", true);
        C1002310c54.LIZLLL("nearby_gecko_force_cdn_monitor", jSONObject);
    }

    public static void LJ(NearbyPageType nearbyPageType, String channel, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(channel, "channel");
        JSONObject jSONObject = new JSONObject();
        LIZ(jSONObject, channel, nearbyPageType);
        jSONObject.put("success", z);
        C1002310c54.LIZLLL("nearby_gecko_update_monitor", jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(org.json.JSONObject r4, java.lang.String r5, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r6) {
        /*
            X.0c2v r0 = X.C1000980c2v.LIZ
            r0.getClass()
            long r1 = X.C1000980c2v.LJ(r5)
            java.lang.String r3 = X.C1000980c2v.LIZLLL()
            java.lang.String r0 = "channel"
            r4.put(r0, r5)
            java.lang.String r0 = "gecko_id"
            r4.put(r0, r1)
            if (r6 == 0) goto L3d
            int[] r1 = X.C0GAH.LIZ
            int r0 = r6.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L3a
            r0 = 2
            if (r1 == r0) goto L37
            r0 = 3
            if (r1 != r0) goto L3d
            java.lang.String r1 = "enter_single_page"
        L2c:
            java.lang.String r0 = "scene"
            r4.put(r0, r1)
            java.lang.String r0 = "env"
            r4.put(r0, r3)
            return
        L37:
            java.lang.String r1 = "enter_groupon"
            goto L2c
        L3a:
            java.lang.String r1 = "enter_nearby"
            goto L2c
        L3d:
            java.lang.String r1 = "cold_launch"
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1000950c2s.LIZ(org.json.JSONObject, java.lang.String, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType):void");
    }
}
