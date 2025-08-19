package X;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar.LandscapeBottomBarPresenter;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.08se, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2297708se extends LandscapeBottomBarPresenter {
    public Rect G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2297708se(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public final void LLLJIL(Integer num) {
        Rect rect = this.G;
        if (rect == null) {
            return;
        }
        if (num != null && num.intValue() == 1) {
            View view = this.w;
            if (view != null) {
                float f = 30;
                view.setPadding(Math.max(rect.left - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0), rect.top, Math.max(rect.right - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0), rect.bottom);
                return;
            }
            return;
        }
        View view2 = this.w;
        if (view2 == null) {
            return;
        }
        view2.setPadding(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar.LandscapeBottomBarPresenter, com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Integer numValueOf;
        Resources resources;
        Configuration configuration;
        Intrinsics.checkNotNullParameter(view, "view");
        super.LLLFZ(view, qModel);
        View view2 = this.w;
        if (view2 != null) {
            this.G = new Rect(view2.getPaddingStart(), view2.getPaddingTop(), view2.getPaddingRight(), view2.getPaddingBottom());
        }
        if (this.G != null) {
            FragmentActivity activity = getFragment().getActivity();
            if (activity != null && (resources = activity.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
                numValueOf = Integer.valueOf(configuration.orientation);
            } else {
                numValueOf = null;
            }
            LLLJIL(numValueOf);
            LLJLLL().w.observe(getQContext().lifecycleOwner(), new C03JF(new ALambdaS888S0100000_4(this, 416)));
        }
    }
}
