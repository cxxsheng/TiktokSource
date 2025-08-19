package X;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.views.RtlViewPager;
import java.lang.reflect.Field;

/* renamed from: X.0hxY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1228290hxY {
    public static final Field LIZ;

    static {
        try {
            Field declaredField = ViewPager.LayoutParams.class.getDeclaredField("position");
            LIZ = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ope100.a.sup.des14.w.ViewPagerUtils", "<clinit>", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static View LIZ(ViewPager viewPager) {
        int i = 0;
        if (viewPager != null && (viewPager instanceof RtlViewPager)) {
            RtlViewPager rtlViewPager = (RtlViewPager) viewPager;
            int currentItem = viewPager.getCurrentItem();
            while (i < viewPager.getChildCount()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewPager, i);
                ViewPager.LayoutParams layoutParams = (ViewPager.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                try {
                    int iIntValue = ((Integer) LIZ.get(layoutParams)).intValue();
                    if (rtlViewPager.isRtl()) {
                        iIntValue = (rtlViewPager.getItemCount() - iIntValue) - 1;
                    }
                    if (!layoutParams.LIZ && currentItem == iIntValue) {
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    }
                    i++;
                } catch (IllegalAccessException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ope100.a.sup.des14.w.vie38", "gcuv", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    throw new RuntimeException(e);
                }
            }
            return null;
        }
        if (viewPager != null) {
            int currentItem2 = viewPager.getCurrentItem();
            while (i < viewPager.getChildCount()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewPager, i);
                ViewPager.LayoutParams layoutParams2 = (ViewPager.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams();
                try {
                    int iIntValue2 = ((Integer) LIZ.get(layoutParams2)).intValue();
                    if (!layoutParams2.LIZ && currentItem2 == iIntValue2) {
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
                    }
                    i++;
                } catch (IllegalAccessException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ba.ope100.a.sup.des14.w.vie40", "gcuv", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    throw new RuntimeException(e2);
                }
            }
        }
        return null;
    }
}
