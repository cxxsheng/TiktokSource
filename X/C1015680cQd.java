package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cQd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015680cQd implements InterfaceC1912670zlO {
    public static final C1015680cQd LIZ = new C1015680cQd();

    @Override // X.InterfaceC1912670zlO
    public final Integer LIZ() {
        return Integer.valueOf(R.id.t_u);
    }

    public final String LIZJ(DitoFragment ditoFragment) {
        return HostServiceUtilsKt.LJIIL().LJIL(ditoFragment);
    }

    public final void LIZLLL(DitoFragment ditoFragment) {
        if (ditoFragment != null) {
            HostServiceUtilsKt.LJIIL().LJIILL(ditoFragment, null, null);
        }
    }

    public final String LIZIZ(DitoFragment ditoFragment) {
        C1015670cQc c1015670cQcLJIJJ;
        if (ditoFragment != null && (c1015670cQcLJIJJ = HostServiceUtilsKt.LJIIL().LJIJJ(ditoFragment)) != null) {
            return c1015670cQcLJIJJ.LIZIZ;
        }
        return null;
    }

    public final void LJI(DitoFragment ditoFragment, Map map) {
        if (ditoFragment != null) {
            C1015650cQa.LJIIIZ(ditoFragment, map, null, false);
        }
    }

    public final void LJFF(DitoFragment ditoFragment, JSONObject jSONObject, String str) throws JSONException {
        if (ditoFragment != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            for (Map.Entry<String, Object> entry : C1015650cQa.LJFF(ditoFragment, str).entrySet()) {
                if (entry.getValue() != null) {
                    try {
                        jSONObject.put(entry.getKey(), String.valueOf(entry.getValue()));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.biz.bt.btm3", "senpoie", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            C1015280cPz.LIZLLL("life_service_btm_components_module_show", jSONObject);
        }
    }

    public final boolean LJ(DitoFragment ditoFragment, String btmAb, String str, Map map) {
        Intrinsics.checkNotNullParameter(btmAb, "btmAb");
        if (ditoFragment != null) {
            return C1015650cQa.LJIIIIZZ(btmAb, str, ditoFragment, map);
        }
        return false;
    }
}
