package X;

import O.O;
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
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BnS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C302990BnS extends FrameLayout implements C0SEW {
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

    @Override // X.C0SEW
    public View getContentView() {
        return this;
    }

    @Override // X.C0SEW
    public final void hide() {
        LIZJ();
        LJ();
        this.e = false;
    }

    public final void LIZJ() {
        View view = this.d;
        Intrinsics.checkNotNull(view);
        if (view.getVisibility() == 0) {
            View view2 = this.d;
            Intrinsics.checkNotNull(view2);
            view2.setVisibility(8);
        }
    }

    public final void LIZLLL() {
        if (this.g) {
            return;
        }
        View view = this.c;
        Intrinsics.checkNotNull(view);
        view.setSelected(true);
        this.g = true;
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -30.0f, 10.0f, 30.0f);
        rotateAnimation.setDuration(300L);
        rotateAnimation.setFillAfter(true);
        ImageView imageView = this.a;
        Intrinsics.checkNotNull(imageView);
        imageView.startAnimation(rotateAnimation);
        TextView textView = this.b;
        Intrinsics.checkNotNull(textView);
        textView.setText(getContext().getString(R.string.__res_0x7f118827));
    }

    public final void LJ() {
        if (!this.g) {
            return;
        }
        View view = this.c;
        Intrinsics.checkNotNull(view);
        view.setSelected(false);
        this.g = false;
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 0.0f, 10.0f, 30.0f);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setDuration(300L);
        ImageView imageView = this.a;
        Intrinsics.checkNotNull(imageView);
        imageView.startAnimation(rotateAnimation);
        TextView textView = this.b;
        Intrinsics.checkNotNull(textView);
        textView.setText(getContext().getString(R.string.__res_0x7f118812));
    }

    public final void LJFF() {
        Vibrator vibrator = this.h;
        if (vibrator != null) {
            try {
                vibrator.vibrate(20L);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.edi.st.int3.new74", "vib1", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "vibrator", O.C("in NewStickerDeleteView: ", th.getMessage()));
            }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.edi.st.int3.new74", "com_ss_android_ugc_aweme_teen_edit_sticker_interact_NewStickerDeleteView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C302990BnS(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d35f9, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0yp_res_0x7f0aaf5c);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fvl);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.s32);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.byu);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setSelected(false);
        addView(viewInflate);
        View view = this.d;
        Intrinsics.checkNotNull(view);
        view.setVisibility(8);
        Object systemService = context.getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        this.h = (Vibrator) systemService;
    }

    @Override // X.C0SEW
    public final int LIZIZ(int i, int i2, boolean z, boolean z2) {
        if (!this.j && z2) {
            LJFF();
        }
        this.j = z2;
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    @Override // X.C0SEW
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
            if (r13 == 0) goto L33
            if (r12 == 0) goto L2d
            r9.LIZJ()
            r9.LJ()
            r9.e = r3
            r9.f = r3
            r9.g = r3
            android.view.View r0 = r9.c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.setSelected(r3)
            int r0 = r9.i
            if (r0 != r2) goto L93
        L20:
            r0 = 2
        L21:
            r9.i = r0
            if (r0 == r2) goto Lab
            if (r0 == r4) goto L9a
            if (r0 == r5) goto L95
            r9.f = r3
            r5 = 4
            return r5
        L2d:
            r9.LIZLLL()
            r9.e = r2
            goto L6f
        L33:
            android.graphics.Rect r8 = new android.graphics.Rect
            int r7 = r9.getLeft()
            int r6 = r9.getTop()
            int r1 = r9.getRight()
            int r0 = r9.getBottom()
            r8.<init>(r7, r6, r1, r0)
            if (r12 == 0) goto L64
            boolean r0 = r8.contains(r10, r11)
            if (r0 == 0) goto L5b
            r9.LIZJ()
            r9.LJ()
            int r0 = r9.i
            if (r0 != r2) goto L93
            goto L20
        L5b:
            r9.LIZJ()
            r9.LJ()
            r9.e = r3
            goto L93
        L64:
            boolean r0 = r8.contains(r10, r11)
            if (r0 == 0) goto L71
            r9.LIZLLL()
            r9.e = r2
        L6f:
            r0 = 1
            goto L21
        L71:
            r9.LJ()
            android.view.View r0 = r9.d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = r0.getVisibility()
            r0 = 8
            if (r1 != r0) goto L89
            android.view.View r0 = r9.d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.setVisibility(r3)
        L89:
            boolean r0 = r9.e
            if (r0 == 0) goto L91
            r9.e = r3
            r0 = 3
            goto L21
        L91:
            r9.e = r3
        L93:
            r0 = -1
            goto L21
        L95:
            r9.LJFF()
            r5 = 2
            return r5
        L9a:
            r9.e = r3
            r9.f = r3
            r9.g = r3
            android.view.View r0 = r9.c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.setSelected(r3)
            r9.f = r3
            return r5
        Lab:
            boolean r0 = r9.f
            if (r0 != 0) goto Lb6
            r9.LJFF()
            r9.f = r2
            r5 = 1
            return r5
        Lb6:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C302990BnS.LIZ(int, int, boolean, boolean):int");
    }
}
