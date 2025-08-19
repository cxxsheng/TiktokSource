package com.bytedance.android.livesdk.drawer;

import X.C0XNL;
import X.InterfaceC1214290hay;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.drawerlayout.widget.DrawerLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.drawer.LiveDrawerLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class LiveDrawerLayout extends DrawerLayout {
    public int a;
    public float b;
    public float c;
    public boolean d;
    public InterfaceC1214290hay e;
    public List<DrawerLayout.DrawerListener> f;

    public void setDrawerLayoutInterceptor(InterfaceC1214290hay interfaceC1214290hay) {
        this.e = interfaceC1214290hay;
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout
    public final void addDrawerListener(DrawerLayout.DrawerListener drawerListener) {
        super.addDrawerListener(drawerListener);
        if (this.f == null) {
            this.f = new ArrayList();
        }
        this.f.add(drawerListener);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout
    public final void removeDrawerListener(DrawerLayout.DrawerListener drawerListener) {
        super.removeDrawerListener(drawerListener);
        List<DrawerLayout.DrawerListener> list = this.f;
        if (list != null && ((ArrayList) list).contains(drawerListener)) {
            ((ArrayList) this.f).remove(drawerListener);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        try {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.dra6.liv59", "com_bytedance_android_livesdk_drawer_LiveDrawerLayout__onTouchEvent$___twin___", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            zOnTouchEvent = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.dra6.liv59", "com_bytedance_android_livesdk_drawer_LiveDrawerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009f  */
    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r4 = "c.b.a.li.dra6.liv59"
            java.lang.String r3 = "1"
            r6 = 0
            float r5 = r8.getX()     // Catch: java.lang.IllegalArgumentException -> L6a
            float r2 = r8.getY()     // Catch: java.lang.IllegalArgumentException -> L6a
            int r1 = r8.getAction()     // Catch: java.lang.IllegalArgumentException -> L6a
            if (r1 == 0) goto L56
            r0 = 2
            if (r1 != r0) goto L5a
            float r1 = r7.b     // Catch: java.lang.IllegalArgumentException -> L6a
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto L21
            boolean r0 = r7.d     // Catch: java.lang.IllegalArgumentException -> L6a
            if (r0 != 0) goto L21
            goto L75
        L21:
            float r5 = r5 - r1
            float r0 = java.lang.Math.abs(r5)     // Catch: java.lang.IllegalArgumentException -> L6a
            int r5 = (int) r0     // Catch: java.lang.IllegalArgumentException -> L6a
            float r0 = r7.c     // Catch: java.lang.IllegalArgumentException -> L6a
            float r2 = r2 - r0
            float r0 = java.lang.Math.abs(r2)     // Catch: java.lang.IllegalArgumentException -> L6a
            int r2 = (int) r0     // Catch: java.lang.IllegalArgumentException -> L6a
            int r1 = r5 * r5
            int r0 = r2 * r2
            int r1 = r1 + r0
            int r0 = r7.a     // Catch: java.lang.IllegalArgumentException -> L6a
            int r0 = r0 * r0
            if (r1 <= r0) goto L5a
            boolean r0 = r7.d     // Catch: java.lang.IllegalArgumentException -> L6a
            if (r0 != 0) goto L42
            int r0 = r2 * 4
            if (r5 >= r0) goto L42
            goto L75
        L42:
            boolean r0 = r7.d     // Catch: java.lang.IllegalArgumentException -> L6a
            if (r0 == 0) goto L5a
            int r0 = r2 * 4
            if (r5 <= r0) goto L75
            X.0hay r0 = r7.e     // Catch: java.lang.IllegalArgumentException -> L6a
            if (r0 == 0) goto L54
            boolean r0 = r0.onInterceptTouchEvent(r8)     // Catch: java.lang.IllegalArgumentException -> L6a
            if (r0 != 0) goto L75
        L54:
            r6 = 1
            goto L75
        L56:
            r7.b = r5     // Catch: java.lang.IllegalArgumentException -> L6a
            r7.c = r2     // Catch: java.lang.IllegalArgumentException -> L6a
        L5a:
            X.0hay r0 = r7.e     // Catch: java.lang.IllegalArgumentException -> L6a
            if (r0 == 0) goto L65
            boolean r0 = r0.onInterceptTouchEvent(r8)     // Catch: java.lang.IllegalArgumentException -> L6a
            if (r0 != 0) goto L65
            goto L75
        L65:
            boolean r6 = super.onInterceptTouchEvent(r8)     // Catch: java.lang.IllegalArgumentException -> L6a
            goto L75
        L6a:
            r2 = move-exception
            java.lang.String r1 = "java/lang/IllegalArgumentException"
            java.lang.String r0 = "com_bytedance_android_livesdk_drawer_LiveDrawerLayout__onInterceptTouchEvent$___twin___"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r0, r1, r3)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)
        L75:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            if (r0 == 0) goto L9f
            boolean r5 = r0.booleanValue()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L96
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L96
            if (r0 == 0) goto L9e
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L96
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L96
            if (r0 == 0) goto L9e
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)     // Catch: java.lang.Exception -> L96
            defpackage.v2.LIZIZ(r5, r8, r7)     // Catch: java.lang.Exception -> L96
            return r5
        L96:
            r2 = move-exception
            java.lang.String r1 = "com_bytedance_android_livesdk_drawer_LiveDrawerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r1, r0, r3)
        L9e:
            return r5
        L9f:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.drawer.LiveDrawerLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public LiveDrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LiveDrawerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        context.getResources().getDisplayMetrics();
        this.a = viewConfiguration.getScaledTouchSlop();
        addDrawerListener(new DrawerLayout.DrawerListener() { // from class: X.0hax
            @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public final void onDrawerOpened(View view) {
                this.LIZ.d = true;
            }

            @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public final void onDrawerStateChanged(int i2) {
                if (i2 == 0) {
                    this.LIZ.getClass();
                }
            }

            @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public final void onDrawerClosed(View view) {
                LiveDrawerLayout liveDrawerLayout = this.LIZ;
                liveDrawerLayout.d = false;
                liveDrawerLayout.getClass();
            }

            @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public final void onDrawerSlide(View view, float f) {
                this.LIZ.getClass();
            }
        });
    }
}
