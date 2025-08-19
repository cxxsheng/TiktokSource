package X;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ad.splash.core.ui.parallax.BDASplashParallaxStrategy;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS981S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18bD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21356818bD implements InterfaceC21357418bJ, SensorEventListener {
    public final Context a;
    public final View b;
    public final C21356718bC c;
    public String d;
    public InterfaceC21363318cG e;
    public AnonymousClass0673 f;
    public BDASplashParallaxStrategy g;
    public int[] h;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int[] iArr;
        BDASplashParallaxStrategy bDASplashParallaxStrategy;
        if (sensorEvent != null && (iArr = this.h) != null && (bDASplashParallaxStrategy = this.g) != null) {
            bDASplashParallaxStrategy.LJI(sensorEvent, false, iArr);
        }
    }

    @Override // X.InterfaceC21357418bJ
    public void onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC21363318cG interfaceC21363318cG = this.e;
        if (interfaceC21363318cG != null) {
            interfaceC21363318cG.onTouchEvent(event);
        }
        AnonymousClass0673 anonymousClass0673 = this.f;
        if (anonymousClass0673 != null) {
            anonymousClass0673.onTouchEvent(event);
        }
    }

    public final void LIZ(final AbstractC21357618bL callBack, C18ZN styleConfig) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(styleConfig, "styleConfig");
        C21356718bC c21356718bC = this.c;
        C21356918bE c21356918bE = null;
        if (c21356718bC != null) {
            c21356918bE = c21356718bC.LJI;
        }
        this.d = styleConfig.LJI;
        if (c21356918bE != null && (numValueOf = Integer.valueOf(c21356918bE.LIZ)) != null) {
            if (numValueOf.intValue() == 1) {
                C21364118cO c21364118cO = c21356918bE.LIZIZ;
                if (c21364118cO != null) {
                    InterfaceC21363318cG interfaceC21363318cGLIZ = C21369618dH.LIZ(this.a, new C21369718dI(c21364118cO.LJ, c21364118cO.LJFF, c21364118cO.LIZIZ, c21364118cO.LIZJ, c21364118cO.LIZLLL, c21364118cO.LJI));
                    this.e = interfaceC21363318cGLIZ;
                    if (interfaceC21363318cGLIZ != null) {
                        interfaceC21363318cGLIZ.LIZIZ(AFLambdaS342S0000000_44.get$arr$(85));
                    }
                }
                InterfaceC21363318cG interfaceC21363318cG = this.e;
                if (interfaceC21363318cG != null) {
                    interfaceC21363318cG.LJ(callBack);
                    return;
                }
                return;
            }
            if (numValueOf != null) {
                if (numValueOf.intValue() == 2) {
                    this.f = new AnonymousClass0673(new ALambdaS981S0100000_44(callBack, 5));
                    return;
                }
                if (numValueOf.intValue() == 3) {
                    C21357018bF c21357018bF = c21356918bE.LIZJ;
                    if (c21357018bF == null) {
                        SplashAdLogger.aLogW$default(SplashAdLogger.DEFAULT, "CommonRenderGestureManager", "扭转手势配置为空", 0L, 4, null);
                        return;
                    }
                    this.h = new int[]{c21357018bF.LIZ, c21357018bF.LIZIZ, c21357018bF.LIZJ};
                    BDASplashParallaxStrategy bDASplashParallaxStrategy = new BDASplashParallaxStrategy(this.d);
                    bDASplashParallaxStrategy.LIZ(new C21349118Zy(0, 0.0f, 0.0f, c21357018bF.LIZLLL, 0, null), this.b, this);
                    bDASplashParallaxStrategy.LJIILIIL = new InterfaceC21349318a0() { // from class: X.18a4
                        @Override // X.InterfaceC21349318a0
                        public final void LIZ(float f, float f2) {
                        }

                        @Override // X.InterfaceC21349318a0
                        public final void LIZIZ() {
                            callBack.LJI();
                        }
                    };
                    this.g = bDASplashParallaxStrategy;
                    return;
                }
            }
        }
        SplashAdLogger.aLogW$default(SplashAdLogger.DEFAULT, "CommonRenderGestureManager", "通用链路手势type不支持", 0L, 4, null);
    }

    public C21356818bD(Context context, AbstractC21357618bL rootView, C21356718bC c21356718bC) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = context;
        this.b = rootView;
        this.c = c21356718bC;
        this.d = "";
    }
}
