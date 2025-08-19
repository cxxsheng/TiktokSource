package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.homepage.experiment.HomePageShadowConfigExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AHj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181041AHj implements InterfaceC2181211AIa {
    public final int LIZ;
    public final int LIZIZ;
    public final ImageView LIZJ;
    public final ImageView LIZLLL;
    public int LJ;

    @Override // X.InterfaceC2181211AIa
    public final void setBackground(Drawable drawable) {
    }

    @Override // X.InterfaceC2181211AIa
    public final void LIZ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        parent.addView(this.LIZJ);
        parent.addView(this.LIZLLL);
    }

    @Override // X.InterfaceC2181211AIa
    public final ViewGroup.LayoutParams LIZIZ(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return null;
        }
        int i = layoutParams.height;
        int i2 = this.LIZ;
        if (i < i2) {
            layoutParams.height = i2;
        }
        return layoutParams;
    }

    public C2181041AHj(Context context) throws Resources.NotFoundException {
        float fLIZIZ;
        float fLIZIZ2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        C2179101A9x c2179101A9xLIZ;
        String strLIZ;
        C2179101A9x c2179101A9xLIZ2;
        C2179101A9x c2179101A9xLIZ3;
        Intrinsics.checkNotNullParameter(context, "context");
        int statusBarHeight = UIUtils.getStatusBarHeight(context);
        int iLIZIZ = 64;
        if (HomePageShadowConfigExp.LIZIZ()) {
            C2179111A9y c2179111A9yLIZ = HomePageShadowConfigExp.LIZ();
            if (c2179111A9yLIZ != null && (c2179101A9xLIZ3 = c2179111A9yLIZ.LIZ()) != null) {
                iLIZIZ = c2179101A9xLIZ3.LIZIZ();
            }
            fLIZIZ = C085A.LIZIZ(iLIZIZ);
        } else {
            fLIZIZ = C085A.LIZIZ(64);
        }
        float f = statusBarHeight;
        int i = (int) (fLIZIZ + f);
        this.LIZ = i;
        int iLIZLLL = 44;
        if (HomePageShadowConfigExp.LIZIZ()) {
            C2179111A9y c2179111A9yLIZ2 = HomePageShadowConfigExp.LIZ();
            if (c2179111A9yLIZ2 != null && (c2179101A9xLIZ2 = c2179111A9yLIZ2.LIZ()) != null) {
                iLIZLLL = c2179101A9xLIZ2.LIZLLL();
            }
            fLIZIZ2 = C085A.LIZIZ(iLIZLLL);
        } else {
            fLIZIZ2 = C085A.LIZIZ(44);
        }
        int i2 = (int) (fLIZIZ2 + f);
        if (HomePageShadowConfigExp.LIZIZ()) {
            C2179111A9y c2179111A9yLIZ3 = HomePageShadowConfigExp.LIZ();
            if (c2179111A9yLIZ3 != null && (c2179101A9xLIZ = c2179111A9yLIZ3.LIZ()) != null && (strLIZ = c2179101A9xLIZ.LIZ()) != null) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = 855638016;
            }
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060e29);
        }
        if (HomePageShadowConfigExp.LIZIZ()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = HomePageShadowConfigExp.LIZJ();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060e2b);
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.Transparent);
        this.LIZIZ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3;
        this.LJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        ImageView imageView = new ImageView(context);
        this.LIZJ = imageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new FrameLayout.LayoutParams(-1, i));
        imageView.setImageDrawable(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3}));
        ImageView imageView2 = new ImageView(context);
        this.LIZLLL = imageView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, new FrameLayout.LayoutParams(-1, i2));
        imageView2.setImageDrawable(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3}));
    }
}
