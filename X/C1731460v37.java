package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0v37, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731460v37 implements InterfaceC2248221CsL {
    public final String LIZ;
    public final RecyclerView LIZIZ;
    public final Function1<Integer, String> LIZJ;
    public String LIZLLL;
    public String LJ;
    public final C1032750csA LJFF;

    public final InterfaceC1728800uyp LIZIZ() {
        if (this.LIZIZ != null) {
            return PlatformAbility.LIZIZ.getPerfOpt().LJJIJL(this.LIZIZ, this, this.LIZ);
        }
        return null;
    }

    @Override // X.InterfaceC2248221CsL
    public final void LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC2248221CsL
    public final void onPreStop(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC2248221CsL
    public final void onStart(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LJFF.LIZLLL();
    }

    @Override // X.InterfaceC2248221CsL
    public final void onStop(String type) throws JSONException {
        Intrinsics.checkNotNullParameter(type, "type");
        C2248191CsI c2248191CsILIZ = PlatformAbility.LIZIZ.getPerfOpt().LIZ(this.LIZ);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("scene_tag", this.LIZLLL);
            jSONObject.putOpt("b2c_mode", this.LJ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.fp.imf10", "osto", "org/json/JSONException", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
        if (c2248191CsILIZ != null) {
            c2248191CsILIZ.LJIILIIL(jSONObject, "im_scene_biz");
            c2248191CsILIZ.LJIILIIL(this.LJFF.LIZJ(), "im_view_holders");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1731460v37(String scene, RecyclerView recyclerView, Function1<? super Integer, String> function1) {
        RecyclerView.RecycledViewPool recycledViewPool;
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = recyclerView;
        this.LIZJ = function1;
        this.LIZLLL = "";
        this.LJ = "";
        C1032750csA c1032750csA = new C1032750csA(function1);
        this.LJFF = c1032750csA;
        if (recyclerView != null) {
            recycledViewPool = recyclerView.getRecycledViewPool();
        } else {
            recycledViewPool = null;
        }
        if (recycledViewPool instanceof C1728870uyw) {
            ((C1728870uyw) recycledViewPool).LIZ = c1032750csA;
        }
    }
}
