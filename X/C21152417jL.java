package X;

import android.content.Context;
import com.bytedance.android.live.recharge.model.diamond.IDiamondExtra;
import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.IPrePayCashierInfo;
import com.bytedance.revenue.platform.api.core.MapKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17jL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21152417jL implements InterfaceC21157517kA {
    public final C21155217jn LIZ;
    public final InterfaceC21153417jV LIZIZ;
    public final C21143417ht LIZJ;
    public final Context LIZLLL;
    public final CompositeDisposable LJ;
    public final C21158117kG LJFF;
    public final C21158117kG LJI;
    public long LJII;
    public final C21158117kG LJIIIIZZ;
    public final C21158717kM LJIIIZ;
    public final PublishSubject<Unit> LJIIJ;
    public String LJIIJJI;

    @Override // X.InterfaceC21157517kA
    public final void LJII() {
        this.LJIIJJI = null;
    }

    @Override // X.InterfaceC21157517kA
    public final C21155217jn LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC21157517kA
    public final PublishSubject<Unit> LIZIZ() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC21157517kA
    public final String LIZJ() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC21157517kA
    public final C21158717kM LIZLLL() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC21157517kA
    public final C21158117kG LJ() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC21157517kA
    public final InterfaceC21159217kR<Order> LJFF() {
        return this.LJI;
    }

    @Override // X.InterfaceC21157517kA
    public final InterfaceC21157917kE LJI() {
        return this.LJFF;
    }

    @Override // X.InterfaceC21157517kA
    public final Context LLLLIIL() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC21157517kA
    public final CompositeDisposable Tg() {
        return this.LJ;
    }

    @Override // X.InterfaceC21157517kA
    public final C21143417ht getSession() {
        return this.LIZJ;
    }

    public C21152417jL(C21155217jn entranceParams, InterfaceC21153417jV rechargeCommonParams, C21143417ht session, Context androidContext) {
        Object obj;
        Object objLIZIZ;
        String str;
        Object next;
        Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
        Intrinsics.checkNotNullParameter(rechargeCommonParams, "rechargeCommonParams");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(androidContext, "androidContext");
        this.LIZ = entranceParams;
        this.LIZIZ = rechargeCommonParams;
        this.LIZJ = session;
        this.LIZLLL = androidContext;
        this.LJ = new CompositeDisposable();
        C21145017i9 cachedDealSet = C21160317kc.LIZJ(C21163017l3.LIZIZ()).LJJJJL();
        if (C21145217iB.LIZ.getEnableCache() && C21144917i8.LIZ(cachedDealSet) && entranceParams.LJIILJJIL.length() == 0) {
            Intrinsics.checkNotNullParameter(cachedDealSet, "cachedDealSet");
            InterfaceC21156717k2 interfaceC21156717k2LIZ = cachedDealSet.LIZIZ;
            long j = entranceParams.LIZLLL * 10;
            if (j > 0) {
                if (!((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).isPersonalRecommendOn()) {
                    str = "推荐";
                } else {
                    str = "";
                }
                long j2 = 100;
                if (j > 100) {
                    if (101 <= j && j < 601) {
                        j2 = 600;
                    } else {
                        long j3 = 100;
                        j2 = (((j - 1) / j3) + 1) * j3;
                    }
                }
                int i = (int) j2;
                C21156817k3 c21156817k3 = new C21156817k3(666666L, i, i / 10, 0, str, "", true, i, i, "");
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) interfaceC21156717k2LIZ.LIZJ());
                Iterator it = mutableList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C21156817k3) next).LIZJ == c21156817k3.LIZJ) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C21156817k3 c21156817k32 = (C21156817k3) next;
                c21156817k32 = c21156817k32 == null ? (C21156817k3) CollectionsKt___CollectionsKt.first(mutableList) : c21156817k32;
                mutableList.remove(c21156817k32);
                mutableList.add(0, c21156817k3);
                long j4 = c21156817k3.LIZIZ;
                Map<Long, IPanelExtraInfo> panelExtraInfo = interfaceC21156717k2LIZ.getPanelExtraInfo();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<Long, IPanelExtraInfo> entry : panelExtraInfo.entrySet()) {
                    if (entry.getKey().longValue() != c21156817k32.LIZJ) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Map<Long, IDiamondExtra> mapLJFF = interfaceC21156717k2LIZ.LJFF();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<Long, IDiamondExtra> entry2 : mapLJFF.entrySet()) {
                    if (entry2.getKey().longValue() != c21156817k32.LIZJ) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                interfaceC21156717k2LIZ = C21156517k0.LIZ(interfaceC21156717k2LIZ, mutableList, Long.valueOf(j4), Long.valueOf(j4), linkedHashMap2, linkedHashMap, 4);
            }
            IPrePayCashierInfo iPrePayCashierInfoLJII = interfaceC21156717k2LIZ.LJII();
            if (iPrePayCashierInfoLJII != null) {
                iPrePayCashierInfoLJII.setRenderDataMap(MapKt.kmpMapOf(new Pair[0]));
            }
            objLIZIZ = C21152617jN.LIZIZ(interfaceC21156717k2LIZ, this);
            obj = null;
        } else {
            C21223317um.LIZ("Recharge/DealSetMemoryCache", "clear cache");
            obj = null;
            C21145117iA.LIZ = null;
            objLIZIZ = C21165017lN.LIZIZ;
        }
        this.LJFF = new C21158117kG(objLIZIZ);
        this.LJI = new C21158117kG(obj);
        this.LJII = Long.MAX_VALUE;
        this.LJIIIIZZ = new C21158117kG(obj);
        this.LJIIIZ = new C21158717kM(this);
        PublishSubject<Unit> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create()");
        this.LJIIJ = publishSubjectCreate;
    }
}
