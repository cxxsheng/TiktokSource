package X;

import android.animation.ObjectAnimator;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.math.MathUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService;
import com.bytedance.minigame.merge.appbase.service.protocol.device.ResultCallback;
import com.minigame.merge.miniapp.component.nativeview.api.VideoModelWrap;
import com.minigame.merge.miniapp.util.VideoUtils;
import com.minigame.merge.miniapp.video.core.VideoGestureSupportViewGroup;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CAR, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CAR extends C1CAT implements C1CAX {
    public final Lazy A;
    public final BdpAppContext b;
    public final Integer[] c;
    public final Integer[] d;
    public Float e;
    public Float f;
    public Boolean g;
    public float h;
    public float i;
    public boolean j;
    public final float k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final C1CAV f4617m;
    public VideoModelWrap n;
    public C04E2 o;
    public TextView p;
    public final Lazy q;
    public final Lazy r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4618t;
    public int u;
    public boolean v;
    public int w;
    public int x;
    public Float y;
    public final Lazy z;

    @Override // X.C1CAT
    public final int LJ() {
        return 209;
    }

    public final ObjectAnimator LJIIL() {
        return (ObjectAnimator) this.r.getValue();
    }

    public final ObjectAnimator LJIILIIL() {
        return (ObjectAnimator) this.q.getValue();
    }

    public final void LJIILJJIL() {
        ViewGroup.LayoutParams layoutParams;
        int i;
        C04E2 c04e2 = this.o;
        if (c04e2 != null) {
            layoutParams = c04e2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            LIZIZ();
            if (this.s) {
                i = 68;
            } else {
                i = 20;
            }
            marginLayoutParams.topMargin = (int) C496360JRv.LIZIZ(i * 1.0f);
            C04E2 c04e22 = this.o;
            Intrinsics.checkNotNull(c04e22);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c04e22, layoutParams);
        }
    }

    @Override // X.C1CAX
    public final void onDoubleTap() {
        VideoModelWrap videoModelWrap = this.n;
        if (videoModelWrap != null && videoModelWrap.enablePlayGesture) {
            if (this.v) {
                C1CAS c1casLIZJ = LIZJ();
                if (c1casLIZJ != null) {
                    c1casLIZJ.execCommand(2008);
                    return;
                }
                return;
            }
            C1CAS c1casLIZJ2 = LIZJ();
            if (c1casLIZJ2 == null) {
                return;
            }
            c1casLIZJ2.execCommand(2007);
        }
    }

    public final void LJIILL() {
        if (this.n != null) {
            VideoGestureSupportViewGroup videoGestureSupportViewGroupLIZLLL = LIZLLL();
            VideoModelWrap videoModelWrap = this.n;
            Intrinsics.checkNotNull(videoModelWrap);
            videoGestureSupportViewGroupLIZLLL.setEnableHorizontalGesture(videoModelWrap.enableProgressGesture);
            VideoGestureSupportViewGroup videoGestureSupportViewGroupLIZLLL2 = LIZLLL();
            VideoModelWrap videoModelWrap2 = this.n;
            Intrinsics.checkNotNull(videoModelWrap2);
            videoGestureSupportViewGroupLIZLLL2.setEnableVerticalGesture(videoModelWrap2.isBrightnessAndVolumeGestureEnabled(this.s));
            VideoGestureSupportViewGroup videoGestureSupportViewGroupLIZLLL3 = LIZLLL();
            VideoModelWrap videoModelWrap3 = this.n;
            Intrinsics.checkNotNull(videoModelWrap3);
            videoGestureSupportViewGroupLIZLLL3.setEnableDoubleTapGesture(videoModelWrap3.enablePlayGesture);
            return;
        }
        LIZLLL().setEnableHorizontalGesture(false);
        LIZLLL().setEnableVerticalGesture(false);
        LIZLLL().setEnableDoubleTapGesture(false);
    }

    @Override // X.C1CAX
    public final void onActionDown() {
        Float fValueOf;
        this.f4618t = false;
        if (LIZLLL().getEnableVerticalGesture()) {
            this.e = ((DeviceService) this.l.getValue()).getScreenBrightness();
            DataFetchResult<Float> systemVolume = ((DeviceService) this.l.getValue()).getSystemVolume();
            if (systemVolume.isSuccess()) {
                fValueOf = systemVolume.getData();
            } else {
                fValueOf = Float.valueOf(0.0f);
            }
            this.f = fValueOf;
            this.h = -1.0f;
            this.i = -1.0f;
            this.g = null;
        }
        if (LIZLLL().getEnableHorizontalGesture()) {
            this.u = this.x;
            this.y = null;
        }
    }

    @Override // X.C1CAX
    public final void onActionUpOrCancel(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        Float f = this.y;
        if (f != null) {
            Intrinsics.checkNotNull(f);
            LJIIJJI(f.floatValue(), null, false);
            LJIILIIL().cancel();
            LJIIL().cancel();
            LJIIL().start();
        }
        C04E2 c04e2 = this.o;
        if (c04e2 != null) {
            c04e2.LIZ(false);
        }
        this.j = false;
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.1CAV] */
    public C1CAR(C484670Iso appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.b = appContext;
        this.c = new Integer[]{Integer.valueOf(R.drawable.__res_0x7f08487b), Integer.valueOf(R.drawable.__res_0x7f08487c), Integer.valueOf(R.drawable.__res_0x7f08487d)};
        this.d = new Integer[]{Integer.valueOf(R.drawable.__res_0x7f084883), Integer.valueOf(R.drawable.__res_0x7f084884), Integer.valueOf(R.drawable.__res_0x7f084885)};
        this.h = -1.0f;
        this.i = -1.0f;
        appContext.getClass();
        this.k = C496360JRv.LIZIZ(150.0f);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 142));
        this.f4617m = new ResultCallback() { // from class: X.1CAV
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.ResultCallback
            public final void onFailed(String extraMsg) {
                Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.ResultCallback
            public final void onSucceed() {
            }
        };
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 145));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 144));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 143));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 146));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b9  */
    @Override // X.C1CAT, X.C1CAW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(X.C1CAU r8) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CAR.LIZ(X.1CAU):boolean");
    }

    public final void LJIIIZ(float f, boolean z) {
        C04E2 c04e2 = this.o;
        Intrinsics.checkNotNull(c04e2);
        c04e2.setImageResource(Integer.valueOf(this.c[Math.min((int) (r2.length * f), r2.length - 1)].intValue()));
        C04E2 c04e22 = this.o;
        Intrinsics.checkNotNull(c04e22);
        c04e22.setProgress(f);
        if (!z) {
            ((DeviceService) this.l.getValue()).setScreenBrightness(f, this.f4617m);
        }
    }

    public final void LJIIJ(float f, boolean z) {
        Integer numValueOf;
        C04E2 c04e2 = this.o;
        Intrinsics.checkNotNull(c04e2);
        if (f == 0.0f) {
            numValueOf = Integer.valueOf(R.drawable.__res_0x7f084882);
        } else {
            numValueOf = Integer.valueOf(this.d[Math.min((int) (r2.length * f), r2.length - 1)].intValue());
        }
        c04e2.setImageResource(numValueOf);
        C04E2 c04e22 = this.o;
        Intrinsics.checkNotNull(c04e22);
        c04e22.setProgress(f);
        if (!z) {
            ((DeviceService) this.l.getValue()).setSystemVolume(f);
        }
    }

    public final void LJIIJJI(float f, Boolean bool, boolean z) {
        String str;
        Drawable drawable;
        int i = (int) (f * this.w);
        if (this.p != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.w > 3600000) {
                str = "%d:%02d:%02d";
            } else {
                str = "%02d:%02d";
            }
            spannableStringBuilder.append((CharSequence) VideoUtils.LIZ(i, str));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1), 0, spannableStringBuilder.length(), 18);
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append('/').append((CharSequence) VideoUtils.LIZ(this.w, str));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1291845633), length, spannableStringBuilder.length(), 18);
            TextView textView = this.p;
            Intrinsics.checkNotNull(textView);
            textView.setText(spannableStringBuilder);
            TextView textView2 = this.p;
            Intrinsics.checkNotNull(textView2);
            if (textView2.getAlpha() < 1.0f && !LJIILIIL().isRunning()) {
                ObjectAnimator objectAnimatorLJIILIIL = LJIILIIL();
                TextView textView3 = this.p;
                Intrinsics.checkNotNull(textView3);
                objectAnimatorLJIILIIL.setFloatValues(textView3.getAlpha(), 1.0f);
                LJIIL().cancel();
                LJIILIIL().cancel();
                LJIILIIL().start();
            }
            if (bool != null) {
                if (bool.booleanValue()) {
                    drawable = (Drawable) this.z.getValue();
                } else {
                    drawable = (Drawable) this.A.getValue();
                }
                TextView textView4 = this.p;
                Intrinsics.checkNotNull(textView4);
                if (!Intrinsics.areEqual(drawable, textView4.getCompoundDrawables()[0])) {
                    TextView textView5 = this.p;
                    Intrinsics.checkNotNull(textView5);
                    textView5.setCompoundDrawables(drawable, null, null, null);
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putInt("position", i);
        bundle.putString("seekFrom", "seekGesture");
        LIZJ().LIZIZ(new C1CBA(116, bundle));
        if (!z) {
            C1CAS c1casLIZJ = LIZJ();
            if (c1casLIZJ != null) {
                c1casLIZJ.execCommand(2007);
            }
            C1CAS c1casLIZJ2 = LIZJ();
            if (c1casLIZJ2 != null) {
                c1casLIZJ2.LIZ(new C1CAZ(2009, Integer.valueOf(i)));
            }
        }
    }

    @Override // X.C1CAX
    public final void onScroll(Integer num, MotionEvent motionEvent, MotionEvent motionEvent2) {
        VideoModelWrap videoModelWrap;
        VideoModelWrap videoModelWrap2;
        boolean z;
        if (num != null && motionEvent != null && motionEvent2 != null) {
            boolean z2 = false;
            if (num.intValue() == 2 && (videoModelWrap2 = this.n) != null && videoModelWrap2.isBrightnessAndVolumeGestureEnabled(this.s)) {
                int width = LIZLLL().getWidth();
                int height = LIZLLL().getHeight();
                if (width > 0 && height > 0) {
                    if (this.g == null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(LIZLLL(), new int[2]);
                        if (motionEvent.getRawX() - r3[0] <= width / 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.g = Boolean.valueOf(z);
                    }
                    float y = (motionEvent.getY() - motionEvent2.getY()) / this.k;
                    Boolean bool = this.g;
                    Intrinsics.checkNotNull(bool);
                    if (bool.booleanValue()) {
                        Float f = this.e;
                        Intrinsics.checkNotNull(f);
                        float fClamp = MathUtils.clamp(f.floatValue() + y, 0.0f, 1.0f);
                        if (Math.abs(fClamp - this.h) >= 0.02f) {
                            LJIIIZ(fClamp, false);
                            this.h = fClamp;
                            return;
                        } else {
                            LJIIIZ(fClamp, true);
                            return;
                        }
                    }
                    Float f2 = this.f;
                    Intrinsics.checkNotNull(f2);
                    float fClamp2 = MathUtils.clamp(f2.floatValue() + y, 0.0f, 1.0f);
                    if (Math.abs(fClamp2 - this.i) >= 0.02f) {
                        LJIIJ(fClamp2, false);
                        this.i = fClamp2;
                        return;
                    } else {
                        LJIIJ(fClamp2, true);
                        return;
                    }
                }
                return;
            }
            if (num.intValue() != 1 || (videoModelWrap = this.n) == null || !videoModelWrap.enableProgressGesture) {
                return;
            }
            if (!this.f4618t) {
                C04E2 c04e2 = this.o;
                if (c04e2 != null) {
                    c04e2.LIZ(true);
                }
                this.f4618t = true;
            }
            if (LIZLLL().getWidth() <= 0 || this.w <= 0) {
                return;
            }
            float x = (motionEvent2.getX() - motionEvent.getX()) / LIZLLL().getWidth();
            float f3 = this.w;
            float f4 = this.u;
            float f5 = (f4 * 1.0f) / f3;
            float fClamp3 = MathUtils.clamp((((x * f3) * 0.7f) + f4) / f3, 0.0f, 1.0f);
            if (!this.j) {
                LIZJ().execCommand(2010);
                this.j = true;
            }
            if (fClamp3 >= f5) {
                z2 = true;
            }
            LJIIJJI(fClamp3, Boolean.valueOf(z2), true);
            this.y = Float.valueOf(fClamp3);
        }
    }
}
