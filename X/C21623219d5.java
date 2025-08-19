package X;

import android.animation.AnimatorSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.19d5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21623219d5 {
    public final FragmentActivity LIZ;
    public final VerticalViewPager LIZIZ;
    public final Function0<Boolean> LIZJ;
    public final Function0<Boolean> LIZLLL;
    public final Function0<Unit> LJ;
    public int LJFF;
    public ScrollableViewPager LJI;
    public C2353341GxV LJII;
    public final C21623719dA LJIIIIZZ;
    public final C21623419d7 LJIIIZ;
    public final ViewGroupOnHierarchyChangeListenerC21623319d6 LJIIJ;
    public final RunnableC21623619d9 LJIIJJI;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.19dA] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.19d7] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.19d6] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.19d9] */
    public C21623219d5(FragmentActivity fragmentActivity, VerticalViewPager verticalViewPager, Function0<Boolean> checkReadyForDisplay, Function0<Boolean> checkShowGuide, Function0<Unit> onShow) {
        Intrinsics.checkNotNullParameter(checkReadyForDisplay, "checkReadyForDisplay");
        Intrinsics.checkNotNullParameter(checkShowGuide, "checkShowGuide");
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        this.LIZ = fragmentActivity;
        this.LIZIZ = verticalViewPager;
        this.LIZJ = checkReadyForDisplay;
        this.LIZLLL = checkShowGuide;
        this.LJ = onShow;
        this.LJIIIIZZ = new InterfaceC2287261EXx() { // from class: X.19dA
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
        this.LJIIIZ = new C19BR() { // from class: X.19d7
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
        this.LJIIJ = new ViewGroup.OnHierarchyChangeListener() { // from class: X.19d6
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
                    C21623219d5 c21623219d5 = this.a;
                    VerticalViewPager verticalViewPager4 = c21623219d5.LIZIZ;
                    if (verticalViewPager4 != null) {
                        TimonTransmit.android_view_View_postDelayed(verticalViewPager4, c21623219d5.LJIIJJI, 1500L);
                    }
                }
            }
        };
        this.LJIIJJI = new Runnable() { // from class: X.19d9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C21623219d5 c21623219d5 = this.a;
                VerticalViewPager verticalViewPager2 = c21623219d5.LIZIZ;
                if (verticalViewPager2 != null && c21623219d5.LIZJ.invoke().booleanValue() && c21623219d5.LIZLLL.invoke().booleanValue() && c21623219d5.LJFF == 0) {
                    c21623219d5.LJ.invoke();
                    C2353341GxV c2353341GxV = new C2353341GxV(verticalViewPager2);
                    c2353341GxV.LIZ();
                    c21623219d5.LJII = c2353341GxV;
                    c21623219d5.LIZIZ.setOnHierarchyChangeListener(null);
                }
            }
        };
    }
}
