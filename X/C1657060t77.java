package X;

import Y.AObjectS170S0100000_33;
import Y.AObserverS254S0100000_24;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosProgressService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.ICustomProgressBar;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0t77, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1657060t77 extends C1656920t6t {
    public final int A;
    public int B;
    public int C;
    public int D;
    public Integer E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f3565J;
    public View K;
    public final ViewOnLayoutChangeListenerC1075440dz1 L;
    public final View z;

    @Override // X.C1656920t6t, com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosCustomIndicatorPresenter
    public final int W() {
        return R.id.gaq;
    }

    @Override // com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosCustomIndicatorPresenter, X.C818380Vwn
    public final void unBind() {
        this.E = null;
        this.C = 0;
        this.D = 0;
    }

    public final boolean b0() {
        Boolean boolValueOf;
        if (hasBind()) {
            ICustomProgressBar iCustomProgressBar = this.n;
            if (iCustomProgressBar != null) {
                boolValueOf = Boolean.valueOf(iCustomProgressBar.canShow());
            } else {
                boolValueOf = null;
            }
            if (C0G0D.LIZLLL(boolValueOf)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e0() {
        Boolean boolValueOf;
        IPinchViewModel iPinchViewModel = this.s;
        Boolean boolValueOf2 = null;
        if (iPinchViewModel != null) {
            boolValueOf = Boolean.valueOf(iPinchViewModel.Eg1());
        } else {
            boolValueOf = null;
        }
        if (C0G0D.LIZLLL(boolValueOf)) {
            View view = this.b;
            if (view != null) {
                ViewExtensionsKt.LJIIIIZZ(view);
                return;
            }
            return;
        }
        View view2 = this.b;
        if (view2 != null) {
            IPinchViewModel iPinchViewModel2 = this.s;
            if (iPinchViewModel2 != null) {
                boolValueOf2 = Boolean.valueOf(iPinchViewModel2.XA0());
            }
            ViewExtentionKt.LIZIZ(view2, !C0G0D.LIZLLL(boolValueOf2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d0() {
        /*
            r9 = this;
            com.bytedance.ies.ugc.aweme.category.utils.LogLevel r0 = com.bytedance.ies.ugc.aweme.category.utils.LogLevel.VERBOSE
            android.view.View r1 = r9.z
            int r0 = r9.A
            android.view.View r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            if (r8 != 0) goto Ld
            return
        Ld:
            java.lang.Integer r0 = r9.E
            if (r0 == 0) goto L87
            int r4 = r0.intValue()
            android.view.View r0 = r9.K
            r7 = 0
            if (r0 == 0) goto L6c
            int r0 = r0.getTop()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
        L22:
            r3 = 0
            if (r6 == 0) goto L55
            int r5 = r6.intValue()
            int r5 = r5 - r4
            int r2 = r9.F
            int r1 = r9.I
            int r2 = r2 + r1
            int r0 = r9.H
            int r2 = r2 + r0
            if (r5 >= r2) goto L55
            int r0 = r9.G
            int r4 = r4 - r0
            int r4 = r4 - r1
            int r2 = r6.intValue()
            int r1 = r9.H
            int r2 = r2 - r1
            int r0 = r9.I
            int r2 = r2 - r0
            if (r4 >= r2) goto L53
            int r1 = r9.G
        L46:
            int r0 = r9.B
            if (r0 != r4) goto L6e
            int r0 = r9.C
            if (r0 != r3) goto L6e
            int r0 = r9.D
            if (r0 != r1) goto L6e
            return
        L53:
            r4 = r2
            goto L46
        L55:
            int r1 = r9.F
            int r1 = r1 + r4
            int r0 = r9.I
            int r1 = r1 + r0
            int r0 = r8.getHeight()
            if (r1 <= r0) goto L68
            int r1 = r9.G
            int r4 = r4 - r1
            int r0 = r9.I
            int r4 = r4 - r0
            goto L46
        L68:
            int r3 = r9.F
            r1 = 0
            goto L46
        L6c:
            r6 = r7
            goto L22
        L6e:
            r9.B = r4
            r9.C = r3
            r9.D = r1
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r9.s
            if (r0 == 0) goto L80
            boolean r0 = r0.Eg1()
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)
        L80:
            boolean r0 = X.C0G0D.LIZLLL(r7)
            r9.Z(r0)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1657060t77.d0():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c0() {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1657060t77.c0():void");
    }

    @Override // X.C1656920t6t, com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosCustomIndicatorPresenter, X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        super.bind(videoItemParams);
        LogLevel logLevel = LogLevel.VERBOSE;
    }

    @Override // X.C1656920t6t
    public final void Y(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.gao);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        ViewExtentionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, PhotosProgressService.INSTANCE.LIZLLL(z));
    }

    @Override // X.C1656920t6t
    public final void Z(boolean z) {
        View view;
        ICustomProgressBar iCustomProgressBar = this.n;
        if (iCustomProgressBar != null && (view = iCustomProgressBar.getView()) != null) {
            if (z) {
                View view2 = this.b;
                if (view2 != null) {
                    ViewExKt.LIZJ(0, view2);
                }
                ViewExKt.LJFF(0, view);
                ViewExKt.LJ(0, view);
                super.Z(true);
            } else {
                View view3 = this.b;
                if (view3 != null) {
                    ViewExKt.LIZJ(this.B, view3);
                }
                ViewExKt.LJFF(this.C, view);
                ViewExKt.LJ(this.D, view);
            }
        }
        e0();
    }

    @Override // com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosCustomIndicatorPresenter, X.C818380Vwn
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.initView(rootView);
        this.K = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id.ig__res_0x7f0a3aac);
        this.B = (int) (((Number) this.f3565J.getValue()).intValue() / 0.75f);
    }

    @Override // X.C1656920t6t, com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosCustomIndicatorPresenter, X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObserverS254S0100000_24(this, 0));
        }
        IPinchViewModel iPinchViewModel = this.s;
        if (iPinchViewModel != null) {
            iPinchViewModel.TI0(fragment, new AObjectS170S0100000_33(this, 15));
        }
        FeedPinchService.INSTANCE.getSpeedService().LIZIZ(fragment.getActivity(), this.h, fragment, new AObjectS170S0100000_33(this, 16));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0dz1] */
    public C1657060t77(View holderRootView, Function2 customIndicatorSupplier) {
        super(customIndicatorSupplier);
        Intrinsics.checkNotNullParameter(holderRootView, "holderRootView");
        Intrinsics.checkNotNullParameter(customIndicatorSupplier, "customIndicatorSupplier");
        this.z = holderRootView;
        this.A = R.id.yk4;
        float f = 7;
        this.F = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.G = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.H = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.I = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.f3565J = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 11));
        this.L = new View.OnLayoutChangeListener() { // from class: X.0dz1
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (this.a.b0()) {
                    if (C0G0D.LJI(this.a.E) == 0) {
                        this.a.c0();
                    }
                    this.a.d0();
                }
            }
        };
    }
}
