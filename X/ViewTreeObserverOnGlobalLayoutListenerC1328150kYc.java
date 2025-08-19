package X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.floating.XrFloatingWindow;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0kYc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1328150kYc extends XrFloatingWindow.FloatingView implements ViewTreeObserver.OnGlobalLayoutListener {
    public InterfaceC1328140kYb o;
    public boolean p;
    public float q;
    public final List<Rect> r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public float f3191t;
    public final int[] u;
    public final FrameLayout v;
    public final ImageView w;
    public final ImageView x;
    public final LinearLayout y;

    @Override // com.bytedance.android.xr.floating.XrFloatingWindow.FloatingView
    public final boolean LJ() {
        return this.p;
    }

    @Override // com.bytedance.android.xr.floating.XrFloatingWindow.FloatingView
    public float getFoldPercent() {
        return this.f3191t;
    }

    @Override // com.bytedance.android.xr.floating.XrFloatingWindow.FloatingView
    public float getMoveStartPercent() {
        return this.q;
    }

    @Override // com.bytedance.android.xr.floating.XrFloatingWindow.FloatingView
    public final void LIZLLL() {
        this.q = this.f3191t;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        LJI();
        LJFF();
    }

    private final int getArrowWidth() {
        AhaUtil.Companion.getClass();
        return C1865690yXc.LIZ(20.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(getViewTreeObserver(), this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), this);
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0kYd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJI();
                this.a.LJFF();
            }
        }, 10L);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI() {
        /*
            r5 = this;
            r0 = 2131413933(0x7f0acbad, float:1.84491E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            r0 = 2131377305(0x7f0a3c99, float:1.837481E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            r3 = 0
            if (r2 == 0) goto L60
            int r1 = r5.getWidth()
            int r0 = r2.getWidth()
            int r1 = r1 - r0
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r3)
            int r4 = r0 / 2
            int r1 = r5.getHeight()
            int r0 = r2.getHeight()
            int r1 = r1 - r0
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r3)
            int r2 = r0 / 2
        L2f:
            android.widget.LinearLayout r0 = r5.y
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            java.lang.String r0 = "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
            int r0 = r1.leftMargin
            if (r0 == r4) goto L43
            r1.leftMargin = r4
            r3 = 1
        L43:
            int r0 = r1.topMargin
            if (r0 == r2) goto L4a
            r1.topMargin = r2
            r3 = 1
        L4a:
            int r0 = r1.rightMargin
            if (r0 == r4) goto L51
            r1.rightMargin = r4
            r3 = 1
        L51:
            int r0 = r1.bottomMargin
            if (r0 == r2) goto L5d
            r1.bottomMargin = r2
        L57:
            android.widget.LinearLayout r0 = r5.y
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r1)
        L5c:
            return
        L5d:
            if (r3 == 0) goto L5c
            goto L57
        L60:
            if (r0 == 0) goto L76
            int r1 = r0.getHeight()
            com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
            r0.getClass()
            r0 = 1117782016(0x42a00000, float:80.0)
            int r0 = X.C1865690yXc.LIZ(r0)
            if (r1 < r0) goto L76
            r2 = 0
            r4 = 0
            goto L2f
        L76:
            com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
            r0.getClass()
            r0 = 1086324736(0x40c00000, float:6.0)
            int r4 = X.C1865690yXc.LIZ(r0)
            int r2 = X.C1865690yXc.LIZ(r0)
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewTreeObserverOnGlobalLayoutListenerC1328150kYc.LJI():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewTreeObserverOnGlobalLayoutListenerC1328150kYc.LJFF():void");
    }

    public final void setFloatingWindowStateChangeListener(InterfaceC1328140kYb interfaceC1328140kYb) {
        this.o = interfaceC1328140kYb;
    }

    @Override // com.bytedance.android.xr.floating.XrFloatingWindow.FloatingView
    public final int LIZJ(boolean z) {
        FrameLayout.LayoutParams layoutParams;
        int i;
        ViewGroup.LayoutParams layoutParams2 = this.y.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            if (z) {
                i = layoutParams.leftMargin;
            } else {
                i = layoutParams.rightMargin;
            }
            return i + getArrowWidth();
        }
        return 0;
    }

    @Override // com.bytedance.android.xr.floating.XrFloatingWindow.FloatingView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.flo1.XrFloatingWindow$FoldView", "com_bytedance_android_xr_floating_XrFloatingWindow$FoldView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.xr.floating.XrFloatingWindow.FloatingView
    public final void LIZ(View view, ViewGroup.LayoutParams lp) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(lp, "lp");
        this.v.addView(view, lp);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewTreeObserverOnGlobalLayoutListenerC1328150kYc(XrFloatingWindow xrFloatingWindow, Context context) {
        super(xrFloatingWindow, context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.r = CollectionsKt__CollectionsJVMKt.listOf(new Rect(0, 0, getWidth(), getHeight()));
        this.u = new int[2];
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        this.v = frameLayout;
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.__res_0x7f082669);
        this.w = imageView;
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.__res_0x7f082669);
        imageView2.setScaleX(-1.0f);
        this.x = imageView2;
        LinearLayout linearLayout = new LinearLayout(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060188));
        AhaUtil.Companion.getClass();
        gradientDrawable.setCornerRadius(C1865690yXc.LIZ(12.0f));
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(C1865690yXc.LIZ(20.0f), C1865690yXc.LIZ(20.0f)));
        linearLayout.addView(new Space(context), new LinearLayout.LayoutParams(0, 1, 1.0f));
        linearLayout.addView(imageView2, new LinearLayout.LayoutParams(C1865690yXc.LIZ(20.0f), C1865690yXc.LIZ(20.0f)));
        linearLayout.setVisibility(4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        if (xrFloatingWindow.LIZIZ.getFoldWhenFirstShow()) {
            layoutParams.leftMargin = C1865690yXc.LIZ(6.0f);
            layoutParams.rightMargin = C1865690yXc.LIZ(6.0f);
        }
        addView(linearLayout, layoutParams);
        this.y = linearLayout;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            ((Rect) CollectionsKt___CollectionsKt.first((List) this.r)).set(0, 0, getWidth(), getHeight());
            ViewCompat.setSystemGestureExclusionRects(this, this.r);
        }
    }
}
