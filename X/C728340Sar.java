package X;

import android.content.Context;
import android.graphics.Rect;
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
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728340Sar extends FrameLayout implements InterfaceC728360Sat {
    public static final /* synthetic */ int q = 0;
    public final ImageView a;
    public final TextView b;
    public final View c;
    public final View d;
    public boolean e;
    public boolean f;
    public boolean g;
    public InterfaceC733950Sju h;
    public Function0<? extends InterfaceC733950Sju> i;
    public Function0<? extends InterfaceC733950Sju> j;
    public InterfaceC728350Sas k;
    public final List<Function2<Integer, Integer, Boolean>> l;

    /* renamed from: m, reason: collision with root package name */
    public final Vibrator f2210m;
    public int n;
    public Function0<Boolean> o;
    public int p;

    @Override // X.InterfaceC734820SlJ
    public final void LJIIIIZZ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIIZILJ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC728360Sat
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC734820SlJ
    public void setCoordinateTransformer(C734710Sl8 c734710Sl8) {
    }

    public final Rect getViewScreenRect() {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        return new Rect(i, i2, getWidth() + i, getHeight() + i2);
    }

    public final void LIZ() {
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
        textView.setText(getContext().getString(R.string.__res_0x7f112689));
    }

    @Override // X.InterfaceC728360Sat
    public void setContainerOffsetX(int i) {
        this.p = i;
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJI(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIIIZ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIILJJIL(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final boolean LJIIJJI(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.LJJLI() != 29 && !item.a.LJJIJLIJ) {
            return false;
        }
        return true;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.st.ui.new61", "com_ss_android_ugc_tools_sticker_ui_NewDeleteInterceptorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C728340Sar(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        this.l = arrayList;
        this.n = 3;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0fcc, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0yp_res_0x7f0aaf5c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fvl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.s32);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.byu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        addView(viewInflate);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setSelected(false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
        Object systemService = context.getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        this.f2210m = (Vibrator) systemService;
        arrayList.add(new ALambdaS954S0100000_17(this, 181));
    }

    public final void LJIIJ(BaseSticker baseSticker) {
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        InterfaceC733950Sju interfaceC733950SjuInvoke2;
        float alpha = baseSticker.LJJJJJL().getAlpha();
        int i = this.n;
        if (i == 1) {
            if (!this.f) {
                try {
                    this.f2210m.vibrate(20L);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.t.st.ui.new61", "vib1", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                this.f = true;
                baseSticker.LLF(0.3137255f);
                InterfaceC728350Sas interfaceC728350Sas = this.k;
                if (interfaceC728350Sas != null) {
                    interfaceC728350Sas.LIZJ(baseSticker);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            this.e = false;
            this.g = false;
            this.f = false;
            Function0<? extends InterfaceC733950Sju> function0 = this.j;
            if (function0 != null && (interfaceC733950SjuInvoke2 = function0.invoke()) != null) {
                interfaceC733950SjuInvoke2.LJJIL(baseSticker, 1);
            }
            Function0<? extends InterfaceC733950Sju> function02 = this.i;
            if ((function02 != null && (interfaceC733950SjuInvoke = function02.invoke()) != null) || (interfaceC733950SjuInvoke = this.h) != null) {
                interfaceC733950SjuInvoke.LJJIL(baseSticker, 1);
            }
            InterfaceC728350Sas interfaceC728350Sas2 = this.k;
            if (interfaceC728350Sas2 != null) {
                interfaceC728350Sas2.LIZ(baseSticker);
                return;
            }
            return;
        }
        if (i == 3) {
            try {
                this.f2210m.vibrate(20L);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.t.st.ui.new61", "vib1", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
            baseSticker.LLF(1.0f);
            InterfaceC728350Sas interfaceC728350Sas3 = this.k;
            if (interfaceC728350Sas3 == null) {
                return;
            }
            interfaceC728350Sas3.LIZIZ(baseSticker);
            return;
        }
        if (alpha == 1.0f) {
            return;
        }
        baseSticker.LLF(1.0f);
        this.f = false;
    }

    public final boolean LIZIZ(int i, int i2) {
        Iterator<Function2<Integer, Integer, Boolean>> it = this.l.iterator();
        while (it.hasNext()) {
            if (it.next().invoke(Integer.valueOf(i), Integer.valueOf(i2)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC734820SlJ
    public final boolean LJIIL(BaseSticker item, float f, float f2) {
        Intrinsics.checkNotNullParameter(item, "item");
        return false;
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJFF(BaseSticker item, float f, float f2) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.f14094m && !item.h) {
            this.n = LJII((int) f, (int) f2, true);
            LJIIJ(item);
        }
    }

    public final int LJII(int i, int i2, boolean z) {
        if (z) {
            if (LIZIZ(i, i2)) {
                if (this.d.getVisibility() == 0) {
                    this.d.setVisibility(8);
                }
                LIZ();
                if (this.n == 1) {
                    return 2;
                }
                return -1;
            }
            if (this.d.getVisibility() == 0) {
                this.d.setVisibility(8);
            }
            LIZ();
            this.e = false;
            return -1;
        }
        if (LIZIZ(i, i2)) {
            if (!this.g) {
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
                textView.setText(getContext().getString(R.string.__res_0x7f1175c0));
            }
            this.e = true;
            return 1;
        }
        LIZ();
        if (this.d.getVisibility() == 8) {
            this.d.setVisibility(0);
        }
        if (this.e) {
            this.e = false;
            return 3;
        }
        this.e = false;
        return -1;
    }

    @Override // X.InterfaceC734820SlJ
    public final boolean LIZJ(BaseSticker item, float f, float f2, float f3, float f4) {
        Function0<Boolean> function0;
        Intrinsics.checkNotNullParameter(item, "item");
        if (!item.f14094m || (function0 = this.o) == null || !function0.invoke().booleanValue()) {
            return false;
        }
        if (f == 0.0f && f2 == 0.0f) {
            return false;
        }
        this.n = LJII((int) f3, (int) f4, false);
        LJIIJ(item);
        return false;
    }

    @Override // X.InterfaceC734820SlJ
    public final C734800SlH LJIJ(BaseSticker item, int i, float f, float f2, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter(item, "item");
        C734830SlK.LIZ(this, item, i, f, f2, f3, f4);
        return null;
    }

    @Override // X.InterfaceC734820SlJ
    public final C734800SlH LIZLLL(BaseSticker item, int i, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        Intrinsics.checkNotNullParameter(item, "item");
        C734830SlK.LIZIZ(this, item, f, f2, f3, f4, f5, f6);
        return null;
    }
}
