package X;

import android.animation.AnimatorSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.widget.DetailScrollableViewPager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.19dC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21623919dC {
    public final FragmentActivity LIZ;
    public final VerticalViewPager LIZIZ;
    public final Function0<Boolean> LIZJ;
    public final Function0<Boolean> LIZLLL;
    public final Function0<Unit> LJ;
    public int LJFF;
    public DetailScrollableViewPager LJI;
    public C2353341GxV LJII;
    public final C21624219dF LJIIIIZZ;
    public final C21624019dD LJIIIZ;
    public final ViewGroupOnHierarchyChangeListenerC21623819dB LJIIJ;
    public final RunnableC21624119dE LJIIJJI;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.19dF] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.19dD] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.19dB] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.19dE] */
    public C21623919dC(FragmentActivity fragmentActivity, VerticalViewPager verticalViewPager, Function0<Boolean> checkReadyForDisplay, Function0<Boolean> checkShowGuide, Function0<Unit> onShow) {
        Intrinsics.checkNotNullParameter(checkReadyForDisplay, "checkReadyForDisplay");
        Intrinsics.checkNotNullParameter(checkShowGuide, "checkShowGuide");
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        this.LIZ = fragmentActivity;
        this.LIZIZ = verticalViewPager;
        this.LIZJ = checkReadyForDisplay;
        this.LIZLLL = checkShowGuide;
        this.LJ = onShow;
        this.LJIIIIZZ = new InterfaceC2287261EXx() { // from class: X.19dF
            @Override // X.InterfaceC2287261EXx
            public final /* synthetic */ void RR() {
            }

            @Override // X.InterfaceC2287261EXx
            public final /* synthetic */ void onCurrentPageDataChanged() {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // X.InterfaceC2287261EXx, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("state = ");
                sb.append(i);
                Log.d("DetailGuide", StringBuilderCache.release(sb));
                this.a.LJFF = i;
            }
        };
        this.LJIIIZ = new C19BR() { // from class: X.19dD
            @Override // X.C19BR
            public final void onViewPagerTouchEvent(MotionEvent motionEvent) {
                Integer numValueOf;
                AnimatorSet animatorSet;
                Boolean boolValueOf = null;
                if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null && numValueOf.intValue() == 0) {
                    VerticalViewPager verticalViewPager2 = this.LIZ.LIZIZ;
                    if (verticalViewPager2 != null) {
                        boolValueOf = Boolean.valueOf(verticalViewPager2.v1);
                    }
                    if (C098S.LIZIZ(boolValueOf)) {
                        Log.d("DetailGuide", "endFakeDrag");
                        C2353341GxV c2353341GxV = this.LIZ.LJII;
                        if (c2353341GxV != null && (animatorSet = c2353341GxV.LJIIIZ) != null) {
                            animatorSet.cancel();
                        }
                    }
                }
            }
        };
        this.LJIIJ = new ViewGroup.OnHierarchyChangeListener() { // from class: X.19dB
            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public final void onChildViewRemoved(View view, View view2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Removed parent = ");
                sb.append(view);
                sb.append("  child: ");
                sb.append(view2);
                Log.d("DetailGuide", StringBuilderCache.release(sb));
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public final void onChildViewAdded(View view, View view2) {
                Integer numValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("added parent = ");
                sb.append(view);
                sb.append("  child: ");
                sb.append(view2);
                sb.append(", viewPager: ");
                VerticalViewPager verticalViewPager2 = this.a.LIZIZ;
                if (verticalViewPager2 != null) {
                    numValueOf = Integer.valueOf(verticalViewPager2.indexOfChild(view2));
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                Log.d("DetailGuide", StringBuilderCache.release(sb));
                VerticalViewPager verticalViewPager3 = this.a.LIZIZ;
                if (verticalViewPager3 != null && verticalViewPager3.indexOfChild(view2) == 1 && this.a.LIZJ.invoke().booleanValue() && this.a.LJFF == 0) {
                    Log.d("DetailGuide", "tryShowGuide");
                    C21623919dC c21623919dC = this.a;
                    VerticalViewPager verticalViewPager4 = c21623919dC.LIZIZ;
                    if (verticalViewPager4 != null) {
                        TimonTransmit.android_view_View_postDelayed(verticalViewPager4, c21623919dC.LJIIJJI, 1500L);
                    }
                }
            }
        };
        this.LJIIJJI = new Runnable() { // from class: X.19dE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C21623919dC c21623919dC = this.a;
                VerticalViewPager verticalViewPager2 = c21623919dC.LIZIZ;
                if (verticalViewPager2 != null && c21623919dC.LIZJ.invoke().booleanValue() && c21623919dC.LIZLLL.invoke().booleanValue() && c21623919dC.LJFF == 0) {
                    c21623919dC.LJ.invoke();
                    C2353341GxV c2353341GxV = new C2353341GxV(verticalViewPager2);
                    c2353341GxV.LIZ();
                    c21623919dC.LJII = c2353341GxV;
                    c21623919dC.LIZIZ.setOnHierarchyChangeListener(null);
                }
            }
        };
    }
}
