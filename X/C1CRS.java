package X;

import android.os.Handler;
import com.bytedance.apm.ApmAgent;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1CRS, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CRS implements C1CRL, C1CRK, InterfaceC1065720djL {
    public static final C1CRS LIZ;
    public static boolean LIZIZ;
    public static C1CRT LIZJ;

    @Override // X.C1CRL
    public final boolean enable() {
        return LIZIZ;
    }

    @Override // X.C1CRL
    public final Handler LJFF() {
        return QExecutor.INSTANCE.main();
    }

    @Override // X.C1CRK
    public final void LJIIIIZZ() {
        C1CRT c1crt = LIZJ;
        if (c1crt != null) {
            c1crt.LJIIIIZZ();
        }
    }

    static {
        C1CRS c1crs = new C1CRS();
        LIZ = c1crs;
        DmtTextView.setSetTextOptimizer(c1crs);
        DmtTextView.setSetTextMonitor(c1crs);
    }

    @Override // X.C1CRL
    public final long LIZLLL() {
        return AnonymousClass0840.LIZ().LIZIZ();
    }

    @Override // X.C1CRK
    public final void LIZ(long j) {
        C1CRT c1crt = LIZJ;
        if (c1crt != null) {
            c1crt.LIZ(j);
        }
    }

    @Override // X.C1CRK
    public final void LIZIZ(long j) {
        C1CRT c1crt = LIZJ;
        if (c1crt != null) {
            c1crt.LIZIZ(j);
        }
    }

    @Override // X.C1CRK
    public final void LIZJ(long j) {
        C1CRT c1crt = LIZJ;
        if (c1crt != null) {
            c1crt.LIZJ(j);
        }
    }

    @Override // X.C1CRK
    public final void LJI(long j) {
        C1CRT c1crt = LIZJ;
        if (c1crt != null) {
            c1crt.LJI(j);
        }
    }

    @Override // X.C1CRK
    public final void LJ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        C1CRT c1crt = LIZJ;
        if (c1crt != null) {
            c1crt.LJ(from);
        }
    }

    @Override // X.InterfaceC1065720djL
    public final void LJII(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LIZIZ = false;
        final C1CRT c1crt = LIZJ;
        if (c1crt != null) {
            QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.1CRU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    Object objValueOf;
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    int i = c1crt.LIZIZ;
                    if (i == 0) {
                        objValueOf = 0;
                    } else {
                        objValueOf = Float.valueOf((i * 1.0f) / (i + r3.LIZJ));
                    }
                    jSONObject.put(Scene.SCENE_SERVICE, c1crt.LIZ);
                    jSONObject.put("ab_enable", AnonymousClass0840.LIZ().LIZ());
                    jSONObject2.put("valid_rate", objValueOf);
                    long j = 1000;
                    jSONObject2.put("set_text_cost", c1crt.LJ / j);
                    jSONObject2.put("on_draw_cost", c1crt.LJFF / j);
                    jSONObject2.put("on_measure_cost", c1crt.LJI / j);
                    jSONObject2.put("on_pre_draw_cost", c1crt.LJII / j);
                    ApmAgent.monitorEvent("dmt_text_cost", jSONObject, jSONObject2, null);
                }
            });
        }
    }

    @Override // X.InterfaceC1065720djL
    public final void LJIIIZ(String scene) {
        C20985083w c20985083wLIZJ;
        ArrayList<String> arrayListLIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (AnonymousClass0840.LIZ().LIZ() == 1 && (c20985083wLIZJ = AnonymousClass0840.LIZ().LIZJ()) != null && (arrayListLIZ = c20985083wLIZJ.LIZ()) != null && arrayListLIZ.contains(scene)) {
            LIZIZ = true;
        }
        C1CRT c1crt = new C1CRT(scene);
        LIZJ = c1crt;
        c1crt.LJIIIIZZ = true;
    }
}
