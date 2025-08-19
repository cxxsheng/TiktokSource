package com.bytedance.android.gamecp.business.gamedetail.component.tab;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GameDetailTabViewPager extends ViewPager {
    public RecyclerView a;

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i) throws Resources.NotFoundException {
        super.setCurrentItem(i, false);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.tab.GameDetailTabViewPager", "com_bytedance_android_gamecp_business_gamedetail_component_tab_GameDetailTabViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L5
            r7.getAction()
        L5:
            int r0 = r6.getCurrentItem()
            android.view.View r1 = r6.getChildAt(r0)
            if (r1 == 0) goto L5d
            androidx.recyclerview.widget.RecyclerView r0 = r6.a
            if (r0 != 0) goto L1d
            java.lang.String r0 = "HorizontalListView"
            android.view.View r0 = r1.findViewWithTag(r0)
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            r6.a = r0
        L1d:
            androidx.recyclerview.widget.RecyclerView r5 = r6.a
            if (r5 == 0) goto L5d
            r0 = 1
            boolean r0 = r5.canScrollVertically(r0)
            if (r0 != 0) goto L5d
            r4 = 0
            if (r7 == 0) goto L5a
            float r0 = r7.getX()
            int r3 = (int) r0
            float r0 = r7.getY()
            int r2 = (int) r0
        L35:
            if (r3 < 0) goto L5d
            if (r2 < 0) goto L5d
            int r1 = r5.getRight()
            int r0 = r5.getLeft()
            int r1 = r1 - r0
            if (r3 >= r1) goto L5d
            int r1 = r5.getBottom()
            int r0 = r5.getTop()
            int r1 = r1 - r0
            if (r2 >= r1) goto L5d
        L4f:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            if (r0 == 0) goto L81
            boolean r5 = r0.booleanValue()
            goto L62
        L5a:
            r3 = 0
            r2 = 0
            goto L35
        L5d:
            boolean r4 = super.onInterceptTouchEvent(r7)
            goto L4f
        L62:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L74
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L74
            if (r0 == 0) goto L80
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L74
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L74
            if (r0 == 0) goto L80
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L74
            return r5
        L74:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.g.bu.gam2.com3.tab.GameDetailTabViewPager"
            java.lang.String r0 = "com_bytedance_android_gamecp_business_gamedetail_component_tab_GameDetailTabViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L80:
            return r5
        L81:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.tab.GameDetailTabViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void setCurrentItem(int i, boolean z) throws Resources.NotFoundException {
        super.setCurrentItem(i, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameDetailTabViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.046g
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                this.a.a = null;
            }
        });
    }
}
