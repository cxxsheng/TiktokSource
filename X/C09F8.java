package X;

import Y.AObjectS144S0100000_4;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09F8, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09F8 extends LandscapeActivityBasePresenter {
    public String g = "";
    public List<SimVideoUrlModel> h = new ArrayList();
    public final C09F9 i = new InterfaceC20054213Rx() { // from class: X.09F9
        @Override // X.InterfaceC20054213Rx
        public final void LIZLLL(C13SN c13sn) {
        }

        @Override // X.InterfaceC20054213Rx
        public final void LIZJ(C13SN c13sn) {
            if (!Intrinsics.areEqual(this.LIZIZ.g, c13sn.LIZIZ)) {
                return;
            }
            this.LIZIZ.U().I.setValue(Boolean.TRUE);
        }
    };

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C13J7.LIZ().LJJJJJL(this.g);
        C13J7.LIZ().LIZLLL(this.i);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final void Z() {
        C13J7.LIZ().LJJJJIZL(this.i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene_home_page_");
        sb.append(C09F8.class.getSimpleName());
        sb.append('_');
        sb.append(hashCode());
        String strLIZIZ = C20058113Tk.LIZIZ(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "allocPlaySceneId(...)");
        this.g = strLIZIZ;
        C13J7.LIZ().LJJJLIIL(this.g, C09F8.class.getSimpleName(), null);
        C13J7.LIZ().LJJJJLI(this.g);
        V().r.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 123));
    }
}
