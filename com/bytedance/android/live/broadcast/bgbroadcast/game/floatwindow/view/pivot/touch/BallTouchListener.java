package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.touch;

import X.C1456350ntO;
import X.C1457080nuZ;
import X.C1458720nxD;
import X.C1458830nxO;
import X.C1458850nxQ;
import X.C1458900nxV;
import X.C1459060nxl;
import X.C1459070nxm;
import X.C1459100nxp;
import X.C1459110nxq;
import X.C1459120nxr;
import X.C1627510sLS;
import X.C183P;
import X.InterfaceC1458670nx8;
import X.InterfaceC1616790s4A;
import Y.AConsumerS117S0100000_30;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewSize;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class BallTouchListener implements View.OnTouchListener {
    public final C1458850nxQ a;
    public final C1458900nxV b;
    public float c;
    public float d;
    public float e;
    public float f;
    public boolean g;
    public boolean h;
    public long i;

    public static void LIZIZ() {
        if (FloatWindowSetting.LJII() == 2) {
            PluginProperty<Map<String, Boolean>> pluginProperty = LivePluginProperties.LIVE_GAME_GUIDE_MESSAGE_HISTORY;
            if (pluginProperty.LIZ().get("FULL") == null || Intrinsics.areEqual(pluginProperty.LIZ().get("FULL"), Boolean.FALSE)) {
                Observable.timer(1L, TimeUnit.SECONDS).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(22), 47));
            }
        }
    }

    public final void LIZ() {
        C1458720nxD c1458720nxD = this.b.d;
        int i = C1458830nxO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Ball handleClickTouchUp x:");
        sb.append(c1458720nxD.LIZ);
        sb.append(" y:");
        sb.append(c1458720nxD.LIZIZ);
        C1458830nxO.LJIIL(StringBuilderCache.release(sb), this.b.a);
        if (c1458720nxD.LIZ < C1458830nxO.LJIIIIZZ(this.b.a)) {
            C1456350ntO.LJIILLIIL(this.a.LIZ());
            this.a.LIZIZ(this, new C1459100nxp(new C1458720nxD(C1458830nxO.LJIIIIZZ(this.b.a), c1458720nxD.LIZIZ)));
            LIZIZ();
        } else {
            C1456350ntO.LJIILLIIL(this.a.LIZ());
            this.a.LIZIZ(this, new C1459100nxp(new C1458720nxD(C1458830nxO.LJIIIIZZ(this.b.a), c1458720nxD.LIZIZ)));
            LIZIZ();
        }
    }

    public BallTouchListener(C1458850nxQ stateMachine, C1458900nxV view) {
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = stateMachine;
        this.b = view;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C1457080nuZ.class);
        Intrinsics.checkNotNull(c1627510sLSLJFF, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.FloatWindowDataContext");
        C1457080nuZ c1457080nuZ = (C1457080nuZ) c1627510sLSLJFF;
        Observable<T> observableObserveOn = ((InterfaceC1616790s4A) c1457080nuZ.v.LIZ(c1457080nuZ, C1457080nuZ.E[20])).onEvent().observeOn(AndroidSchedulers.mainThread());
        final ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(this, 80);
        compositeDisposable.add(observableObserveOn.filter(new Predicate(aLambdaS914S0100000_30) { // from class: X.0nxn
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS914S0100000_30, "function");
                this.a = aLambdaS914S0100000_30;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 81), 47)));
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        int i;
        if (view == null || motionEvent == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return true;
                    }
                } else {
                    float rawX = motionEvent.getRawX() - this.c;
                    float rawY = motionEvent.getRawY() - this.d;
                    float rawX2 = motionEvent.getRawX() - this.e;
                    float rawY2 = motionEvent.getRawY() - this.f;
                    if (Math.abs(rawX) <= 0.0f && Math.abs(rawY) <= 0.0f) {
                        z = false;
                    } else {
                        z = true;
                    }
                    this.g = z;
                    float fAbs = Math.abs(rawX2);
                    int i2 = C1458830nxO.LJFF;
                    float f = i2;
                    if (fAbs > f || Math.abs(rawY2) > f) {
                        this.h = true;
                    }
                    String str = C1458830nxO.LJIILL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("BallTouch,lastTouchDistanceX:");
                    sb.append(Math.abs(rawX2));
                    sb.append("lastTouchDistanceY:");
                    sb.append(Math.abs(rawY2));
                    sb.append(",isMovingLong:");
                    sb.append(this.h);
                    sb.append(",interval:");
                    sb.append(i2);
                    FloatWindowDebugLog.LIZIZ(str, StringBuilderCache.release(sb));
                    if (this.g) {
                        C1458900nxV c1458900nxV = this.b;
                        C1458720nxD c1458720nxD = c1458900nxV.d;
                        if (c1458900nxV.a == ViewGravity.LEFT) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        int i3 = (int) (c1458720nxD.LIZ + (i * rawX));
                        int i4 = (int) (c1458720nxD.LIZIZ + rawY);
                        C1458850nxQ c1458850nxQ = this.a;
                        c1458850nxQ.LIZIZ(this, new C1459120nxr(C1458830nxO.LIZ(c1458850nxQ.LIZ(), i3, i4, new InterfaceC1458670nx8[0])));
                    }
                    this.c = motionEvent.getRawX();
                    this.d = motionEvent.getRawY();
                    return true;
                }
            }
            String str2 = C1458830nxO.LJIILL;
            FloatWindowDebugLog.LIZIZ(str2, "BallTouch,ACTION_UP");
            if (this.h && this.g) {
                FloatWindowDebugLog.LIZIZ(str2, "BallTouch,isMovingLong && isMoving");
                C1458900nxV c1458900nxV2 = this.b;
                C1458720nxD c1458720nxD2 = c1458900nxV2.d;
                ViewSize viewSize = c1458900nxV2.e;
                C1458830nxO.LJIIL("Ball handleMoveTouchUp", c1458900nxV2.a);
                if (c1458720nxD2.LIZ < C1458830nxO.LJIIIIZZ(this.b.a)) {
                    if (FloatWindowSetting.LJI()) {
                        this.a.LIZIZ(this, new C1459060nxl(this.b.a, c1458720nxD2, viewSize));
                    } else {
                        this.a.LIZIZ(this, new C1459070nxm(new C1458720nxD(c1458720nxD2.LIZ, c1458720nxD2.LIZIZ), new C1458720nxD(C1458830nxO.LJIIJJI(this.b.a), c1458720nxD2.LIZIZ)));
                    }
                } else if (c1458720nxD2.LIZ > C1458830nxO.LJ(this.b.a) - viewSize.LIZIZ()) {
                    this.a.LIZIZ(this, new C1459060nxl(this.b.a.against(), c1458720nxD2, viewSize));
                } else {
                    C1456350ntO.LJIILLIIL(this.a.LIZ());
                    this.a.LIZIZ(this, new C1459110nxq(c1458720nxD2));
                }
            } else if (System.currentTimeMillis() - this.i < 500) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("BallTouch,handleClickTouchUp,isMovingLong:");
                sb2.append(this.h);
                FloatWindowDebugLog.LIZIZ(str2, StringBuilderCache.release(sb2));
                LIZ();
            }
            this.h = false;
            return true;
        }
        this.c = motionEvent.getRawX();
        this.d = motionEvent.getRawY();
        this.e = motionEvent.getRawX();
        this.f = motionEvent.getRawY();
        this.g = false;
        this.i = System.currentTimeMillis();
        this.h = false;
        FloatWindowDebugLog.LIZIZ(C1458830nxO.LJIILL, "BallTouch,DOWN");
        return true;
    }
}
