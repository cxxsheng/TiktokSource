package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import androidx.lifecycle.MediatorLiveData;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16kP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20904216kP {
    public final InterfaceC20901816k1 LIZ;
    public final CompositeDisposable LIZIZ = new CompositeDisposable();
    public final InterfaceC20941316qO LIZJ;
    public final InterfaceC20923716nY LIZLLL;
    public final ArrayList<IAnchorLinkUser> LJ;
    public final C20904316kQ LJFF;
    public final ArrayList<InterfaceC20899116ja> LJI;
    public final AObjectS180S0100000_43 LJII;
    public final AObjectS180S0100000_43 LJIIIIZZ;

    public final boolean LIZ() {
        C20902216k5 c20902216k5A2;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (c20902216k5A2 = interfaceC20901816k1.A2()) != null) {
            return c20902216k5A2.LJ();
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(java.util.List<? extends com.bytedance.android.livesdk.link.model.IAnchorLinkUser> r7) {
        /*
            r6 = this;
            r5 = 0
            if (r7 == 0) goto L3c
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto L3c
            java.util.Iterator r4 = r7.iterator()
        Ld:
            boolean r0 = r4.hasNext()
            r3 = 0
            if (r0 == 0) goto L3b
            java.lang.Object r2 = r4.next()
            r0 = r2
            com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo r0 = (com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L3d
            java.lang.String r1 = r0.getIdString()
        L25:
            X.16k1 r0 = r6.LIZ
            if (r0 == 0) goto L33
            X.16ge r0 = r0.LLLLZLL()
            if (r0 == 0) goto L33
            java.lang.String r3 = r0.LJ()
        L33:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r0 == 0) goto Ld
            if (r2 != 0) goto L3c
        L3b:
            r5 = 1
        L3c:
            return r5
        L3d:
            r1 = r3
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20904216kP.LIZIZ(java.util.List):boolean");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.16kQ] */
    public C20904216kP(InterfaceC20901816k1 interfaceC20901816k1) {
        InterfaceC20941316qO linkUserCenter;
        InterfaceC20862716di interfaceC20862716diLJJZZIII;
        InterfaceC20872216fF interfaceC20872216fFO0;
        this.LIZ = interfaceC20901816k1;
        C20991216yR c20991216yRLJLJLJ = null;
        if (interfaceC20901816k1 != null && (interfaceC20872216fFO0 = interfaceC20901816k1.O0()) != null) {
            linkUserCenter = interfaceC20872216fFO0.getLinkUserCenter();
        } else {
            linkUserCenter = null;
        }
        this.LIZJ = linkUserCenter;
        if (interfaceC20901816k1 != null && (interfaceC20862716diLJJZZIII = interfaceC20901816k1.LJJZZIII()) != null) {
            c20991216yRLJLJLJ = interfaceC20862716diLJJZZIII.LJLJLJ();
        }
        this.LIZLLL = c20991216yRLJLJLJ;
        this.LJ = new ArrayList<>();
        this.LJFF = new C20868316ec() { // from class: X.16kQ
            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LIZJ(int i, List<? extends IAnchorLinkUser> list) {
                int size;
                C20991416yT c20991416yTLJJIFFI;
                InterfaceC20923716nY interfaceC20923716nY;
                Intrinsics.checkNotNullParameter(list, "list");
                if (this.a.LIZ()) {
                    if (this.a.LIZIZ(list) && (interfaceC20923716nY = this.a.LIZLLL) != null && interfaceC20923716nY.isEngineOn()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("current not_online_but_rtc_on, try delay check ");
                        sb.append(C0AYM.LIZJ(list));
                        C20878916gK.LJIIIIZZ("ttlive_anchor_link_checker", StringBuilderCache.release(sb));
                        Scheduler schedulerComputation = Schedulers.computation();
                        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
                        Observable<Long> observableTimer = Observable.timer(10000, TimeUnit.MILLISECONDS, schedulerComputation);
                        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
                        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                        this.a.LIZIZ.add(observableTimer.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this.a, list, 63), 688)));
                    }
                    InterfaceC20923716nY interfaceC20923716nY2 = this.a.LIZLLL;
                    if (interfaceC20923716nY2 != null && (c20991416yTLJJIFFI = interfaceC20923716nY2.LJJIFFI()) != null) {
                        size = c20991416yTLJJIFFI.LIZ.size();
                    } else {
                        size = 0;
                    }
                    CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
                    if (copyOnWriteArrayList.size() != this.a.LJ.size() && size + 1 != copyOnWriteArrayList.size()) {
                        Scheduler schedulerComputation2 = Schedulers.computation();
                        Intrinsics.checkNotNullExpressionValue(schedulerComputation2, "computation()");
                        Observable<Long> observableTimer2 = Observable.timer(10000, TimeUnit.MILLISECONDS, schedulerComputation2);
                        Intrinsics.checkNotNullExpressionValue(observableTimer2, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
                        Scheduler schedulerMainThread2 = AndroidSchedulers.mainThread();
                        Intrinsics.checkNotNullExpressionValue(schedulerMainThread2, "mainThread()");
                        this.a.LIZIZ.add(observableTimer2.observeOn(schedulerMainThread2).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this.a, 368), 689)));
                    }
                    if (copyOnWriteArrayList.size() > 4) {
                        boolean z = C170G.LIZ;
                        float fFloatValue = ((Number) C671060QDt.LIZLLL.getValue(null, C671060QDt.LIZ[2])).floatValue();
                        if (fFloatValue > 0.0f) {
                            C21000816zz c21000816zz = C21000816zz.LIZ;
                            c21000816zz.getClass();
                            if (fFloatValue < ((Number) C21000816zz.LJIJJ.getValue(c21000816zz, C21000816zz.LIZIZ[18])).floatValue()) {
                                ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPerfManager().LJI("multi_linker");
                            }
                        }
                    }
                }
                C20904216kP c20904216kP = this.a;
                c20904216kP.LJ.clear();
                c20904216kP.LJ.addAll(list);
            }
        };
        this.LJI = new ArrayList<>();
        this.LJII = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 117);
        this.LJIIIIZZ = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 118);
    }
}
