package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS65S1100000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.livesdk.link.model.IMultiChannelData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20937016ph {
    public final InterfaceC20901816k1 LIZ;
    public final InterfaceC20923716nY LIZIZ;
    public final InterfaceC20941316qO LIZJ;
    public final int LIZLLL = ((Number) C0Q75.LIZIZ.getValue(null, C0Q75.LIZ[0])).intValue();
    public final CompositeDisposable LJ = new CompositeDisposable();
    public Disposable LJFF;
    public final MutableLiveData<IMultiChannelData> LJI;
    public final MutableLiveData LJII;
    public final C20937116pi LJIIIIZZ;

    public final void LIZIZ(String str) {
        if (this.LIZLLL == 0 || C21000816zz.LIZ.LJFF()) {
            return;
        }
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        long jIntValue = ((Number) C0Q75.LIZJ.getValue(null, C0Q75.LIZ[1])).intValue() * 1000;
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
        Observable<Long> observableTimer = Observable.timer(jIntValue, TimeUnit.MILLISECONDS, schedulerComputation);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        Disposable disposableSubscribe = observableTimer.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS65S1100000_43(this, str, 6), 466));
        DisposableKt.bind(disposableSubscribe, this.LJ);
        this.LJFF = disposableSubscribe;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.16pi, X.16yX] */
    public C20937016ph(InterfaceC20901816k1 interfaceC20901816k1, InterfaceC20923716nY interfaceC20923716nY, AnchorLinkUserCenterV2 anchorLinkUserCenterV2) {
        this.LIZ = interfaceC20901816k1;
        this.LIZIZ = interfaceC20923716nY;
        this.LIZJ = anchorLinkUserCenterV2;
        MutableLiveData<IMultiChannelData> mutableLiveData = new MutableLiveData<>();
        this.LJI = mutableLiveData;
        this.LJII = mutableLiveData;
        ?? r0 = new C20914716m6() { // from class: X.16pi
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0078  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x00d8  */
            /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.StringBuilder] */
            /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.List] */
            /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
            @Override // X.C20914716m6, X.InterfaceC20991816yX
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LLLZL(int r9, int r10, java.lang.String r11, java.lang.Object r12) {
                /*
                    r8 = this;
                    X.16ph r3 = r8.a
                    X.16nY r0 = r3.LIZIZ
                    r5 = 0
                    if (r0 == 0) goto L61
                    java.util.List r1 = r0.LJJ()
                    if (r1 == 0) goto L61
                    java.util.ArrayList r6 = new java.util.ArrayList
                    r0 = 10
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
                    r6.<init>(r0)
                    java.util.Iterator r7 = r1.iterator()
                L1c:
                    boolean r0 = r7.hasNext()
                    if (r0 == 0) goto L65
                    java.lang.Object r4 = r7.next()
                    X.16yq r4 = (X.C20993716yq) r4
                    java.lang.Object r1 = r4.LIZ
                    boolean r0 = r1 instanceof X.InterfaceC406280Fpf
                    if (r0 == 0) goto L41
                    boolean r0 = r1 instanceof X.C0PA4
                    if (r0 != 0) goto L33
                    r1 = r5
                L33:
                    X.0PA4 r1 = (X.C0PA4) r1
                L35:
                    if (r1 == 0) goto L3f
                    java.lang.String r0 = r1.getRoomId()
                L3b:
                    r6.add(r0)
                    goto L1c
                L3f:
                    r0 = r5
                    goto L3b
                L41:
                    java.lang.Class<X.16fB> r0 = X.InterfaceC20871816fB.class
                    X.0P7M r0 = X.C658270Pl8.LIZ(r0)
                    X.16fB r0 = (X.InterfaceC20871816fB) r0
                    X.0P6F r2 = r0.getFactory()
                    java.lang.Class<X.0PA4> r0 = X.C0PA4.class
                    kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                    java.lang.Object r0 = r4.LIZIZ
                    java.lang.Object r1 = r2.LJ(r1, r0)
                    boolean r0 = r1 instanceof X.C0PA4
                    if (r0 != 0) goto L5e
                    r1 = r5
                L5e:
                    X.0PA4 r1 = (X.C0PA4) r1
                    goto L35
                L61:
                    java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
                L65:
                    X.16qO r0 = r3.LIZJ
                    if (r0 == 0) goto Ld5
                    com.bytedance.android.livesdk.link.model.IAnchorLinkUser r7 = r0.getGuestInfo(r5, r11)
                    if (r7 == 0) goto Ld6
                    com.bytedance.android.live.base.model.user.IBaseUser r0 = r7.getUser()
                L73:
                    java.lang.String r4 = "ttlive_anchor_link_MultiChannelOpt"
                    r2 = 1
                    if (r0 == 0) goto Ld8
                    com.bytedance.android.live.base.model.user.IBaseUser r0 = r7.getUser()
                    if (r0 == 0) goto Ld3
                    long r0 = X.C0AYN.LIZ(r0)
                    java.lang.Long r0 = java.lang.Long.valueOf(r0)
                L86:
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    boolean r0 = r6.contains(r0)
                    if (r0 != 0) goto Ld0
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "remote "
                    r1.append(r0)
                    r1.append(r11)
                    java.lang.String r0 = " not forward, listUser="
                    r1.append(r0)
                    if (r7 == 0) goto Ld1
                    java.lang.String r0 = r7.toSimpleString()
                La7:
                    r1.append(r0)
                    java.lang.String r0 = " forwardList="
                    r1.append(r0)
                    r1.append(r6)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r0 = 4
                    X.C21223317um.LIZJ(r0, r4, r1, r5)
                    X.16zz r0 = X.C21000816zz.LIZ
                    boolean r0 = r0.LJFF()
                    if (r0 != 0) goto Ld0
                    int r1 = r3.LIZLLL
                    if (r1 == r2) goto Lc9
                    r0 = 3
                    if (r1 != r0) goto Ld0
                Lc9:
                    java.lang.String r1 = "firstFrameRender"
                    java.lang.String r0 = "remote_not_forward"
                    r3.LIZ(r2, r1, r0)
                Ld0:
                    return
                Ld1:
                    r0 = r5
                    goto La7
                Ld3:
                    r0 = r5
                    goto L86
                Ld5:
                    r7 = r5
                Ld6:
                    r0 = r5
                    goto L73
                Ld8:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "list user "
                    r1.append(r0)
                    r1.append(r11)
                    java.lang.String r0 = " not found"
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.C21223317um.LIZLLL(r4, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20937116pi.LLLZL(int, int, java.lang.String, java.lang.Object):void");
            }
        };
        this.LJIIIIZZ = r0;
        if (interfaceC20923716nY != 0) {
            interfaceC20923716nY.LLIZ(r0);
        }
    }

    public final void LIZ(int i, String str, String reason) {
        InterfaceC20920216mz interfaceC20920216mzLJZ;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.LIZLLL == 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchMultiChannelInfo ");
        sb.append(i);
        sb.append(" reqSrc=");
        sb.append(str);
        sb.append(" reason=");
        sb.append(reason);
        C21223317um.LIZJ(4, "ttlive_anchor_link_MultiChannelOpt", StringBuilderCache.release(sb), null);
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (interfaceC20920216mzLJZ = interfaceC20901816k1.LJZ()) != null) {
            interfaceC20920216mzLJZ.J01(i, false, str, reason, new AObjectS332S0100000_43(this, 233), new AObjectS134S0000000_43(114));
        }
    }
}
