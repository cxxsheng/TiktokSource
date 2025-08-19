package X;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04DZ, reason: invalid class name */
/* loaded from: classes12.dex */
public class C04DZ extends ViewPager {
    public boolean a;

    public final void setNoScroll(boolean z) {
        this.a = z;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i) throws Resources.NotFoundException {
        super.setCurrentItem(i, false);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent arg0) {
        boolean z;
        Intrinsics.checkNotNullParameter(arg0, "arg0");
        if (!this.a && super.onInterceptTouchEvent(arg0)) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, arg0, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.due.NoScrollViewPager", "com_ss_android_ugc_aweme_commerce_challenge_impl_duet_NoScrollViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r5 = "c.s.a.u.aw.com15.due.NoScrollViewPager"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r0 = "arg0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r6.a     // Catch: java.lang.Exception -> L17
            if (r0 != 0) goto L33
            boolean r0 = super.onTouchEvent(r7)     // Catch: java.lang.Exception -> L17
            if (r0 == 0) goto L33
            r0 = 1
            goto L34
        L17:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_commerce_challenge_impl_duet_NoScrollViewPager__onTouchEvent$___twin___"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
            r6.getCurrentItem()
            androidx.viewpager.widget.PagerAdapter r0 = r6.getAdapter()
            if (r0 == 0) goto L30
            androidx.viewpager.widget.PagerAdapter r0 = r6.getAdapter()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.getCount()
        L30:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L33:
            r0 = 0
        L34:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L57
            boolean r2 = r0.booleanValue()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L50
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L50
            if (r0 == 0) goto L56
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L50
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L50
            if (r0 == 0) goto L56
            defpackage.v2.LIZJ(r2, r7, r6)     // Catch: java.lang.Exception -> L50
            return r2
        L50:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_commerce_challenge_impl_duet_NoScrollViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        L56:
            return r2
        L57:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C04DZ.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        super.scrollTo(i, i2);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void setCurrentItem(int i, boolean z) throws Resources.NotFoundException {
        super.setCurrentItem(i, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04DZ(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04DZ(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
