package X;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.api.mall.IECNativeHomeContainer;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NDd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C594460NDd {
    public final C583840MoN LIZ;
    public float LIZIZ;
    public float LIZJ;
    public ViewGroup LIZLLL;
    public View LJ;
    public View LJFF;
    public View LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;

    public C594460NDd(C583840MoN screenModel) {
        Intrinsics.checkNotNullParameter(screenModel, "screenModel");
        this.LIZ = screenModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(Fragment fragment, Configuration newConfig) {
        Context context;
        float fIntValue;
        float fDip2Px;
        IECNativeHomeContainer iECNativeHomeContainer;
        int i;
        Integer numLIZIZ;
        int iIntValue;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        ViewGroup viewGroup = this.LIZLLL;
        if (viewGroup != null && (context = viewGroup.getContext()) != null) {
            int i2 = newConfig.screenWidthDp;
            Integer numValueOf = null;
            if (C0NG6.LIZ() && (numLIZIZ = C0NG6.LIZIZ((i = newConfig.screenWidthDp))) != null && i > (iIntValue = numLIZIZ.intValue())) {
                numValueOf = Integer.valueOf(iIntValue);
            }
            if (numValueOf != null && numValueOf.intValue() > 0) {
                this.LJIIIIZZ = true;
                fIntValue = (i2 - numValueOf.intValue()) / 2.0f;
                fDip2Px = UIUtils.dip2Px(context, fIntValue);
                if (this.LJII) {
                    View view = this.LJI;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                } else {
                    View view2 = this.LJI;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                }
            } else {
                numValueOf = Integer.valueOf(i2);
                this.LJIIIIZZ = false;
                View view3 = this.LJI;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                fIntValue = 0.0f;
                fDip2Px = 0.0f;
            }
            int iIntValue2 = numValueOf.intValue();
            this.LIZIZ = fIntValue;
            this.LIZJ = fIntValue;
            C583840MoN c583840MoN = this.LIZ;
            c583840MoN.LIZ = Integer.valueOf(iIntValue2);
            c583840MoN.LIZIZ = Float.valueOf(this.LIZIZ);
            c583840MoN.LIZJ = Float.valueOf(this.LIZJ);
            if ((fragment instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) fragment) != null) {
                iECNativeHomeContainer.qD(this.LIZ);
            }
            View view4 = this.LJ;
            if (view4 != null) {
                int i3 = (int) fDip2Px;
                view4.setPadding(i3, 0, i3, 0);
            }
            View view5 = this.LJFF;
            if (view5 != null) {
                int i4 = (int) fDip2Px;
                view5.setPadding(i4, 0, i4, 0);
            }
        }
    }

    public final void LIZIZ(View view, View view2, View view3, boolean z) {
        Context context;
        ViewGroup viewGroup;
        if (view != null && (context = view.getContext()) != null) {
            this.LJII = z;
            boolean z2 = view instanceof ViewGroup;
            ViewGroup viewGroup2 = null;
            if (z2) {
                viewGroup = (ViewGroup) view;
            } else {
                viewGroup = null;
            }
            this.LIZLLL = viewGroup;
            this.LJ = view2;
            this.LJFF = view3;
            if (z2) {
                viewGroup2 = (ViewGroup) view;
            }
            this.LIZLLL = viewGroup2;
            View view4 = new View(context);
            this.LJI = view4;
            view4.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1D161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00161823")}));
            ViewGroup viewGroup3 = this.LIZLLL;
            if (viewGroup3 != null) {
                viewGroup3.addView(this.LJI, new FrameLayout.LayoutParams(-1, C047S.LIZ(110)));
            }
            Integer numLIZLLL = C0NG6.LIZLLL(context);
            if (numLIZLLL != null) {
                int iIntValue = numLIZLLL.intValue();
                Integer numLIZJ = C0NG6.LIZJ(context);
                if (numLIZJ != null && numLIZJ.intValue() > 0) {
                    this.LJIIIIZZ = true;
                    float fIntValue = (iIntValue - numLIZJ.intValue()) / 2.0f;
                    int iLIZ = C047S.LIZ(Float.valueOf(fIntValue));
                    int iIntValue2 = numLIZJ.intValue();
                    this.LIZIZ = fIntValue;
                    this.LIZJ = fIntValue;
                    C583840MoN c583840MoN = this.LIZ;
                    c583840MoN.LIZ = Integer.valueOf(iIntValue2);
                    c583840MoN.LIZIZ = Float.valueOf(this.LIZIZ);
                    c583840MoN.LIZJ = Float.valueOf(this.LIZJ);
                    if (view2 != null) {
                        view2.setPadding(iLIZ, 0, iLIZ, 0);
                    }
                    if (view3 != null) {
                        view3.setPadding(iLIZ, 0, iLIZ, 0);
                    }
                    if (z) {
                        View view5 = this.LJI;
                        if (view5 != null) {
                            view5.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    View view6 = this.LJI;
                    if (view6 == null) {
                        return;
                    }
                    view6.setVisibility(8);
                    return;
                }
                this.LJIIIIZZ = false;
                View view7 = this.LJI;
                if (view7 != null) {
                    view7.setVisibility(8);
                }
                Integer.valueOf(iIntValue).intValue();
                this.LIZIZ = 0.0f;
                this.LIZJ = 0.0f;
            }
        }
    }
}
