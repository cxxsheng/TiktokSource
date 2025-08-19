package X;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.legacy.widget.Space;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.google.android.material.appbar.AppBarLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import java.util.LinkedList;

/* renamed from: X.1EYy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2287531EYy implements C1EZ2, ValueAnimator.AnimatorUpdateListener {
    public View a;
    public final View b;
    public View c;
    public View d;
    public View e;
    public int f;
    public boolean g = true;
    public boolean h = true;
    public C2287541EYz i = new C2287541EYz();

    public final boolean LIZ() {
        if (this.h && this.i.LIZ(this.a)) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (this.g && this.i.LIZIZ(this.a)) {
            return true;
        }
        return false;
    }

    public C2287531EYy(View view) {
        this.c = view;
        this.b = view;
        this.a = view;
    }

    public final C2287531EYy LJ(int i) {
        View view = this.c;
        if (view != null && i != 0) {
            if (i < 0) {
                float f = InterpolatorC2287511EYw.LIZIZ;
                if (!view.canScrollVertically(1)) {
                    return null;
                }
            } else {
                View view2 = this.c;
                float f2 = InterpolatorC2287511EYw.LIZIZ;
                if (!view2.canScrollVertically(-1)) {
                    return null;
                }
            }
            this.f = i;
            return this;
        }
        return null;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            float scaleY = (iIntValue - this.f) * this.c.getScaleY();
            View view = this.c;
            if (view instanceof AbsListView) {
                float f = InterpolatorC2287511EYw.LIZIZ;
                ((AbsListView) view).scrollListBy((int) scaleY);
            } else {
                view.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        this.f = iIntValue;
    }

    public static View LIZJ(View view, View view2, PointF pointF) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            PointF pointF2 = new PointF();
            while (childCount > 0) {
                childCount--;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                if (InterpolatorC2287511EYw.LJ(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, pointF.x, pointF.y, pointF2)) {
                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewPager) || !InterpolatorC2287511EYw.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) {
                        pointF.offset(pointF2.x, pointF2.y);
                        View viewLIZJ = LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, view2, pointF);
                        pointF.offset(-pointF2.x, -pointF2.y);
                        return viewLIZJ;
                    }
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                }
            }
        }
        return view2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(int r7, int r8, int r9) {
        /*
            r6 = this;
            r4 = 0
            r2 = 0
            r5 = -1
            if (r8 == r5) goto L61
            android.view.View r0 = r6.b
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r8)
            if (r1 == 0) goto L61
            if (r7 <= 0) goto L56
            float r0 = (float) r7
            r1.setTranslationY(r0)
            r3 = 1
        L14:
            if (r9 == r5) goto L4d
            android.view.View r0 = r6.b
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r9)
            if (r1 == 0) goto L4d
            if (r7 >= 0) goto L42
            float r0 = (float) r7
            r1.setTranslationY(r0)
        L24:
            android.view.View r0 = r6.b
            r0.setTranslationY(r4)
        L29:
            android.view.View r1 = r6.d
            if (r1 == 0) goto L35
            int r0 = java.lang.Math.max(r2, r7)
            float r0 = (float) r0
            r1.setTranslationY(r0)
        L35:
            android.view.View r1 = r6.e
            if (r1 == 0) goto L41
            int r0 = java.lang.Math.min(r2, r7)
            float r0 = (float) r0
            r1.setTranslationY(r0)
        L41:
            return
        L42:
            float r0 = r1.getTranslationY()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 >= 0) goto L4d
            r1.setTranslationY(r4)
        L4d:
            if (r3 != 0) goto L24
            android.view.View r1 = r6.b
            float r0 = (float) r7
            r1.setTranslationY(r0)
            goto L29
        L56:
            float r0 = r1.getTranslationY()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 <= 0) goto L61
            r1.setTranslationY(r4)
        L61:
            r3 = 0
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2287531EYy.LIZLLL(int, int, int):void");
    }

    public final void LJFF(C2287631EZi c2287631EZi, View view, View view2) {
        boolean z;
        View view3 = this.a;
        boolean zIsInEditMode = view3.isInEditMode();
        View view4 = null;
        while (true) {
            if (view4 != null) {
                if (!(view4 instanceof NestedScrollingParent) || (view4 instanceof NestedScrollingChild)) {
                    break;
                } else {
                    z = false;
                }
            } else {
                z = true;
            }
            LinkedList linkedList = new LinkedList();
            linkedList.add(view3);
            View view5 = null;
            while (true) {
                if (linkedList.size() > 0) {
                    if (view5 != null) {
                        break;
                    }
                    View view6 = (View) linkedList.poll();
                    if (view6 != null) {
                        if ((z || view6 != view3) && InterpolatorC2287511EYw.LIZLLL(view6)) {
                            view5 = view6;
                        } else if (view6 instanceof ViewGroup) {
                            ViewGroup viewGroup = (ViewGroup) view6;
                            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                                linkedList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i));
                            }
                        }
                    }
                } else if (view5 == null) {
                    view5 = view3;
                }
            }
            if (view5 == view4) {
                break;
            }
            if (!zIsInEditMode) {
                try {
                    if (view5 instanceof CoordinatorLayout) {
                        c2287631EZi.LIZ.setNestedScrollingEnabled(false);
                        ViewGroup viewGroup2 = (ViewGroup) view5;
                        int childCount = viewGroup2.getChildCount();
                        while (true) {
                            childCount--;
                            if (childCount >= 0) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, childCount);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof AppBarLayout) {
                                    ((AppBarLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.1EZ0
                                        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                                        public final void onOffsetChanged(AppBarLayout appBarLayout, int i2) {
                                            boolean z2;
                                            C1EZ2 c1ez2 = this;
                                            boolean z3 = true;
                                            if (i2 >= 0) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            if (appBarLayout.getTotalScrollRange() + i2 > 0) {
                                                z3 = false;
                                            }
                                            C2287531EYy c2287531EYy = (C2287531EYy) c1ez2;
                                            c2287531EYy.g = z2;
                                            c2287531EYy.h = z3;
                                        }
                                    });
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
            view3 = view5;
            view4 = view5;
        }
        this.c = view4;
        if (view != null || view2 != null) {
            this.d = view;
            this.e = view2;
            FrameLayout frameLayout = new FrameLayout(this.a.getContext());
            SmartRefreshLayout smartRefreshLayout = c2287631EZi.LIZ;
            smartRefreshLayout.getLayout();
            int iIndexOfChild = smartRefreshLayout.indexOfChild(this.a);
            SmartRefreshLayout smartRefreshLayout2 = c2287631EZi.LIZ;
            smartRefreshLayout2.getLayout();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(smartRefreshLayout2, this.a);
            frameLayout.addView(this.a, 0, new ViewGroup.LayoutParams(-1, -1));
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            SmartRefreshLayout smartRefreshLayout3 = c2287631EZi.LIZ;
            smartRefreshLayout3.getLayout();
            smartRefreshLayout3.addView(frameLayout, iIndexOfChild, layoutParams);
            this.a = frameLayout;
            if (view != null) {
                view.setTag("fixed-top");
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                ViewGroup viewGroup3 = (ViewGroup) view.getParent();
                int iIndexOfChild2 = viewGroup3.indexOfChild(view);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, view);
                layoutParams2.height = InterpolatorC2287511EYw.LJFF(view);
                viewGroup3.addView(new Space(this.a.getContext(), null), iIndexOfChild2, layoutParams2);
                frameLayout.addView(view, 1, layoutParams2);
            }
            if (view2 != null) {
                view2.setTag("fixed-bottom");
                ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                ViewGroup viewGroup4 = (ViewGroup) view2.getParent();
                int iIndexOfChild3 = viewGroup4.indexOfChild(view2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup4, view2);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(layoutParams3);
                layoutParams3.height = InterpolatorC2287511EYw.LJFF(view2);
                viewGroup4.addView(new Space(this.a.getContext(), null), iIndexOfChild3, layoutParams3);
                layoutParams4.gravity = 80;
                frameLayout.addView(view2, 1, layoutParams4);
            }
        }
    }
}
