package X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.floating.FoldWindowDetectListener;
import com.bytedance.android.xr.floating.XrFloatingWindowView;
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

/* renamed from: X.0kYZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328120kYZ extends XrFloatingWindowView.XrFloatingDisplayView implements InterfaceC1296940jkH {
    public float A;
    public final List<Rect> B;
    public float C;
    public final int[] D;
    public final int[] E;
    public boolean F;
    public final ImageView G;
    public final ImageView H;
    public final FrameLayout I;

    /* renamed from: J, reason: collision with root package name */
    public final LinearLayout f3190J;
    public final /* synthetic */ XrFloatingWindowView K;
    public InterfaceC1328140kYb x;
    public final int[] y;
    public boolean z;

    @Override // com.bytedance.android.xr.floating.XrFloatingWindowView.XrFloatingDisplayView
    public float getFoldPercent() {
        return this.C;
    }

    @Override // com.bytedance.android.xr.floating.XrFloatingWindowView.XrFloatingDisplayView
    public float getMoveStartPercent() {
        return this.A;
    }

    @Override // com.bytedance.android.xr.floating.XrFloatingWindowView.XrFloatingDisplayView
    public final void LJIIIIZZ() {
        this.A = this.C;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1297100jkX.LIZ(this, null);
    }

    private final int getArrowWidth() {
        AhaUtil.Companion.getClass();
        return C1865690yXc.LIZ(20.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1297100jkX.LIZ(this, this);
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0kYa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIJJI();
                this.a.LJIIJ();
            }
        }, 10L);
    }

    @Override // com.bytedance.android.xr.floating.XrFloatingWindowView.XrFloatingDisplayView
    public final boolean LJII() {
        FoldWindowDetectListener foldWindowDetectListener;
        if (Math.abs(this.C) >= 1.0f) {
            AbstractC1822440xPr abstractC1822440xPr = this.K.LJIIIIZZ;
            if ((abstractC1822440xPr instanceof FoldWindowDetectListener) && (foldWindowDetectListener = (FoldWindowDetectListener) abstractC1822440xPr) != null) {
                foldWindowDetectListener.LJIJJ(false, false, null, false, true);
                return true;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI() {
        /*
            r5 = this;
            int r0 = r5.getWidth()
            if (r0 == 0) goto L68
            int r0 = r5.getHeight()
            if (r0 == 0) goto L68
            r0 = 2131413933(0x7f0acbad, float:1.84491E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            r0 = 2131377305(0x7f0a3c99, float:1.837481E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            r3 = 0
            if (r2 == 0) goto L6c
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
        L3b:
            android.widget.LinearLayout r0 = r5.f3190J
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            java.lang.String r0 = "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
            int r0 = r1.leftMargin
            if (r0 == r4) goto L4f
            r1.leftMargin = r4
            r3 = 1
        L4f:
            int r0 = r1.topMargin
            if (r0 == r2) goto L56
            r1.topMargin = r2
            r3 = 1
        L56:
            int r0 = r1.rightMargin
            if (r0 == r4) goto L5d
            r1.rightMargin = r4
            r3 = 1
        L5d:
            int r0 = r1.bottomMargin
            if (r0 == r2) goto L69
            r1.bottomMargin = r2
        L63:
            android.widget.LinearLayout r0 = r5.f3190J
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r1)
        L68:
            return
        L69:
            if (r3 == 0) goto L68
            goto L63
        L6c:
            if (r0 == 0) goto L8a
            int r1 = r0.getHeight()
            com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
            r0.getClass()
            r0 = 1117782016(0x42a00000, float:80.0)
            int r0 = X.C1865690yXc.LIZ(r0)
            if (r1 >= r0) goto L8a
            r0 = 1086324736(0x40c00000, float:6.0)
            int r4 = X.C1865690yXc.LIZ(r0)
            int r2 = X.C1865690yXc.LIZ(r0)
            goto L3b
        L8a:
            r2 = 0
            r4 = 0
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1328120kYZ.LJIIJJI():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ() {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1328120kYZ.LJIIJ():void");
    }

    public final void setFloatingWindowStateChangeListener(InterfaceC1328140kYb interfaceC1328140kYb) {
        this.x = interfaceC1328140kYb;
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        LJIIJJI();
        LJIIJ();
    }

    @Override // com.bytedance.android.xr.floating.XrFloatingWindowView.XrFloatingDisplayView
    public final int LJI(boolean z) {
        FrameLayout.LayoutParams layoutParams;
        int i;
        ViewGroup.LayoutParams layoutParams2 = this.f3190J.getLayoutParams();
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

    @Override // com.bytedance.android.xr.floating.XrFloatingWindowView.XrFloatingDisplayView, com.bytedance.android.xr.business.floatwindow.MovedFrameLayout, com.bytedance.android.xr.business.floatwindow.RoundKornerFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.flo1.XrFloatingWindowView$XrFoldDisplayView", "com_bytedance_android_xr_floating_XrFloatingWindowView$XrFoldDisplayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1296940jkH
    public final boolean LIZ(MotionEvent motionEvent) {
        boolean z = false;
        if (motionEvent == null) {
            return false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, this.y);
        int[] iArr = this.y;
        if (motionEvent.getRawX() > iArr[0] && motionEvent.getRawX() < iArr[0] + getWidth() && motionEvent.getRawY() > iArr[1] && motionEvent.getRawY() < iArr[1] + getHeight()) {
            z = true;
        }
        return !z;
    }

    @Override // com.bytedance.android.xr.floating.XrFloatingWindowView.XrFloatingDisplayView
    public final void LJ(View view, ViewGroup.LayoutParams lp) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(lp, "lp");
        this.I.addView(view, lp);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1328120kYZ(XrFloatingWindowView xrFloatingWindowView, Context context) {
        super(xrFloatingWindowView, context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.K = xrFloatingWindowView;
        this.y = new int[2];
        this.B = CollectionsKt__CollectionsJVMKt.listOf(new Rect(0, 0, getWidth(), getHeight()));
        this.D = new int[2];
        this.E = new int[2];
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.__res_0x7f082669);
        this.G = imageView;
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.__res_0x7f082669);
        imageView2.setScaleX(-1.0f);
        this.H = imageView2;
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        this.I = frameLayout;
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
        addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        this.f3190J = linearLayout;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            ((Rect) CollectionsKt___CollectionsKt.first((List) this.B)).set(0, 0, getWidth(), getHeight());
            ViewCompat.setSystemGestureExclusionRects(this, this.B);
            LJIIJJI();
            LJIIJ();
        }
    }
}
