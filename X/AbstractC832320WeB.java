package X;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WeB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC832320WeB extends FrameLayout {
    public float a;
    public float b;
    public long c;
    public RunnableC832330WeC d;
    public int e;
    public int f;
    public int g;
    public boolean h;

    public abstract void LIZ();

    public final boolean getAutoToEdge() {
        return this.h;
    }

    public final void LIZIZ() {
        this.e = UIUtils.getScreenWidth(getContext()) - getWidth();
        this.f = UIUtils.getScreenHeight(getContext());
    }

    public final void setAutoToEdge(boolean z) {
        this.h = z;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        LIZIZ();
        float f = 0;
        RunnableC832330WeC runnableC832330WeC = this.d;
        if (runnableC832330WeC != null) {
            float y = getY();
            runnableC832330WeC.b = f;
            runnableC832330WeC.c = y;
            runnableC832330WeC.d = System.currentTimeMillis();
            runnableC832330WeC.a.post(runnableC832330WeC);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(0);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2).setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            r2 = 0
            if (r7 == 0) goto L13
            int r1 = r7.getAction()
            r3 = 1
            if (r1 == 0) goto L80
            r0 = 2
            if (r1 == r3) goto L4a
            if (r1 == r0) goto L1f
            r0 = 3
            if (r1 == r0) goto L4a
        L12:
            r2 = 1
        L13:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto Lca
            boolean r5 = r0.booleanValue()
            goto La6
        L1f:
            float r2 = r6.b
            float r0 = r7.getRawY()
            float r2 = r2 + r0
            float r0 = r6.a
            float r2 = r2 - r0
            int r0 = r6.g
            float r1 = (float) r0
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 >= 0) goto L31
            r2 = r1
        L31:
            int r1 = r6.f
            int r0 = r6.getHeight()
            int r1 = r1 - r0
            float r0 = (float) r1
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L46
            int r0 = r6.f
            float r2 = (float) r0
            int r0 = r6.getHeight()
            float r0 = (float) r0
            float r2 = r2 - r0
        L46:
            r6.setY(r2)
            goto L12
        L4a:
            boolean r0 = r6.h
            if (r0 == 0) goto L69
            r6.getX()
            float r1 = (float) r2
            X.0WeC r2 = r6.d
            if (r2 == 0) goto L69
            float r0 = r6.getY()
            r2.b = r1
            r2.c = r0
            long r0 = java.lang.System.currentTimeMillis()
            r2.d = r0
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = r2.a
            r0.post(r2)
        L69:
            int r0 = r7.getAction()
            if (r0 != r3) goto L12
            long r3 = java.lang.System.currentTimeMillis()
            long r0 = r6.c
            long r3 = r3 - r0
            r1 = 150(0x96, double:7.4E-322)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L12
            r6.LIZ()
            goto L12
        L80:
            r6.getX()
            float r0 = r6.getY()
            r6.b = r0
            r7.getRawX()
            float r0 = r7.getRawY()
            r6.a = r0
            long r0 = java.lang.System.currentTimeMillis()
            r6.c = r0
            r6.LIZIZ()
            X.0WeC r1 = r6.d
            if (r1 == 0) goto L12
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = r1.a
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r0, r1)
            goto L12
        La6:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lbd
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lbd
            if (r0 == 0) goto Lc9
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lbd
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lbd
            if (r0 == 0) goto Lc9
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> Lbd
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> Lbd
            return r5
        Lbd:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.flo5.FlowerFloatView"
            java.lang.String r0 = "com_ss_android_ugc_aweme_flower_FlowerFloatView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lc9:
            return r5
        Lca:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC832320WeB.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC832320WeB(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = true;
        this.d = new RunnableC832330WeC((C832360WeF) this);
        this.g = UIUtils.getStatusBarHeight(getContext());
        setClickable(true);
        setLongClickable(true);
        LIZIZ();
    }
}
