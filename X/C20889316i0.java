package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IMultiAnchorExtra;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16i0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20889316i0 implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final String b;
    public final CompositeDisposable c;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.b;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.c.clear();
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        IMultiAnchorExtra iMultiAnchorExtra;
        Map<Long, String> roleLinkMicMap;
        String strLIZIZ;
        Pair pair;
        C20991416yT c20991416yTLJJIFFI;
        C20906116ki c20906116kiLJIILJJIL = C20900316jm.LJIILJJIL(this);
        if (c20906116kiLJIILJJIL != null && c20906116kiLJIILJJIL.LJ && c20906116kiLJIILJJIL.LIZJ != 6) {
            C1615610s2G c1615610s2G = C1615610s2G.LIZ;
            c1615610s2G.getClass();
            if (((Boolean) C1615610s2G.LIZLLL.getValue(c1615610s2G, C1615610s2G.LIZIZ[1])).booleanValue() && (iMultiAnchorExtra = c20906116kiLJIILJJIL.LJIILIIL.LJ) != null && (roleLinkMicMap = iMultiAnchorExtra.getRoleLinkMicMap()) != null && roleLinkMicMap.size() == 4) {
                InterfaceC20923716nY interfaceC20923716nYLJIIJ = C20900316jm.LJIIJ(this);
                if (interfaceC20923716nYLJIIJ != null && (c20991416yTLJJIFFI = interfaceC20923716nYLJIIJ.LJJIFFI()) != null && c20991416yTLJJIFFI.LIZ.size() >= 4) {
                    return;
                }
                IMultiAnchorExtra iMultiAnchorExtra2 = c20906116kiLJIILJJIL.LJIILIIL.LJ;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Map<Long, String> roleLinkMicMap2 = iMultiAnchorExtra2.getRoleLinkMicMap();
                if (roleLinkMicMap2 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    String str = roleLinkMicMap2.get(1L);
                    if (str != null) {
                        arrayList3.add(str);
                    }
                    String str2 = roleLinkMicMap2.get(Long.valueOf(2));
                    if (str2 != null) {
                        arrayList3.add(str2);
                    }
                    String str3 = roleLinkMicMap2.get(Long.valueOf(3));
                    if (str3 != null) {
                        arrayList4.add(str3);
                    }
                    String str4 = roleLinkMicMap2.get(Long.valueOf(4));
                    if (str4 != null) {
                        arrayList4.add(str4);
                    }
                    for (Map.Entry entry : MapsKt__MapsKt.toMap(roleLinkMicMap2).entrySet()) {
                        long jLongValue = ((Number) entry.getKey()).longValue();
                        Object value = entry.getValue();
                        int i = (int) jLongValue;
                        if (Intrinsics.areEqual(value, C20900316jm.LJJIJLIJ(this).LIZJ()) && (i == 3 || i == 4)) {
                            pair = TuplesKt.to(arrayList4, arrayList3);
                            break;
                        }
                    }
                    pair = TuplesKt.to(arrayList3, arrayList4);
                    arrayList.addAll((Collection) pair.getFirst());
                    arrayList2.addAll((Collection) pair.getSecond());
                }
                String strLIZ = C20523015Cf.LIZ(this);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadRandomTeamPKLayout leftLinkIds=");
                sb.append(arrayList);
                sb.append(", rightLinkIds=");
                sb.append(arrayList2);
                Object obj = null;
                C21223317um.LIZJ(4, strLIZ, StringBuilderCache.release(sb), null);
                if (arrayList.size() != 2 && arrayList2.size() != 2) {
                    return;
                }
                Pair[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to(this.a.Y5(), 0);
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (!Intrinsics.areEqual(next, this.a.Gc1())) {
                        obj = next;
                        break;
                    }
                }
                String str5 = (String) obj;
                if (str5 == null || (strLIZIZ = C20889616i3.LIZIZ(this, str5)) == null) {
                    strLIZIZ = "role_inviter_follower";
                }
                pairArr[1] = TuplesKt.to(strLIZIZ, 3);
                pairArr[2] = TuplesKt.to("role_invitee", 1);
                pairArr[3] = TuplesKt.to("role_invitee_follower", 2);
                this.a.Yx0().setValue(new C967820bBR(4, MapsKt__MapsKt.mapOf(pairArr)));
                Scheduler schedulerComputation = Schedulers.computation();
                Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
                Observable<Long> observableTimer = Observable.timer(10000, TimeUnit.MILLISECONDS, schedulerComputation);
                Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                DisposableKt.bind(observableTimer.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 272), 531)), this.c);
            }
        }
    }

    public C20889316i0(InterfaceC20900716jq context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = "MultiRandomPKComponent";
        this.c = new CompositeDisposable();
    }
}
