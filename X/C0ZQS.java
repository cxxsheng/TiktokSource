package X;

import Y.AObjectS160S0100000_22;
import android.view.View;
import android.view.ViewParent;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.extrarender.ExtraRenderView;
import com.bytedance.android.livesdk.player.extrarender.RevenueExtraRenderController;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS296S0300000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0ZQS, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZQS {
    public final RevenueExtraRenderController LIZ;
    public final AObjectS160S0100000_22 LIZIZ;
    public final String LIZJ;

    public C0ZQS(RevenueExtraRenderController controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = controller;
        this.LIZIZ = new AObjectS160S0100000_22(this, 133);
        this.LIZJ = "\\\"ver\\\":15";
    }

    public static C0ZPO LIZ(C0ZQS c0zqs, JSONObject jSONObject) {
        double dOptDouble = jSONObject.optDouble("x");
        double dOptDouble2 = jSONObject.optDouble("y");
        double dOptDouble3 = jSONObject.optDouble("w");
        double dOptDouble4 = jSONObject.optDouble("h");
        if (SetsKt__SetsKt.setOf((Object[]) new Double[]{Double.valueOf(dOptDouble), Double.valueOf(dOptDouble2), Double.valueOf(dOptDouble3), Double.valueOf(dOptDouble4)}).contains(Double.valueOf(Double.NaN))) {
            return null;
        }
        return new C0ZPO((float) dOptDouble, (float) dOptDouble2, (float) dOptDouble3, (float) dOptDouble4);
    }

    public final boolean LIZJ(C0ZPO c0zpo, C0ZPO c0zpo2) {
        ViewParent parent;
        View selfView;
        if (c0zpo == null || c0zpo.LIZ != c0zpo2.LIZ || c0zpo.LIZIZ != c0zpo2.LIZIZ || c0zpo.LIZLLL != c0zpo2.LIZLLL || c0zpo.LIZJ != c0zpo2.LIZJ) {
            return true;
        }
        C0ZQU c0zqu = (C0ZQU) this.LIZ.LJIIIIZZ.getValue();
        IRenderView renderView = c0zqu.LIZ.LIZIZ.getRenderView();
        ViewParent parent2 = null;
        if (renderView != null && (selfView = renderView.getSelfView()) != null) {
            parent = selfView.getParent();
        } else {
            parent = null;
        }
        if (!c0zqu.LIZJ) {
            if (parent != null) {
                ExtraRenderView extraRenderView = c0zqu.LIZIZ;
                if (extraRenderView != null) {
                    parent2 = extraRenderView.getParent();
                }
                if (!Intrinsics.areEqual(parent2, parent)) {
                }
            }
            return true;
        }
        return false;
    }

    public static void LIZIZ(C0ZQS c0zqs, String seiInfo) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        int i;
        int i2;
        JSONObject jSONObject3;
        Boolean bool = Boolean.FALSE;
        Intrinsics.checkNotNullParameter(seiInfo, "seiInfo");
        try {
            ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
            if (iLivePlayerHostServiceHostService == null || (jSONObject = iLivePlayerHostServiceHostService.readSeiJsonCache(seiInfo)) == null) {
                jSONObject = new JSONObject(seiInfo);
            }
            jSONObject2 = new JSONObject(JSONObjectProtectorUtils.getString(jSONObject, "app_data"));
            JSONObject jSONObject4 = new JSONObject(JSONObjectProtectorUtils.getString(jSONObject2, "anchor_interact_info"));
            i = JSONObjectProtectorUtils.getInt(jSONObject4, "layout_type");
            i2 = JSONObjectProtectorUtils.getInt(jSONObject4, "is_horizontal");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ext7.rev13", "chseival", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (new JSONArray(JSONObjectProtectorUtils.getString(jSONObject2, "grids")).length() > 2) {
            c0zqs.LIZ.LJJIII();
            return;
        }
        if (i == 2 && i2 == 1) {
            try {
                ILivePlayerHostService iLivePlayerHostServiceHostService2 = LivePlayerService.INSTANCE.hostService();
                if (iLivePlayerHostServiceHostService2 == null || (jSONObject3 = iLivePlayerHostServiceHostService2.readSeiJsonCache(seiInfo)) == null) {
                    jSONObject3 = new JSONObject(seiInfo);
                }
                JSONObject jSONObject5 = new JSONObject(JSONObjectProtectorUtils.getString(jSONObject3, "app_data"));
                C0ZQV c0zqv = new C0ZQV();
                JSONObject jSONObject6 = new JSONObject(JSONObjectProtectorUtils.getString(jSONObject5, "game_clip"));
                JSONObject jSONObject7 = new JSONObject(JSONObjectProtectorUtils.getString(jSONObject5, "camera_clip"));
                c0zqv.LIZ = LIZ(c0zqs, jSONObject6);
                c0zqv.LIZIZ = LIZ(c0zqs, jSONObject7);
                C903550ZPy.LJ(0L, false, false, new ALambdaS296S0300000_22(c0zqs, c0zqv, bool, 42), 7);
                return;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.pl.ext7.rev13", "hseicroms", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        c0zqs.LIZ.LJJIII();
    }
}
