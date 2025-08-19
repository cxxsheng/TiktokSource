package com.bytedance.android.livesdk.dslservice.lynxair;

import X.C2323651Fqi;
import X.C2323751Fqs;
import com.bytedance.android.livesdk.dslservice.util.DSLMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS144S1100000_19;
import kotlin.jvm.internal.ALambdaS8S1000100_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class AirPerformanceMonitor implements IBulletPerfClient {
    public final C2323751Fqs LIZ;

    public AirPerformanceMonitor(C2323751Fqs c2323751Fqs) {
        this.LIZ = c2323751Fqs;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletPerfClient
    public final void onUpdate(JSONObject engineMetrics, JSONObject bulletMetrics) {
        Intrinsics.checkNotNullParameter(engineMetrics, "engineMetrics");
        Intrinsics.checkNotNullParameter(bulletMetrics, "bulletMetrics");
        C2323651Fqi.LIZLLL.LIZ(new ALambdaS903S0100000_19(bulletMetrics, 29));
    }

    @Override // com.bytedance.ies.bullet.core.IBulletPerfClient
    public final void onSetup(JSONObject engineMetrics, JSONObject bulletMetrics) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(engineMetrics, "engineMetrics");
        Intrinsics.checkNotNullParameter(bulletMetrics, "bulletMetrics");
        try {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(bulletMetrics, "duration");
            long j = JSONObjectProtectorUtils.getLong(jSONObject, "schema_convert") + JSONObjectProtectorUtils.getLong(jSONObject, "jsb_register") + JSONObjectProtectorUtils.getLong(jSONObject, "create_lynxview") + JSONObjectProtectorUtils.getLong(jSONObject, "render_template_main");
            C2323751Fqs c2323751Fqs = this.LIZ;
            if (c2323751Fqs == null || (str = c2323751Fqs.LIZ) == null) {
                str = "UnKnow";
            }
            C2323651Fqi c2323651Fqi = C2323651Fqi.LIZLLL;
            c2323651Fqi.LIZ(new ALambdaS144S1100000_19(str, engineMetrics, 1));
            c2323651Fqi.LIZ(new ALambdaS144S1100000_19(str, bulletMetrics, 2));
            c2323651Fqi.LIZ(new ALambdaS8S1000100_19(str, j, 0));
            if (C2323651Fqi.LJI) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("isFirst", str2));
            C2323651Fqi.LJI = false;
            DSLMonitor.LJI(1, C2323651Fqi.LJII, j, mapMapOf);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.dsl1.lyn29.air5", "oset3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletPerfClient
    public final void onUpdate(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        IBulletPerfClient.DefaultImpls.onUpdate(this, jSONObject, jSONObject2, str);
    }
}
