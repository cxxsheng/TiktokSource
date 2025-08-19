package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IGg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384591IGg extends C2384611IGi {
    public final Paint C2;
    public Function0<Unit> C3;
    public final Paint G2;
    public Function0<Unit> G3;
    public final Paint H2;
    public Function0<Unit> H3;
    public final Paint P2;
    public boolean P3;
    public boolean T2;
    public boolean V2;
    public final boolean V3;
    public final Lazy b4;
    public Function1<? super Float, Unit> o3;
    public boolean u2;
    public long v2;
    public boolean x2;
    public final RunnableC2384581IGf y2;

    public final boolean getDisablePhotoActionCancel() {
        return this.P3;
    }

    public final Function0<Unit> getOnIdleListener() {
        return this.G3;
    }

    public final Function1<Float, Unit> getOnRadiusChangeListener() {
        return this.o3;
    }

    public final Function0<Unit> getOnRecordingListener() {
        return this.C3;
    }

    public final Function0<Unit> getOnStartIdleListener() {
        return this.H3;
    }

    public final boolean getShowQuickShootIconInCombineMode() {
        return this.T2;
    }

    private final int getCachedCenterMaxRadius() {
        return ((Number) this.b4.getValue()).intValue();
    }

    @Override // X.ViewOnTouchListenerC2384601IGh
    public final boolean LJIIZILJ() {
        int i = this.g;
        if ((i == 3 || i == 1) && this.T2) {
            return true;
        }
        return false;
    }

    @Override // X.ViewOnTouchListenerC2384601IGh
    public final void LJIJJ() {
        FrameLayout frameLayout;
        if (LJJII() && (frameLayout = this.N) != null) {
            frameLayout.setBackgroundColor(0);
        }
    }

    @Override // X.ViewOnTouchListenerC2384601IGh
    public final void LJIJJLI() {
        ImageView imageView = this.M;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public final boolean LJJII() {
        int i = this.g;
        if (i != 1000 && i != 1001) {
            return false;
        }
        return true;
    }

    @Override // X.ViewOnTouchListenerC2384601IGh
    public final void LJIILL() {
        if (!LJJII() && !LJIIZILJ()) {
            super.LJIILL();
            return;
        }
        ImageView imageView = this.M;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(8);
    }

    @Override // X.ViewOnTouchListenerC2384601IGh
    public final void LJJI() {
        if (!this.a) {
            return;
        }
        if (!LJJII() && !LJIIZILJ()) {
            super.LJJI();
            return;
        }
        ImageView imageView = this.M;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    @Override // X.ViewOnTouchListenerC2384601IGh
    public final void LJJ() {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        super.LJJ();
        if (this.f5030O) {
            Paint paint = this.C2;
            if (paint != null) {
                paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061692));
            }
            Paint paint2 = this.H2;
            if (paint2 != null) {
                if (this.V2) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061692);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601c5);
                }
                paint2.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                return;
            }
            return;
        }
        Paint paint3 = this.C2;
        if (paint3 != null) {
            paint3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06103a));
        }
        Paint paint4 = this.H2;
        if (paint4 == null) {
            return;
        }
        if (this.V2) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06103a);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601c5);
        }
        paint4.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
    }

    public final void LJJIII() {
        this.G = this.H;
        int i = this.g;
        this.g = 1000;
        this.H = false;
        this.f5029J = true;
        if (!this.A) {
            ViewOnTouchListenerC2384601IGh.LIZ(this, this.V1);
            this.A = !this.A;
            invalidate();
        } else if (1000 != i) {
            LJIJJLI();
            LJJI();
            LJIJJ();
            invalidate();
        }
        this.u2 = false;
        int i2 = this.g;
        if (i2 == 1000) {
            this.v2 = 150L;
        } else if (i2 == 1001) {
            this.v2 = 0L;
        }
        this.B = false;
        if (LJJII()) {
            LJJ();
            LJIIIIZZ(7);
            invalidate();
        }
        if (!LJJII() && !LJIIZILJ()) {
            LJIILL();
        } else {
            LJJI();
        }
    }

    public void setCombineBorderBreath(boolean z) {
        this.p2 = z;
    }

    public final void setDisablePhotoActionCancel(boolean z) {
        this.P3 = z;
    }

    public final void setOnIdleListener(Function0<Unit> function0) {
        this.G3 = function0;
    }

    public final void setOnRadiusChangeListener(Function1<? super Float, Unit> function1) {
        this.o3 = function1;
    }

    public final void setOnRecordingListener(Function0<Unit> function0) {
        this.C3 = function0;
    }

    public final void setOnStartIdleListener(Function0<Unit> function0) {
        this.H3 = function0;
    }

    @Override // X.ViewOnTouchListenerC2384601IGh
    public void setQuickRecordIconRes(int i) {
        LJJI();
    }

    public final void setShowQuickShootIconInCombineMode(boolean z) {
        this.T2 = z;
    }

    @Override // X.ViewOnTouchListenerC2384601IGh
    public final void LJIIJJI(Canvas canvas) {
        if (!this.a && this.H) {
            Paint paint = this.j;
            if (paint != null) {
                paint.setStyle(Paint.Style.STROKE);
                return;
            }
            return;
        }
        this.B = true;
        LJIIL(0, canvas);
    }

    @Override // X.ViewOnTouchListenerC2384601IGh, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.P || this.V3) {
            this.p = getCachedCenterMaxRadius();
        } else {
            float f = this.S;
            this.r = (int) f;
            this.q = (int) f;
            this.p = (int) this.R;
        }
        if (!LJJII()) {
            super.dispatchDraw(canvas);
            return;
        }
        int i = this.f;
        if (i == 6 || i == 7 || i == 25 || i == 8) {
            LJIIIIZZ(1);
        }
        LJIILIIL(canvas);
        int i2 = this.f;
        if (i2 == 2) {
            if (!this.T) {
                this.T1.LIZIZ();
                this.T = true;
                return;
            }
            return;
        }
        if (i2 != 1) {
            return;
        }
        this.T = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2384591IGg(Context context) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.y2 = new RunnableC2384581IGf(this);
        Paint paint = new Paint();
        this.C2 = paint;
        Paint paint2 = new Paint();
        this.G2 = paint2;
        Paint paint3 = new Paint();
        this.H2 = paint3;
        Paint paint4 = new Paint();
        this.P2 = paint4;
        this.V2 = true;
        this.V3 = true;
        paint.setStyle(Paint.Style.FILL);
        if (this.f5030O) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061692);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06103a);
        }
        paint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        paint.setAntiAlias(true);
        paint4.setStyle(Paint.Style.FILL);
        paint4.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
        paint4.setAntiAlias(true);
        paint3.setStyle(Paint.Style.FILL);
        if (this.f5030O) {
            if (this.V2) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061692);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601c5);
            }
            paint3.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23);
        } else {
            if (this.V2) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06103a);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601c5);
            }
            paint3.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
        }
        paint3.setAntiAlias(true);
        paint2.setAntiAlias(true);
        this.b4 = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(context, 1107));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0117  */
    @Override // X.C2384611IGi, X.ViewOnTouchListenerC2384601IGh, X.C1658406Up, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 836
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2384591IGg.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // X.ViewOnTouchListenerC2384601IGh
    public final int LJ(int i, long j) {
        float f;
        float f2;
        float f3;
        float fUptimeMillis = (SystemClock.uptimeMillis() - j) / 300.0f;
        if (this.u2) {
            return (int) (this.r * 0.8f);
        }
        int i2 = this.f;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        switch (i2) {
                            case 9:
                            case 10:
                            case 11:
                                break;
                            case 12:
                                break;
                            default:
                                return 0;
                        }
                    }
                    int i3 = this.r;
                    f2 = i3 * 0.1f;
                    f3 = i3 * 0.7f * fUptimeMillis;
                }
                f = this.r * 0.1f;
            } else {
                int i4 = this.r;
                f2 = i4 * 0.1f;
                f3 = i4 * 0.7f * (1 - (fUptimeMillis * 1.0f));
            }
            return (int) (f2 + f3);
        }
        f = this.r * 0.8f;
        return (int) f;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:98:0x01af. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:186:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010c A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x016f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a1  */
    @Override // X.ViewOnTouchListenerC2384601IGh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(int r18, android.graphics.Canvas r19) {
        /*
            Method dump skipped, instructions count: 864
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2384591IGg.LJIIL(int, android.graphics.Canvas):void");
    }
}
