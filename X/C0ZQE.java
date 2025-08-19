package X;

import Y.AObjectS160S0100000_22;
import com.bytedance.android.livesdk.player.extrarender.ExtraRenderController;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Pair;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ZQE, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZQE {
    public final ExtraRenderController LIZ;
    public C0ZPO LIZIZ;
    public C0ZPO LIZJ;
    public C0ZQF LIZLLL;
    public final AObjectS160S0100000_22 LJ;
    public final AObjectS160S0100000_22 LJFF;
    public final AObjectS160S0100000_22 LJI;
    public final AObjectS160S0100000_22 LJII;
    public final AObjectS160S0100000_22 LJIIIIZZ;
    public final AObjectS160S0100000_22 LJIIIZ;

    public final void LIZJ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        ExtraRenderController extraRenderController = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearLastSeiInfo from ");
        sb.append(reason);
        extraRenderController.LJJ(StringBuilderCache.release(sb), true);
        this.LIZLLL = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public final Pair<C0ZPO, C0ZPO> LIZLLL(C0ZQF renderSeiInfo) {
        C0ZPO c0zpo;
        Intrinsics.checkNotNullParameter(renderSeiInfo, "renderSeiInfo");
        C0ZPO c0zpo2 = null;
        if (renderSeiInfo.LJ == 0) {
            c0zpo = renderSeiInfo.LIZ;
            if (c0zpo == null) {
                c0zpo = new C0ZPO(0.0f, 0.0f, 0.0f, 0.0f);
            }
            if (!renderSeiInfo.LIZJ) {
                c0zpo2 = this.LIZ.LJIIIZ() <= 1 ? renderSeiInfo.LIZIZ : renderSeiInfo.LJI;
            }
        } else {
            c0zpo = renderSeiInfo.LIZIZ;
            if (c0zpo == null) {
                c0zpo = new C0ZPO(0.0f, 0.0f, 0.0f, 0.0f);
            }
            if (!renderSeiInfo.LIZLLL) {
                c0zpo2 = renderSeiInfo.LIZ;
            }
        }
        return new Pair<>(c0zpo, c0zpo2);
    }

    public C0ZQE(ExtraRenderController controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = controller;
        this.LJ = new AObjectS160S0100000_22(this, 120);
        this.LJFF = new AObjectS160S0100000_22(this, 123);
        this.LJI = new AObjectS160S0100000_22(this, 124);
        this.LJII = new AObjectS160S0100000_22(this, 125);
        this.LJIIIIZZ = new AObjectS160S0100000_22(this, BuildConfig.VERSION_CODE);
        this.LJIIIZ = new AObjectS160S0100000_22(this, 122);
    }

    public static C0ZPO LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        double dOptDouble = jSONObject.optDouble("x");
        double dOptDouble2 = jSONObject.optDouble("y");
        double dOptDouble3 = jSONObject.optDouble("w");
        double dOptDouble4 = jSONObject.optDouble("h");
        if (SetsKt__SetsKt.setOf((Object[]) new Double[]{Double.valueOf(dOptDouble), Double.valueOf(dOptDouble2), Double.valueOf(dOptDouble3), Double.valueOf(dOptDouble4)}).contains(Double.valueOf(Double.NaN))) {
            return null;
        }
        return new C0ZPO((float) dOptDouble, (float) dOptDouble2, (float) dOptDouble3, (float) dOptDouble4);
    }

    public static C0ZQF LIZIZ(JSONObject jSONObject) {
        boolean z;
        boolean z2;
        C0ZQF c0zqf = new C0ZQF();
        C0ZPO c0zpoLIZ = LIZ(jSONObject.optJSONObject("game_clip"));
        boolean z3 = true;
        if (c0zpoLIZ != null) {
            c0zpoLIZ.LJ = true;
        } else {
            c0zpoLIZ = null;
        }
        c0zqf.LIZ = c0zpoLIZ;
        c0zqf.LIZIZ = LIZ(jSONObject.optJSONObject("camera_clip"));
        c0zqf.LJ = jSONObject.optInt("display_mode", 0);
        if (jSONObject.optInt("camera_hidden") == 1) {
            z = true;
        } else {
            z = false;
        }
        c0zqf.LIZJ = z;
        if (jSONObject.optInt("game_hidden") == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        c0zqf.LIZLLL = z2;
        String strOptString = jSONObject.optString("game_room_id", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        c0zqf.LJFF = strOptString;
        C0ZPO c0zpoLIZ2 = LIZ(jSONObject.optJSONObject("camera_clip_custom"));
        if (c0zpoLIZ2 == null) {
            c0zpoLIZ2 = c0zqf.LIZIZ;
        }
        c0zqf.LJI = c0zpoLIZ2;
        c0zqf.LJII = jSONObject.optInt("camera_vertical_type", 0);
        c0zqf.LJIIIZ = jSONObject.optInt("camera_horizontal_type", 0);
        c0zqf.LJIIJ = LIZ(jSONObject.optJSONObject("camera_horizontal_position"));
        if (jSONObject.optInt("camera_horizontal_hidden") != 1) {
            z3 = false;
        }
        c0zqf.LJIIIIZZ = z3;
        return c0zqf;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(X.C0ZQE r8, X.C0ZQF r9, boolean r10, boolean r11, org.json.JSONObject r12, int r13) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZQE.LJ(X.0ZQE, X.0ZQF, boolean, boolean, org.json.JSONObject, int):void");
    }
}
