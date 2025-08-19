package X;

import Y.AObjectS170S0100000_33;
import Y.AObserverS263S0100000_33;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosCustomIndicatorPresenter;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosProgressService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.ICustomProgressBar;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0t6t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1656920t6t extends PhotosCustomIndicatorPresenter {
    @Override // com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosCustomIndicatorPresenter
    public int W() {
        return R.id.gas;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1656920t6t(Function2<? super ViewGroup, ? super String, ? extends ICustomProgressBar> customIndicatorSupplier) {
        super(customIndicatorSupplier);
        Intrinsics.checkNotNullParameter(customIndicatorSupplier, "customIndicatorSupplier");
    }

    public void Y(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.gar);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        ViewExtentionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, !PhotosProgressService.INSTANCE.LIZLLL(z));
    }

    public void Z(boolean z) {
        View view;
        ICustomProgressBar iCustomProgressBar = this.n;
        if (iCustomProgressBar != null && (view = iCustomProgressBar.getView()) != null) {
            ViewExKt.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view);
        }
    }

    public final void a0(boolean z) {
        ICustomProgressBar iCustomProgressBar;
        View view;
        int i;
        if (C144300a6.LIZ && (iCustomProgressBar = this.n) != null && (view = iCustomProgressBar.getView()) != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                if (z) {
                    i = -1;
                } else {
                    i = -2;
                }
                layoutParams.width = i;
                layoutParams.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosCustomIndicatorPresenter, X.C818380Vwn
    public void bind(VideoItemParams videoItemParams) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        super.bind(videoItemParams);
        IPinchViewModel iPinchViewModel = this.s;
        Boolean boolValueOf3 = null;
        if (iPinchViewModel != null) {
            boolValueOf = Boolean.valueOf(iPinchViewModel.Eg1());
        } else {
            boolValueOf = null;
        }
        a0(C0G0D.LIZLLL(boolValueOf));
        IPinchViewModel iPinchViewModel2 = this.s;
        if (iPinchViewModel2 != null) {
            boolValueOf2 = Boolean.valueOf(iPinchViewModel2.Eg1());
        } else {
            boolValueOf2 = null;
        }
        Z(C0G0D.LIZLLL(boolValueOf2));
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null) {
            boolValueOf3 = Boolean.valueOf(videoItemParams2.LJJJJIZL());
        }
        Y(C0G0D.LIZLLL(boolValueOf3));
    }

    @Override // com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosCustomIndicatorPresenter, X.C818380Vwn, X.C818150VwQ
    public void observeVM(Fragment fragment) {
        VideoItemParams videoItemParams;
        Fragment fragment2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        IPinchViewModel iPinchViewModel = this.s;
        if (iPinchViewModel != null) {
            iPinchViewModel.V30(fragment, new AObjectS170S0100000_33(this, 14));
        }
        if (C19452010wl.LIZIZ.LIZLLL().LJ() && (videoItemParams = this.videoItemParams) != null && (fragment2 = videoItemParams.fragment) != null) {
            ((C1348190l4w) ViewModelProviders.of(fragment2).get(C1348190l4w.class)).a.observe(fragment2, new AObserverS263S0100000_33(this, 48));
        }
    }
}
