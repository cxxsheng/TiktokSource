package X;

import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.pk.utils.AutoMatchSource;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.scope.ScopeManager;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16x0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20982316x0 {
    public final InterfaceC20901816k1 LIZ;
    public int LIZLLL;
    public String LJ;
    public Disposable LJFF;
    public boolean LJI;
    public String LJII;
    public Disposable LJIIIZ;
    public Disposable LJIIJ;
    public int LJIIIIZZ = 1;
    public int LIZJ = 10000;
    public final List<InterfaceC20983216x9> LIZIZ = new ArrayList();

    public final InterfaceC20981816wv LIZJ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLZ();
        }
        return null;
    }

    public C20982316x0(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }

    public final void LIZLLL(ILinkerMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC20983216x9) it.next()).Y8(message);
        }
    }

    public final void LIZ(InterfaceC20983216x9 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        int size = ((ArrayList) this.LIZIZ).size();
        if (((ArrayList) this.LIZIZ).size() < size) {
            size = ((ArrayList) this.LIZIZ).size();
        }
        ((ArrayList) this.LIZIZ).add(size, listener);
    }

    public final void LIZIZ(AutoMatchSource source) {
        Observable observableLJJ;
        Observable observableLJJIJIL;
        Intrinsics.checkNotNullParameter(source, "source");
        if (C20954616sX.LIZ) {
            if (source != AutoMatchSource.ReceiveMultiInviteWhenMatching && this.LJI) {
                JSONObject jSONObject = new JSONObject();
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC210086172z.class);
                if (objLJFF != null) {
                    ((InterfaceC210086172z) objLJFF).sendEventToAllJsBridges("H5_stopAutoMatch", jSONObject);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.hybrid.api.ICommonHybridService");
            }
            return;
        }
        this.LJ = "";
        if (!this.LJI) {
            return;
        }
        boolean z = false;
        this.LJI = false;
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            disposable.dispose();
            this.LJFF = null;
        }
        Disposable disposable2 = this.LJIIJ;
        if (disposable2 != null) {
            disposable2.dispose();
            this.LJIIJ = null;
        }
        Disposable disposable3 = this.LJIIIZ;
        if (disposable3 != null) {
            disposable3.dispose();
            this.LJIIIZ = null;
        }
        String str = this.LJII;
        if (str == null || str.length() == 0) {
            z = true;
        }
        if (!z) {
            InterfaceC20981816wv interfaceC20981816wvLIZJ = LIZJ();
            if (interfaceC20981816wvLIZJ != null) {
                String str2 = this.LJII;
                Intrinsics.checkNotNull(str2);
                Observable observableLJJIJIL2 = interfaceC20981816wvLIZJ.LJJIJIL(12, str2);
                if (observableLJJIJIL2 != null) {
                    Scheduler schedulerIo = Schedulers.io();
                    Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                    Observable observableSubscribeOn = observableLJJIJIL2.subscribeOn(schedulerIo);
                    if (observableSubscribeOn != null) {
                        observableSubscribeOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(92), 364), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(95), 365));
                    }
                }
            }
        } else if (this.LJIIIIZZ >= 0) {
            InterfaceC20981816wv interfaceC20981816wvLIZJ2 = LIZJ();
            if (interfaceC20981816wvLIZJ2 != null && (observableLJJIJIL = interfaceC20981816wvLIZJ2.LJJIJIL(this.LJIIIIZZ, "")) != null) {
                Scheduler schedulerIo2 = Schedulers.io();
                Intrinsics.checkNotNullExpressionValue(schedulerIo2, "io()");
                Observable observableSubscribeOn2 = observableLJJIJIL.subscribeOn(schedulerIo2);
                if (observableSubscribeOn2 != null) {
                    observableSubscribeOn2.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(96), 366), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(91), 354));
                }
            }
        } else {
            InterfaceC20981816wv interfaceC20981816wvLIZJ3 = LIZJ();
            if (interfaceC20981816wvLIZJ3 != null && (observableLJJ = interfaceC20981816wvLIZJ3.LJJ()) != null) {
                Scheduler schedulerIo3 = Schedulers.io();
                Intrinsics.checkNotNullExpressionValue(schedulerIo3, "io()");
                Observable observableSubscribeOn3 = observableLJJ.subscribeOn(schedulerIo3);
                if (observableSubscribeOn3 != null) {
                    observableSubscribeOn3.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(93), 355), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(94), 363));
                }
            }
        }
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC20983216x9) it.next()).D8(source);
        }
    }

    public final void LJ(final long j, final boolean z, final boolean z2, final int i, final int i2, final String activityId, final String str, final Function1 function1) {
        int i3;
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        if (C20954616sX.LIZ) {
            long j2 = i;
            if (str == null) {
                str = "";
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("match_type", j2);
            jSONObject.put("game_id", str);
            jSONObject.put("sub_type", 0L);
            jSONObject.put("default_limit_time", 60);
            jSONObject.put("accelerate_limit_time", 15);
            jSONObject.put("invite_limit_time", 10);
            jSONObject.put("wait_time_level", 0);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC210086172z.class);
            if (objLJFF != null) {
                ((InterfaceC210086172z) objLJFF).sendEventToAllJsBridges("H5_startAutoMatch", jSONObject);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.hybrid.api.ICommonHybridService");
        }
        if (this.LJI) {
            return;
        }
        this.LJII = str;
        this.LJIIIIZZ = i;
        this.LIZLLL = 0;
        this.LJI = true;
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC20983216x9) it.next()).k7();
        }
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            disposable.dispose();
            this.LJFF = null;
        }
        Disposable disposable2 = this.LJIIIZ;
        if (disposable2 != null) {
            disposable2.dispose();
            this.LJIIIZ = null;
        }
        this.LIZJ = 10000;
        if (z) {
            C20982416x1 c20982416x1 = C20982416x1.LIZ;
            c20982416x1.getClass();
            this.LIZJ = ((Number) C20982416x1.LIZJ.getValue(c20982416x1, C20982416x1.LIZIZ[0])).intValue();
            i3 = 1;
        } else {
            i3 = 3;
        }
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
        Observable<Long> observableInterval = Observable.interval(0, i3 * 1000, TimeUnit.MILLISECONDS, schedulerComputation);
        Intrinsics.checkNotNullExpressionValue(observableInterval, "interval(startDelayMilli….MILLISECONDS, scheduler)");
        Observable<R> map = observableInterval.take(this.LIZJ + 1).map(new AFunctionS475S0100000_43((Object) new AObjectS332S0100000_43(this, 170), 65));
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        this.LJFF = map.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new Function1() { // from class: X.16wz
            public final /* synthetic */ String d = "";

            /* JADX WARN: Removed duplicated region for block: B:22:0x00ad  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invoke(java.lang.Object r31) {
                /*
                    r30 = this;
                    r1 = r30
                    r0 = r31
                    X.16x0 r4 = r1.a
                    long r12 = r3
                    boolean r10 = r5
                    java.lang.String r9 = r1.d
                    boolean r8 = r6
                    int r3 = r7
                    int r7 = r8
                    java.lang.String r6 = r9
                    java.lang.String r2 = r10
                    kotlin.jvm.functions.Function1 r5 = r11
                    java.lang.Long r0 = (java.lang.Long) r0
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    long r25 = r0.longValue()
                    int r0 = r4.LIZJ
                    long r0 = (long) r0
                    int r11 = (r25 > r0 ? 1 : (r25 == r0 ? 0 : -1))
                    if (r11 != 0) goto Lb1
                    r14 = 1
                L29:
                    long r28 = java.lang.System.currentTimeMillis()
                    if (r3 != 0) goto Laf
                    r15 = 1
                L30:
                    X.16wv r11 = r4.LIZJ()
                    if (r11 == 0) goto Lad
                    r16 = 0
                    int r1 = r4.LIZLLL
                    r20 = 0
                    java.lang.String r0 = r4.LJ
                    if (r2 != 0) goto L42
                    java.lang.String r2 = ""
                L42:
                    r21 = r7
                    r22 = r0
                    r23 = r6
                    r24 = r2
                    r18 = r9
                    r19 = r1
                    r17 = r10
                    io.reactivex.Observable r2 = r11.LJJIJIIJIL(r12, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
                    if (r2 == 0) goto Lad
                    io.reactivex.Scheduler r1 = io.reactivex.schedulers.Schedulers.io()
                    java.lang.String r0 = "io()"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    io.reactivex.Observable r2 = r2.subscribeOn(r1)
                    if (r2 == 0) goto Lad
                    io.reactivex.Scheduler r1 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
                    java.lang.String r0 = "mainThread()"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    io.reactivex.Observable r6 = r2.observeOn(r1)
                    if (r6 == 0) goto Lad
                    X.16wt r1 = new X.16wt
                    r11 = r5
                    r13 = r3
                    r19 = r14
                    r20 = r4
                    r21 = r5
                    r22 = r3
                    r23 = r10
                    r24 = r8
                    r27 = r9
                    r18 = r1
                    r18.<init>()
                    Y.AConsumerS130S0100000_43 r3 = new Y.AConsumerS130S0100000_43
                    r0 = 357(0x165, float:5.0E-43)
                    r3.<init>(r1, r0)
                    X.16wu r2 = new X.16wu
                    r12 = r4
                    r14 = r28
                    r16 = r10
                    r10 = r2
                    r10.<init>()
                    Y.AConsumerS130S0100000_43 r1 = new Y.AConsumerS130S0100000_43
                    r0 = 358(0x166, float:5.02E-43)
                    r1.<init>(r2, r0)
                    io.reactivex.disposables.Disposable r0 = r6.subscribe(r3, r1)
                La8:
                    r4.LJIIJ = r0
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                Lad:
                    r0 = 0
                    goto La8
                Laf:
                    r15 = r3
                    goto L30
                Lb1:
                    r14 = 0
                    goto L29
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20982216wz.invoke(java.lang.Object):java.lang.Object");
            }
        }, 356));
    }
}
