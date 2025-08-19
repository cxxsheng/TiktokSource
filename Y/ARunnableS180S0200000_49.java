package Y;

import X.C1EOP;
import X.C1EY0;
import X.C2266591Dgs;
import X.C2266651Dgy;
import X.C2287081EXf;
import X.C2287301EYb;
import X.C2292861Ei9;
import X.InterfaceC2287261EXx;
import X.RunnableC2292031Ego;
import android.app.Activity;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.xelement.markdown.MarkdownShadowNode;
import com.bytedance.xelement.markdown.MarkdownUI;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import java.util.ArrayList;

/* loaded from: classes46.dex */
public class ARunnableS180S0200000_49 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void run$9(ARunnableS180S0200000_49 aRunnableS180S0200000_49) {
        MarkdownUI.lambda$null$0((Callback) aRunnableS180S0200000_49.l0, (JavaOnlyMap) aRunnableS180S0200000_49.l1);
    }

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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS180S0200000_49 aRunnableS180S0200000_49) {
        ((RunnableC2292031Ego) aRunnableS180S0200000_49.l0).LIZ((Object[]) aRunnableS180S0200000_49.l1);
    }

    public static final void run$2(ARunnableS180S0200000_49 aRunnableS180S0200000_49) {
        C2287301EYb c2287301EYb = (C2287301EYb) aRunnableS180S0200000_49.l0;
        c2287301EYb.LJ.LIZ(aRunnableS180S0200000_49.l1);
    }

    public static final void run$4(ARunnableS180S0200000_49 aRunnableS180S0200000_49) {
        VerticalViewPager verticalViewPager = (VerticalViewPager) aRunnableS180S0200000_49.l0;
        ((ArrayList) verticalViewPager.b2).remove((ViewPager.OnPageChangeListener) aRunnableS180S0200000_49.l1);
    }

    public static final void run$5(ARunnableS180S0200000_49 aRunnableS180S0200000_49) {
        VerticalViewPager verticalViewPager = (VerticalViewPager) aRunnableS180S0200000_49.l0;
        ((ArrayList) verticalViewPager.b2).add((InterfaceC2287261EXx) aRunnableS180S0200000_49.l1);
    }

    public static final void run$6(ARunnableS180S0200000_49 aRunnableS180S0200000_49) {
        VerticalViewPager verticalViewPager = (VerticalViewPager) aRunnableS180S0200000_49.l0;
        ((ArrayList) verticalViewPager.g2).remove((ViewPager.OnPageChangeListener) aRunnableS180S0200000_49.l1);
    }

    public static final void run$8(ARunnableS180S0200000_49 aRunnableS180S0200000_49) {
        VerticalViewPager verticalViewPager = (VerticalViewPager) aRunnableS180S0200000_49.l0;
        ((ArrayList) verticalViewPager.g2).add((C1EY0) aRunnableS180S0200000_49.l1);
    }

    public static final void run$3(ARunnableS180S0200000_49 aRunnableS180S0200000_49) {
        C2266591Dgs c2266591Dgs = (C2266591Dgs) aRunnableS180S0200000_49.l0;
        C2266651Dgy c2266651Dgy = (C2266651Dgy) aRunnableS180S0200000_49.l1;
        c2266591Dgs.getClass();
        c2266651Dgy.getClass();
        C2266591Dgs.LIZJ(c2266651Dgy);
        c2266651Dgy.LJFF.LIZ();
    }

    public static final void run$7(ARunnableS180S0200000_49 aRunnableS180S0200000_49) {
        VerticalViewPager verticalViewPager = (VerticalViewPager) aRunnableS180S0200000_49.l0;
        ViewPager.OnPageChangeListener onPageChangeListener = (ViewPager.OnPageChangeListener) aRunnableS180S0200000_49.l1;
        ((ArrayList) verticalViewPager.b2).add(new C2287081EXf(onPageChangeListener));
    }

    public static final void run$0(ARunnableS180S0200000_49 aRunnableS180S0200000_49) {
        C1EOP c1eop = (C1EOP) aRunnableS180S0200000_49.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1eop.g.d, (ViewGroup.MarginLayoutParams) aRunnableS180S0200000_49.l1);
        Activity activity = c1eop.g.e;
        if (activity != null && activity.getWindow() != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(c1eop.g.e.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(c1eop.g.e.getWindow()).requestLayout();
        }
    }

    public static final void run$10(ARunnableS180S0200000_49 aRunnableS180S0200000_49) {
        MarkdownShadowNode markdownShadowNode = (MarkdownShadowNode) aRunnableS180S0200000_49.l0;
        C2292861Ei9 c2292861Ei9 = (C2292861Ei9) aRunnableS180S0200000_49.l1;
        markdownShadowNode.getClass();
        markdownShadowNode.o = c2292861Ei9.LIZ;
        markdownShadowNode.r = c2292861Ei9.LIZIZ;
        markdownShadowNode.I = c2292861Ei9.LIZJ;
        markdownShadowNode.f8148J = c2292861Ei9.LIZLLL;
        markdownShadowNode.K = 0L;
        markdownShadowNode.L = 0;
        markdownShadowNode.markDirty();
    }

    public ARunnableS180S0200000_49(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public ARunnableS180S0200000_49(C2266591Dgs c2266591Dgs, Activity activity, C2266651Dgy c2266651Dgy, int i) {
        this.$t = i;
        this.l0 = c2266591Dgs;
        this.l1 = c2266651Dgy;
    }
}
