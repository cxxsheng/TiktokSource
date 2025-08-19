package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.property.ToolSurfaceSizeCalculate;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RAT, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RAT implements InterfaceC705130ReW<InterfaceC703780RcL>, InterfaceC703780RcL {
    public final C0RAP a;
    public FrameLayout b;

    @Override // X.InterfaceC705130ReW
    public final C0RA2 getApi() {
        return this;
    }

    @Override // X.InterfaceC705130ReW
    public final void onDestroy() {
    }

    @Override // X.InterfaceC705130ReW
    public final void init() {
        FrameLayout frameLayout = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.getActivity()), R.layout.__res_0x7f0d20ad, null, false), R.id.voo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C0RAV ckCameraViewLikeFunction = this.a.LIZ().getCkCameraViewLikeFunction();
        FrameLayout frameLayout2 = this.b;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordNetLayout");
        } else {
            frameLayout = frameLayout2;
        }
        ckCameraViewLikeFunction.addView(frameLayout);
    }

    public C0RAT(C0RAP ckCameraViewContext) {
        Intrinsics.checkNotNullParameter(ckCameraViewContext, "ckCameraViewContext");
        this.a = ckCameraViewContext;
    }

    @Override // X.InterfaceC703780RcL
    public final void K8(Ratio ratio, boolean z, boolean z2) {
        int iLJIILIIL;
        int iLJIILJJIL;
        AppCompatActivity activity;
        FrameLayout.LayoutParams layoutParams;
        AppCompatActivity activity2;
        AppCompatActivity activity3;
        Intrinsics.checkNotNullParameter(ratio, "ratio");
        FrameLayout frameLayout = this.b;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordNetLayout");
            frameLayout = null;
        }
        ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams2, "getLayoutParams(...)");
        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
            if (z) {
                iLJIILIIL = C706770RhA.LJIILIIL(this.a.getActivity());
            } else {
                iLJIILIIL = 0;
            }
            if (z2) {
                iLJIILJJIL = AVScreenAdaptPresenter.LIZ.LJIILJJIL(null);
            } else {
                iLJIILJJIL = 0;
            }
            int i = C684970Qn6.LIZ[ratio.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
                        if (ToolSurfaceSizeCalculate.LIZ()) {
                            activity3 = this.a.getActivity();
                        } else {
                            activity3 = null;
                        }
                        layoutParams = new FrameLayout.LayoutParams(aVScreenAdaptPresenter.LJIIJJI(9, 16, null, activity3, false));
                        layoutParams.topMargin = (((int) ((aVScreenAdaptPresenter.LIZ() - ((ViewGroup.LayoutParams) r3).width) * 0.5f)) + layoutParams.topMargin) - iLJIILIIL;
                        ((ViewGroup.LayoutParams) layoutParams).height = (int) ((((ViewGroup.LayoutParams) layoutParams).width * 1.0f) + C706770RhA.LJIILIIL(this.a.getActivity()) + aVScreenAdaptPresenter.LJIILJJIL(null));
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    AVScreenAdaptPresenter aVScreenAdaptPresenter2 = AVScreenAdaptPresenter.LIZ;
                    if (ToolSurfaceSizeCalculate.LIZ()) {
                        activity2 = this.a.getActivity();
                    } else {
                        activity2 = null;
                    }
                    layoutParams = new FrameLayout.LayoutParams(aVScreenAdaptPresenter2.LJIIJJI(9, 16, null, activity2, false));
                    float f = ((ViewGroup.LayoutParams) layoutParams).height;
                    layoutParams.topMargin = (((int) ((0.25f * f) * 0.5f)) + layoutParams.topMargin) - iLJIILIIL;
                    ((ViewGroup.LayoutParams) layoutParams).height = (int) ((f * 0.75f) + C706770RhA.LJIILIIL(this.a.getActivity()) + aVScreenAdaptPresenter2.LJIILJJIL(null));
                }
            } else {
                AVScreenAdaptPresenter aVScreenAdaptPresenter3 = AVScreenAdaptPresenter.LIZ;
                if (ToolSurfaceSizeCalculate.LIZ()) {
                    activity = this.a.getActivity();
                } else {
                    activity = null;
                }
                layoutParams = new FrameLayout.LayoutParams(aVScreenAdaptPresenter3.LJIIJJI(9, 16, null, activity, true));
                ((ViewGroup.LayoutParams) layoutParams).height = -1;
                layoutParams.topMargin -= iLJIILIIL;
            }
            FrameLayout frameLayout3 = this.b;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordNetLayout");
                frameLayout3 = null;
            }
            frameLayout3.setPadding(0, iLJIILIIL, 0, iLJIILJJIL);
            FrameLayout frameLayout4 = this.b;
            if (frameLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordNetLayout");
                frameLayout4 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout4, layoutParams);
            FrameLayout frameLayout5 = this.b;
            if (frameLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordNetLayout");
            } else {
                frameLayout2 = frameLayout5;
            }
            frameLayout2.requestLayout();
        }
    }

    @Override // X.InterfaceC703780RcL
    public final void I3(boolean z, boolean z2, boolean z3, Ratio ratio) {
        Intrinsics.checkNotNullParameter(ratio, "ratio");
        FrameLayout frameLayout = null;
        if (z) {
            K8(ratio, z2, z3);
            FrameLayout frameLayout2 = this.b;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordNetLayout");
            } else {
                frameLayout = frameLayout2;
            }
            frameLayout.setVisibility(0);
            return;
        }
        FrameLayout frameLayout3 = this.b;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordNetLayout");
        } else {
            frameLayout = frameLayout3;
        }
        frameLayout.setVisibility(8);
    }
}
