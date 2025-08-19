package X;

import Y.AObjectS144S0100000_4;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.juggle.ab.LandscapeColouringSceneOpt;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.activity.LandscapeActivityRootModule;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.099x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23690099x {
    public final LandscapeFeedActivity LIZ;
    public ViewGroup LIZIZ;
    public ViewGroup LIZJ;
    public final QUIManager LIZLLL;
    public final LandscapeActivityVM LJ;
    public final C2330508xw LJFF;
    public final ICastService LJI;
    public final C094F LJII;
    public boolean LJIIIIZZ;
    public final AObjectS144S0100000_4 LJIIIZ;
    public final AObjectS144S0100000_4 LJIIJ;
    public final AObjectS144S0100000_4 LJIIJJI;
    public final AObjectS144S0100000_4 LJIIL;

    public final void LIZ() {
        if (this.LJIIIIZZ) {
            return;
        }
        LIZIZ("initQUIManager");
        this.LJIIIIZZ = true;
        ViewGroup viewGroup = this.LIZIZ;
        if (viewGroup != null) {
            this.LIZLLL.init(new LandscapeActivityRootModule(viewGroup), this.LIZ);
            this.LIZLLL.bind(LandscapeActivityRootModule.class, null);
        }
    }

    public final void LIZJ() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2 = this.LIZJ;
        if (viewGroup2 != null) {
            ViewGroup viewGroup3 = this.LIZIZ;
            if (viewGroup3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, viewGroup2);
            }
            this.LIZJ = null;
        }
        this.LJFF.f1306m.removeObserver(this.LJIIIZ);
        this.LJFF.c.removeObserver(this.LJIIJ);
        this.LJ.V0.removeObserver(this.LJIIL);
        if (((Boolean) LandscapeColouringSceneOpt.LIZ.getValue()).booleanValue() && (viewGroup = this.LIZIZ) != null && viewGroup.getBackground() != null) {
            ViewGroup viewGroup4 = this.LIZIZ;
            if (viewGroup4 != null) {
                viewGroup4.setBackground(null);
            }
            this.LJFF.f1305O.removeObserver(this.LJIIJJI);
        }
        LIZIZ("removeTransition");
    }

    public static void LIZIZ(String str) {
        ALog.i("LandscapeFeedManager", str);
    }

    public C23690099x(LandscapeFeedActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZLLL = new QUIManager();
        this.LJ = (LandscapeActivityVM) ViewModelProviders.of(activity, activity.getFactory()).get(LandscapeActivityVM.class);
        this.LJFF = (C2330508xw) ViewModelProviders.of(activity, activity.getFactory()).get(C2330508xw.class);
        ICastService.Companion companion = ICastService.LIZ;
        this.LJI = companion.getInstance();
        this.LJII = companion.getInstance().getViewModel();
        this.LJIIIZ = new AObjectS144S0100000_4(this, 165);
        this.LJIIJ = new AObjectS144S0100000_4(this, 167);
        this.LJIIJJI = new AObjectS144S0100000_4(this, 164);
        this.LJIIL = new AObjectS144S0100000_4(this, 166);
    }
}
