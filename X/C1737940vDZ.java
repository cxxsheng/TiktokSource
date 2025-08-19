package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.im.fps.ImChatFpsReportUseDropFrameExperiment;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import com.ss.android.ugc.im.fps.ImSessionFpsReportControlSettings;
import com.ss.android.ugc.im.performer.ImReportUseJarvisExperiment;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vDZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737940vDZ extends C1737980vDd {
    public final Function1<Integer, String> LJIIJJI;
    public final C1032750csA LJIIL;

    @Override // X.C1737980vDd
    public final void LIZJ() {
        super.LIZJ();
        if (ImChatFpsReportUseDropFrameExperiment.LIZ()) {
            ImDropMonitor.LJIIJ = true;
        }
    }

    @Override // X.C1737980vDd
    public final void LIZIZ() {
        super.LIZIZ();
        this.LJIIL.LIZLLL();
        if (ImChatFpsReportUseDropFrameExperiment.LIZ()) {
            List<Long> list = ImDropMonitor.LIZ;
            ImDropMonitor.LIZLLL(new AbstractC1738130vDs() { // from class: X.0vDr
                public long LJ;

                {
                    this.LJ = -1L;
                    this.LJ = System.currentTimeMillis();
                }

                @Override // X.AbstractC1738130vDs
                public final void LIZ() {
                    String str;
                    super.LIZ();
                    Map<String, String> map = this.LIZIZ;
                    if (C1738150vDu.LIZIZ) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    map.put("skylight", str);
                    long j = this.LJ;
                    if (j != -1) {
                        long j2 = C1738150vDu.LIZ;
                        if (j2 > 0) {
                            this.LIZIZ.put("wait_duration_bef_scroll", String.valueOf(j - j2));
                            C1738150vDu.LIZ = -1L;
                            this.LJ = -1L;
                        }
                    }
                }
            });
        }
    }

    public final void LIZLLL(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.RecycledViewPool recycledViewPool = recyclerView.getRecycledViewPool();
        Intrinsics.checkNotNullExpressionValue(recycledViewPool, "getRecycledViewPool(...)");
        if (recycledViewPool instanceof C1728870uyw) {
            ((C1728870uyw) recycledViewPool).LIZ = this.LJIIL;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1737940vDZ(FpsTracer fpsTracer) {
        boolean z;
        C16GM c16gmLJJIJLIJ;
        Intrinsics.checkNotNullParameter(fpsTracer, "fpsTracer");
        if (ImReportUseJarvisExperiment.LIZIZ().LIZ() && new SecureRandom().nextInt(1000) < ImReportUseJarvisExperiment.LIZIZ().LJFF()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1866480yYt perfOpt = platformAbility.getPerfOpt();
            platformAbility.getPerfOpt().LJJIZ();
            c16gmLJJIJLIJ = perfOpt.LJJIJLIJ(10502);
        } else {
            c16gmLJJIJLIJ = null;
        }
        super(fpsTracer, "conversation_list", c16gmLJJIJLIJ);
        this.LJIIJJI = null;
        this.LJIIL = new C1032750csA(null);
    }

    @Override // X.C1737980vDd
    public final void LIZ(Map<String, String> params) throws JSONException {
        C1738180vDx c1738180vDxLIZ;
        Object obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Lazy lazy = ImSessionFpsReportControlSettings.LIZ;
        if (RangesKt___RangesKt.random(new IntRange(1, 100), Random.Default) <= ((Number) ImSessionFpsReportControlSettings.LIZ.getValue()).intValue()) {
            C1866520yYx.LIZIZ(params, this.LJFF);
            this.LJFF = null;
            boolean zLJIJJLI = C1748700vUv.LJIJJLI(C0FQE.LIZIZ().getRoleIds());
            String str = ProfileManager.VERSION;
            if (!zLJIJJLI) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            HashMap map = (HashMap) params;
            map.put("is_in_service_mode", obj);
            map.put("b2c_mode", C1717280ugF.LIZ());
            if (!C1754270vdu.LJI().LJIIIIZZ()) {
                str = "0";
            }
            map.put("can_show_enterprise_mode", str);
            JSONObject jSONObjectLIZJ = this.LJIIL.LIZJ();
            for (Map.Entry entry : map.entrySet()) {
                jSONObjectLIZJ.put((String) entry.getKey(), entry.getValue());
            }
            C1866710yZG.LJI("im_tab_fps", jSONObjectLIZJ);
        }
        if (ImChatFpsReportUseDropFrameExperiment.LIZ() && (c1738180vDxLIZ = ImDropMonitor.LIZ()) != null) {
            C1738180vDx.LIZJ(c1738180vDxLIZ, this.LJI);
            c1738180vDxLIZ.LIZIZ();
        }
        C1866710yZG.LJFF("im_detail_fps", params);
    }
}
