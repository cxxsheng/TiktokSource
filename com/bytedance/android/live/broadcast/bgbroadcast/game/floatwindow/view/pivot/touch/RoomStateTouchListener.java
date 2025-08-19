package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.touch;

import X.C1456350ntO;
import X.C1456390ntS;
import X.C1457080nuZ;
import X.C1458720nxD;
import X.C1458830nxO;
import X.C1458850nxQ;
import X.C1458880nxT;
import X.C1458890nxU;
import X.C1459060nxl;
import X.C1459070nxm;
import X.C1459100nxp;
import X.C1459120nxr;
import X.C1627510sLS;
import X.C183P;
import X.InterfaceC1616790s4A;
import Y.AConsumerS117S0100000_30;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewSize;
import com.bytedance.android.livesdk.notification.AudioLiveService;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class RoomStateTouchListener implements View.OnTouchListener {
    public final C1458850nxQ a;
    public final C1458890nxU b;
    public final C1458880nxT c;
    public float d;
    public float e;
    public float f;
    public float g;
    public boolean h;
    public boolean i;
    public long j;
    public boolean k;
    public final C1457080nuZ l;

    public final void LIZ() {
        int i = C1458830nxO.LIZ;
        C1458830nxO.LJIIL("Half handleClickTouchUp", this.b.a);
        if (Intrinsics.areEqual(this.a.LIZ(), C1456390ntS.LIZ) && !this.l.Zk1().getValue().booleanValue()) {
            C1456350ntO.LJIILLIIL(this.a.LIZ());
            this.a.LIZIZ(this, new C1459100nxp(this.b.d));
            Observable.timer(1L, TimeUnit.SECONDS).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(23), 48));
        }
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
                    float rawX = motionEvent.getRawX() - this.d;
                    float rawY = motionEvent.getRawY() - this.e;
                    float rawX2 = motionEvent.getRawX() - this.f;
                    float rawY2 = motionEvent.getRawY() - this.g;
                    if (Math.abs(rawX) <= 0.0f && Math.abs(rawY) <= 0.0f && !this.k) {
                        z = false;
                    } else {
                        z = true;
                    }
                    this.h = z;
                    float fAbs = Math.abs(rawX2);
                    int i2 = C1458830nxO.LJFF;
                    float f = i2;
                    if (fAbs > f || Math.abs(rawY2) > f) {
                        this.i = true;
                    }
                    String str = C1458830nxO.LJIILL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("HalfTouch,lastTouchDistanceX:");
                    sb.append(Math.abs(rawX2));
                    sb.append("lastTouchDistanceY:");
                    sb.append(Math.abs(rawY2));
                    sb.append(",isMovingLong:");
                    sb.append(this.i);
                    sb.append(",interval:");
                    sb.append(i2);
                    FloatWindowDebugLog.LIZIZ(str, StringBuilderCache.release(sb));
                    if (this.h) {
                        this.k = true;
                        C1458890nxU c1458890nxU = this.b;
                        C1458720nxD c1458720nxD = c1458890nxU.d;
                        if (c1458890nxU.a == ViewGravity.LEFT) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        C1458850nxQ c1458850nxQ = this.a;
                        c1458850nxQ.LIZIZ(this, new C1459120nxr(C1458830nxO.LIZ(c1458850nxQ.LIZ(), (int) (c1458720nxD.LIZ + (i * rawX)), (int) (c1458720nxD.LIZIZ + rawY), this.b, this.c)));
                    }
                    this.d = motionEvent.getRawX();
                    this.e = motionEvent.getRawY();
                    return true;
                }
            }
            this.k = false;
            String str2 = C1458830nxO.LJIILL;
            FloatWindowDebugLog.LIZIZ(str2, "HalfTouch,ACTION_UP");
            if (this.i && this.h) {
                FloatWindowDebugLog.LIZIZ(str2, "HalfTouch,isMovingLong && isMoving");
                C1458890nxU c1458890nxU2 = this.b;
                C1458720nxD c1458720nxD2 = c1458890nxU2.d;
                ViewSize viewSize = c1458890nxU2.e;
                float fLIZJ = c1458890nxU2.LIZJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Half handleMoveTouchUp x: ");
                sb2.append(c1458720nxD2.LIZ);
                sb2.append("，width:");
                sb2.append(fLIZJ);
                C1458830nxO.LJIIL(StringBuilderCache.release(sb2), this.b.a);
                float fLIZJ2 = this.c.LIZJ();
                float f2 = 3;
                if (c1458720nxD2.LIZ < C1458830nxO.LJIIJ(this.b.a) - (fLIZJ / f2)) {
                    C1456350ntO.LJIILLIIL(this.a.LIZ());
                    this.a.LIZIZ(this, new C1459060nxl(this.b.a, c1458720nxD2, viewSize));
                } else if (c1458720nxD2.LIZ > C1458830nxO.LJII(this.b.a) - ((2 * fLIZJ) / f2)) {
                    C1456350ntO.LJIILLIIL(this.a.LIZ());
                    this.a.LIZIZ(this, new C1459060nxl(this.b.a.against(), c1458720nxD2, viewSize));
                } else if (fLIZJ2 != 0.0f && c1458720nxD2.LIZ > C1458830nxO.LJ(this.b.a) - fLIZJ2) {
                    if (FloatWindowSetting.LJI()) {
                        C1456350ntO.LJIILLIIL(this.a.LIZ());
                        this.a.LIZIZ(this, new C1459060nxl(this.b.a, c1458720nxD2, viewSize));
                    } else {
                        this.a.LIZIZ(this, new C1459070nxm(c1458720nxD2, new C1458720nxD((int) (C1458830nxO.LJ(this.b.a) - fLIZJ2), c1458720nxD2.LIZIZ)));
                    }
                } else if (c1458720nxD2.LIZ > C1458830nxO.LJ(this.b.a) - fLIZJ) {
                    if (FloatWindowSetting.LJI()) {
                        C1456350ntO.LJIILLIIL(this.a.LIZ());
                        this.a.LIZIZ(this, new C1459060nxl(this.b.a, c1458720nxD2, viewSize));
                    } else {
                        this.a.LIZIZ(this, new C1459070nxm(c1458720nxD2, new C1458720nxD((int) (C1458830nxO.LJ(this.b.a) - fLIZJ), c1458720nxD2.LIZIZ)));
                    }
                } else if (c1458720nxD2.LIZ < C1458830nxO.LJIIIIZZ(this.b.a)) {
                    if (FloatWindowSetting.LJI()) {
                        C1456350ntO.LJIILLIIL(this.a.LIZ());
                        this.a.LIZIZ(this, new C1459060nxl(this.b.a, c1458720nxD2, viewSize));
                    } else {
                        this.a.LIZIZ(this, new C1459070nxm(c1458720nxD2, new C1458720nxD(C1458830nxO.LJIIIIZZ(this.b.a), c1458720nxD2.LIZIZ)));
                    }
                }
            } else if (System.currentTimeMillis() - this.j < 500) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("HalfTouch,handleClickTouchUp,isMovingLong:");
                sb3.append(this.i);
                FloatWindowDebugLog.LIZIZ(str2, StringBuilderCache.release(sb3));
                LIZ();
            }
            this.i = false;
            return true;
        }
        this.d = motionEvent.getRawX();
        this.e = motionEvent.getRawY();
        this.f = motionEvent.getRawX();
        this.g = motionEvent.getRawY();
        this.h = false;
        this.i = false;
        this.j = System.currentTimeMillis();
        FloatWindowDebugLog.LIZIZ(C1458830nxO.LJIILL, "HalfTouch,DOWN");
        return true;
    }

    public RoomStateTouchListener(C1458850nxQ stateMachine, C1458890nxU view, C1458880nxT messageView) {
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(messageView, "messageView");
        this.a = stateMachine;
        this.b = view;
        this.c = messageView;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C1457080nuZ.class);
        Intrinsics.checkNotNull(c1627510sLSLJFF, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.FloatWindowDataContext");
        C1457080nuZ c1457080nuZ = (C1457080nuZ) c1627510sLSLJFF;
        this.l = c1457080nuZ;
        Observable<T> observableObserveOn = ((InterfaceC1616790s4A) c1457080nuZ.v.LIZ(c1457080nuZ, C1457080nuZ.E[20])).onEvent().observeOn(AndroidSchedulers.mainThread());
        final ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(this, 82);
        AudioLiveService.l.add(observableObserveOn.filter(new Predicate(aLambdaS914S0100000_30) { // from class: X.0nxo
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS914S0100000_30, "function");
                this.a = aLambdaS914S0100000_30;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 83), 48)));
    }
}
