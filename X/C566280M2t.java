package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.detail.ui.DetailFragment;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0M2t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566280M2t implements InterfaceC565710M0o {
    public final Function0<DetailFragment> LIZ;
    public final Function0<C1351240l9r> LIZIZ;
    public final Function0<C0LMC> LIZJ;
    public final Function0<QUIManager> LIZLLL;
    public Boolean LJ;
    public Boolean LJFF;

    public final C1351240l9r LJ() {
        return this.LIZIZ.invoke();
    }

    @Override // X.InterfaceC565710M0o
    public final void LIZJ(boolean z) {
        this.LJFF = Boolean.valueOf(z);
    }

    @Override // X.InterfaceC565710M0o
    public final void LIZ(boolean z) throws JSONException {
        DetailActivity detailActivity;
        if (z) {
            C1351240l9r c1351240l9rLJ = LJ();
            if (c1351240l9rLJ != null) {
                c1351240l9rLJ.back();
                return;
            }
            return;
        }
        DetailFragment detailFragmentInvoke = this.LIZ.invoke();
        FragmentActivity activity = null;
        if (detailFragmentInvoke != null) {
            activity = detailFragmentInvoke.getActivity();
        }
        if (!(activity instanceof DetailActivity) || (detailActivity = (DetailActivity) activity) == null) {
            return;
        }
        detailActivity.onBackPressed();
    }

    @Override // X.InterfaceC565710M0o
    public final void LIZLLL(boolean z) {
        C0LML c0lmlLLLLILI;
        View view;
        View view2;
        C0LMC c0lmcInvoke = this.LIZJ.invoke();
        if (c0lmcInvoke != null && (c0lmlLLLLILI = c0lmcInvoke.LLLLILI()) != null) {
            if (z && (((view = c0lmlLLLLILI.getView()) == null || view.getVisibility() != 0) && (view2 = c0lmlLLLLILI.getView()) != null)) {
                view2.setVisibility(0);
            }
            c0lmlLLLLILI.pK(z);
        }
        this.LJ = Boolean.valueOf(z);
    }

    @Override // X.InterfaceC565710M0o
    public final <T extends View> T LIZIZ(AbstractC566290M2u<T> detailView) {
        C1351240l9r c1351240l9rLJ;
        View view;
        View view2;
        View view3;
        View view4;
        View view5;
        Intrinsics.checkNotNullParameter(detailView, "detailView");
        if (detailView instanceof C566340M2z) {
            C1351240l9r c1351240l9rLJ2 = LJ();
            if (c1351240l9rLJ2 != null && (view5 = c1351240l9rLJ2.getView()) != null) {
                return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.back_btn);
            }
            return null;
        }
        if (detailView instanceof C566320M2x) {
            C1351240l9r c1351240l9rLJ3 = LJ();
            if (c1351240l9rLJ3 != null && (view4 = c1351240l9rLJ3.getView()) != null) {
                return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.ogy);
            }
            return null;
        }
        if (detailView instanceof C566330M2y) {
            C1351240l9r c1351240l9rLJ4 = LJ();
            if (c1351240l9rLJ4 != null && (view3 = c1351240l9rLJ4.getView()) != null) {
                return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ka__res_0x7f0a4648);
            }
            return null;
        }
        if (detailView instanceof C566310M2w) {
            C1351240l9r c1351240l9rLJ5 = LJ();
            if (c1351240l9rLJ5 != null && (view2 = c1351240l9rLJ5.getView()) != null) {
                return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.py_);
            }
            return null;
        }
        if ((detailView instanceof C566300M2v) && (c1351240l9rLJ = LJ()) != null && (view = c1351240l9rLJ.getView()) != null) {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kpy);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C566280M2t(Function0<? extends DetailFragment> detailFragmentGetter, Function0<? extends C1351240l9r> detailPageFragmentGetter, Function0<? extends C0LMC> panelGetter, Function0<? extends QUIManager> quiManagerGetter) {
        Intrinsics.checkNotNullParameter(detailFragmentGetter, "detailFragmentGetter");
        Intrinsics.checkNotNullParameter(detailPageFragmentGetter, "detailPageFragmentGetter");
        Intrinsics.checkNotNullParameter(panelGetter, "panelGetter");
        Intrinsics.checkNotNullParameter(quiManagerGetter, "quiManagerGetter");
        this.LIZ = detailFragmentGetter;
        this.LIZIZ = detailPageFragmentGetter;
        this.LIZJ = panelGetter;
        this.LIZLLL = quiManagerGetter;
    }
}
