package X;

import android.content.Context;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sbe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728830Sbe extends FrameLayout implements C0SEV {
    public static final /* synthetic */ int k = 0;
    public ImageView a;
    public TextView b;
    public View c;
    public View d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Vibrator h;
    public int i;
    public boolean j;

    @Override // X.C0SEV
    public View getContentView() {
        return this;
    }

    @Override // X.C0SEV
    public final void hide() {
        LIZLLL();
        LJFF();
        this.e = false;
    }

    @Override // X.C0SEV
    public final boolean isShowing() {
        if (!this.g && !this.f) {
            return false;
        }
        return true;
    }

    @Override // X.C0SEV
    public final void LIZJ() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = C706770RhA.LJIILIIL(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams2);
    }

    public final void LIZLLL() {
        View view;
        View view2 = this.d;
        if (view2 != null && view2.getVisibility() == 0 && (view = this.d) != null) {
            view.setVisibility(8);
        }
    }

    public final void LJI() {
        Vibrator vibrator = this.h;
        if (vibrator != null) {
            try {
                vibrator.vibrate(20L);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.edi1.int3.v.new74", "vir1", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public final void LJ() {
        if (this.g) {
            return;
        }
        View view = this.c;
        if (view != null) {
            view.setSelected(true);
        }
        this.g = true;
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -30.0f, 10.0f, 30.0f);
        rotateAnimation.setDuration(300L);
        rotateAnimation.setFillAfter(true);
        ImageView imageView = this.a;
        if (imageView != null) {
            imageView.startAnimation(rotateAnimation);
        }
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(getContext().getString(R.string.__res_0x7f1175c0));
        }
    }

    public final void LJFF() {
        if (!this.g) {
            return;
        }
        View view = this.c;
        if (view != null) {
            view.setSelected(false);
        }
        this.g = false;
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 0.0f, 10.0f, 30.0f);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setDuration(300L);
        ImageView imageView = this.a;
        Intrinsics.checkNotNull(imageView);
        imageView.startAnimation(rotateAnimation);
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(getContext().getString(R.string.__res_0x7f112689));
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.int3.v.new74", "com_ss_android_ugc_aweme_editSticker_interact_view_NewStickerDeleteView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C728830Sbe(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0fcc, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0yp_res_0x7f0aaf5c);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fvl);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.s32);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.byu);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setSelected(false);
        }
        addView(viewInflate);
        View view = this.d;
        if (view != null) {
            view.setVisibility(8);
        }
        Object systemService = context.getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        this.h = (Vibrator) systemService;
    }

    @Override // X.C0SEV
    public final int LIZIZ(int i, int i2, boolean z, boolean z2) {
        if (!this.j && z2) {
            LJI();
        }
        this.j = z2;
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    @Override // X.C0SEV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZ(int r10, int r11, boolean r12, boolean r13) {
        /*
            r9 = this;
            r5 = 3
            r4 = 2
            r3 = 0
            r2 = 1
            if (r13 == 0) goto L32
            if (r12 == 0) goto L2c
            r9.LIZLLL()
            r9.LJFF()
            r9.e = r3
            r9.f = r3
            r9.g = r3
            android.view.View r0 = r9.c
            if (r0 == 0) goto L1b
            r0.setSelected(r3)
        L1b:
            int r0 = r9.i
            if (r0 != r2) goto L90
        L1f:
            r0 = 2
        L20:
            r9.i = r0
            if (r0 == r2) goto La7
            if (r0 == r4) goto L97
            if (r0 == r5) goto L92
            r9.f = r3
            r5 = 4
            return r5
        L2c:
            r9.LJ()
            r9.e = r2
            goto L6e
        L32:
            android.graphics.Rect r8 = new android.graphics.Rect
            int r7 = r9.getLeft()
            int r6 = r9.getTop()
            int r1 = r9.getRight()
            int r0 = r9.getBottom()
            r8.<init>(r7, r6, r1, r0)
            if (r12 == 0) goto L63
            boolean r0 = r8.contains(r10, r11)
            if (r0 == 0) goto L5a
            r9.LIZLLL()
            r9.LJFF()
            int r0 = r9.i
            if (r0 != r2) goto L90
            goto L1f
        L5a:
            r9.LIZLLL()
            r9.LJFF()
            r9.e = r3
            goto L90
        L63:
            boolean r0 = r8.contains(r10, r11)
            if (r0 == 0) goto L70
            r9.LJ()
            r9.e = r2
        L6e:
            r0 = 1
            goto L20
        L70:
            r9.LJFF()
            android.view.View r0 = r9.d
            if (r0 == 0) goto L86
            int r1 = r0.getVisibility()
            r0 = 8
            if (r1 != r0) goto L86
            android.view.View r0 = r9.d
            if (r0 == 0) goto L86
            r0.setVisibility(r3)
        L86:
            boolean r0 = r9.e
            if (r0 == 0) goto L8e
            r9.e = r3
            r0 = 3
            goto L20
        L8e:
            r9.e = r3
        L90:
            r0 = -1
            goto L20
        L92:
            r9.LJI()
            r5 = 2
            return r5
        L97:
            r9.e = r3
            r9.f = r3
            r9.g = r3
            android.view.View r0 = r9.c
            if (r0 == 0) goto La4
            r0.setSelected(r3)
        La4:
            r9.f = r3
            return r5
        La7:
            boolean r0 = r9.f
            if (r0 != 0) goto Lb2
            r9.LJI()
            r9.f = r2
            r5 = 1
            return r5
        Lb2:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C728830Sbe.LIZ(int, int, boolean, boolean):int");
    }
}
