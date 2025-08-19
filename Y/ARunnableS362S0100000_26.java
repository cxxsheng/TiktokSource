package Y;

import X.AbstractC1186270grm;
import X.C0Z8X;
import X.C1175810gau;
import X.C1181050gjM;
import X.C1229190hz0;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment;
import com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity;
import com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.dialog.ViewPagerBottomSheetBehavior;
import com.ss.android.ugc.aweme.utils.ActivityRecordHelper;
import java.lang.ref.WeakReference;

/* loaded from: classes20.dex */
public class ARunnableS362S0100000_26 implements Runnable {
    public final int $t;
    public Object l0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS362S0100000_26 aRunnableS362S0100000_26) {
        ((Animatable) aRunnableS362S0100000_26.l0).start();
    }

    public static final void run$1(ARunnableS362S0100000_26 aRunnableS362S0100000_26) {
        ((AbstractC1186270grm) aRunnableS362S0100000_26.l0).h2();
    }

    public static final void run$10(ARunnableS362S0100000_26 aRunnableS362S0100000_26) {
        ActivityRecordHelper activityRecordHelper = (ActivityRecordHelper) aRunnableS362S0100000_26.l0;
        ActivityRecordHelper.Companion companion = ActivityRecordHelper.Companion;
        activityRecordHelper.LIZ();
    }

    public static final void run$11(ARunnableS362S0100000_26 aRunnableS362S0100000_26) {
        C1229190hz0 c1229190hz0 = (C1229190hz0) aRunnableS362S0100000_26.l0;
        if (!c1229190hz0.LIZJ) {
            c1229190hz0.LJ();
        }
    }

    public static final void run$2(ARunnableS362S0100000_26 aRunnableS362S0100000_26) {
        BaseDiscoveryAndSearchFragment baseDiscoveryAndSearchFragment = (BaseDiscoveryAndSearchFragment) aRunnableS362S0100000_26.l0;
        if (!baseDiscoveryAndSearchFragment.isDestroyed()) {
            baseDiscoveryAndSearchFragment.mW();
        }
    }

    public static final void run$3(ARunnableS362S0100000_26 aRunnableS362S0100000_26) {
        BaseDiscoveryAndSearchFragment baseDiscoveryAndSearchFragment = (BaseDiscoveryAndSearchFragment) aRunnableS362S0100000_26.l0;
        if (!baseDiscoveryAndSearchFragment.isDestroyed()) {
            baseDiscoveryAndSearchFragment.mW();
        }
    }

    public static final void run$4(ARunnableS362S0100000_26 aRunnableS362S0100000_26) {
        BaseDiscoveryAndSearchFragment baseDiscoveryAndSearchFragment = (BaseDiscoveryAndSearchFragment) aRunnableS362S0100000_26.l0;
        if (!baseDiscoveryAndSearchFragment.isDetached() && baseDiscoveryAndSearchFragment.getActivity() != null) {
            baseDiscoveryAndSearchFragment.fW();
        }
    }

    public static final void run$5(ARunnableS362S0100000_26 aRunnableS362S0100000_26) {
        BaseDiscoveryAndSearchFragment baseDiscoveryAndSearchFragment = (BaseDiscoveryAndSearchFragment) aRunnableS362S0100000_26.l0;
        baseDiscoveryAndSearchFragment.f.setText("");
        baseDiscoveryAndSearchFragment.f.setCursorVisible(true);
        KeyboardUtils.openKeyboardImplicit(baseDiscoveryAndSearchFragment.f);
        baseDiscoveryAndSearchFragment.H.LIZJ();
    }

    public static final void run$6(ARunnableS362S0100000_26 aRunnableS362S0100000_26) {
        ViewPager viewPager;
        C1175810gau c1175810gau = (C1175810gau) aRunnableS362S0100000_26.l0;
        DmtTabLayout dmtTabLayout = c1175810gau.f2986m;
        if (dmtTabLayout != null && (viewPager = c1175810gau.f) != null) {
            dmtTabLayout.LJIJI(viewPager.getCurrentItem(), 0.0f, false, true);
        }
    }

    public static final void run$7(ARunnableS362S0100000_26 aRunnableS362S0100000_26) {
        HeaderDetailActivity headerDetailActivity = (HeaderDetailActivity) aRunnableS362S0100000_26.l0;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(headerDetailActivity.S, iArr);
        if (iArr[1] == 0) {
            ((ViewGroup.MarginLayoutParams) headerDetailActivity.S.getLayoutParams()).topMargin = StatusBarUtils.getStatusBarHeight(headerDetailActivity);
        }
    }

    public static final void run$9(ARunnableS362S0100000_26 aRunnableS362S0100000_26) {
        ViewPagerBottomSheetBehavior viewPagerBottomSheetBehavior = (ViewPagerBottomSheetBehavior) aRunnableS362S0100000_26.l0;
        viewPagerBottomSheetBehavior.p = new WeakReference<>(viewPagerBottomSheetBehavior.findScrollingChild((View) viewPagerBottomSheetBehavior.o.get()));
    }

    public static final void run$8(ARunnableS362S0100000_26 aRunnableS362S0100000_26) {
        String str;
        C1181050gjM c1181050gjM = (C1181050gjM) aRunnableS362S0100000_26.l0;
        View view = c1181050gjM.c;
        if (C0Z8X.LIZ(c1181050gjM.itemView.getContext())) {
            str = "#FFFACE15";
        } else {
            str = "#FFFE2C55";
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        view.setBackground(gradientDrawable);
    }

    public ARunnableS362S0100000_26(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
