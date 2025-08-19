package Y;

import X.C1354650lFM;
import X.C1366810lYy;
import X.C1366840lZ1;
import X.C1375450lmu;
import X.C1375580ln7;
import X.C1383290lzY;
import X.C1387720m6h;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorCircleView;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class ARunnableS365S0100000_29 implements Runnable {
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
            case 12:
                run$12(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS365S0100000_29 aRunnableS365S0100000_29) {
        ColorCircleView colorCircleView = (ColorCircleView) aRunnableS365S0100000_29.l0;
        colorCircleView.requestFocus();
        colorCircleView.sendAccessibilityEvent(8);
    }

    public static final void run$10(ARunnableS365S0100000_29 aRunnableS365S0100000_29) {
        Function0 block = (Function0) aRunnableS365S0100000_29.l0;
        Intrinsics.checkNotNullParameter(block, "$block");
        block.invoke();
    }

    public static final void run$11(ARunnableS365S0100000_29 aRunnableS365S0100000_29) {
        Function0 block = (Function0) aRunnableS365S0100000_29.l0;
        Intrinsics.checkNotNullParameter(block, "$block");
        block.invoke();
    }

    public static final void run$12(ARunnableS365S0100000_29 aRunnableS365S0100000_29) {
        C1375580ln7 c1375580ln7 = (C1375580ln7) aRunnableS365S0100000_29.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c1375580ln7.LIZIZ, c1375580ln7.LIZLLL);
    }

    public static final void run$6(ARunnableS365S0100000_29 aRunnableS365S0100000_29) {
        ((C1387720m6h) aRunnableS365S0100000_29.l0).LIZ.finish();
    }

    public static final void run$7(ARunnableS365S0100000_29 aRunnableS365S0100000_29) {
        ((C1387720m6h) aRunnableS365S0100000_29.l0).LIZ.finish();
    }

    public static final void run$8(ARunnableS365S0100000_29 aRunnableS365S0100000_29) {
        Function0 block = (Function0) aRunnableS365S0100000_29.l0;
        Intrinsics.checkNotNullParameter(block, "$block");
        block.invoke();
    }

    public static final void run$9(ARunnableS365S0100000_29 aRunnableS365S0100000_29) {
        Function0 block = (Function0) aRunnableS365S0100000_29.l0;
        Intrinsics.checkNotNullParameter(block, "$block");
        block.invoke();
    }

    public static final void run$0(ARunnableS365S0100000_29 aRunnableS365S0100000_29) {
        View view = (View) aRunnableS365S0100000_29.l0;
        ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
    }

    public static final void run$2(ARunnableS365S0100000_29 aRunnableS365S0100000_29) {
        TabLayout tabLayout = ((C1366810lYy) aRunnableS365S0100000_29.l0).LIZIZ;
        tabLayout.scrollTo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(tabLayout, 0).getMeasuredWidth(), 0);
    }

    public static final void run$4(ARunnableS365S0100000_29 aRunnableS365S0100000_29) {
        View view = (View) aRunnableS365S0100000_29.l0;
        if (view != null) {
            C1383290lzY.LIZ |= 2;
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            C1383290lzY.LIZJ = new WeakReference<>(view);
            C1383290lzY.LIZIZ.appendParam("feed_framework_upper_tab_y", iArr[1] + view.getHeight());
            C1383290lzY.LIZ();
        }
    }

    public static final void run$5(ARunnableS365S0100000_29 aRunnableS365S0100000_29) {
        RecyclerView.Adapter adapter = (RecyclerView.Adapter) aRunnableS365S0100000_29.l0;
        try {
            adapter.notifyDataSetChanged();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.v.h.wra1", "lambda$notifyDataChangeAsync$0", "java/lang/Exception", ProfileManager.VERSION);
            IMusicExternalServiceKt.LIZ().LJIIJ().LIZ(adapter.getClass().getName() + " : " + e);
        }
    }

    public static final void run$3(ARunnableS365S0100000_29 aRunnableS365S0100000_29) {
        int iMin;
        C1366840lZ1 c1366840lZ1 = (C1366840lZ1) aRunnableS365S0100000_29.l0;
        if (c1366840lZ1.d != null && (iMin = Math.min(c1366840lZ1.h.findLastVisibleItemPosition() - c1366840lZ1.h.findFirstVisibleItemPosition(), c1366840lZ1.d.getAllCategoryEffects().size())) >= 1 && c1366840lZ1.getActivity() != null) {
            C1354650lFM c1354650lFMLIZJ = C1375450lmu.LIZJ(c1366840lZ1.getActivity());
            List<Effect> listSubList = c1366840lZ1.d.getAllCategoryEffects().subList(0, iMin);
            c1354650lFMLIZJ.getClass();
            if (!listSubList.isEmpty()) {
                c1354650lFMLIZJ.k.addAll(listSubList);
                c1354650lFMLIZJ.al1();
            }
        }
        c1366840lZ1.uV();
    }

    public ARunnableS365S0100000_29(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
