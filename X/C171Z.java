package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revlink.impl.multianchor.feed.wm.FeedMultiWindowManager;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.171Z, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C171Z implements C17AJ, C172S, InterfaceC210062172b, C171E {
    public final C21028117Am a;
    public final FeedMultiWindowManager b;
    public final C172M c;
    public final Function0<Pair<Integer, Integer>> d;
    public final CompositeDisposable e;
    public int f;
    public final HashMap<String, BaseStatefulMethod.Provider> g;
    public InterfaceC20971716vI h;
    public final C171B i;
    public final C171C j;
    public final C20974316vi k;
    public final Lazy l;

    public final void LJ() {
        if (!AnonymousClass1700.LIZ.LIZIZ()) {
            this.e.clear();
            RxUtilKt.LIZIZ(((C17AI) C1486800ogV.LIZ(C17AI.class)).qk(new InterfaceC1417900mtN() { // from class: X.0mtI
                @Override // X.InterfaceC1417910mtO
                public final Map<String, InterfaceC1418390muA<Object, ?>> LIZ(IJSBridgeManager iJSBridgeManager) {
                    return C1417660msz.LIZ(iJSBridgeManager);
                }

                @Override // X.InterfaceC1417910mtO
                public final Map<String, BaseStatelessMethod<Object, ?>> LIZIZ(IJSBridgeManager iJSBridgeManager) {
                    return C1417660msz.LIZIZ(iJSBridgeManager);
                }

                @Override // X.InterfaceC1417900mtN
                public final Map<String, BaseStatelessMethod<?, ?>> LIZJ(IJSBridgeManager manager) {
                    Intrinsics.checkNotNullParameter(manager, "manager");
                    return MapsKt__MapsKt.emptyMap();
                }

                @Override // X.InterfaceC1417900mtN
                public final Map<String, BaseStatefulMethod.Provider> LIZLLL(IJSBridgeManager manager) {
                    Intrinsics.checkNotNullParameter(manager, "manager");
                    return this.a.LJI();
                }
            }), this.e);
        }
    }

    public final Map<String, BaseStatefulMethod.Provider> LJI() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("getAnchorPkInfo", new BaseStatefulMethod.Provider() { // from class: X.171g
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AnonymousClass1720(C20901916k2.LJIIJ(), this.a.h);
            }
        });
        linkedHashMap.put("handlePkLynxView", new BaseStatefulMethod.Provider() { // from class: X.171c
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C210027170s(C20901916k2.LJIIJ(), this.a.h);
            }
        });
        linkedHashMap.put("getLiveServiceTime", new BaseStatefulMethod.Provider() { // from class: X.0PG2
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C646160PFz();
            }
        });
        linkedHashMap.put("sendDataToTargetLynx", new BaseStatefulMethod.Provider() { // from class: X.171i
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C210045171k(C20901916k2.LJIIJ(), this.a.h);
            }
        });
        linkedHashMap.put("revenue.getRevenueInteractData", new BaseStatefulMethod.Provider() { // from class: X.171m
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C210064172d(C20901916k2.LJIIJ(), this.a.h);
            }
        });
        linkedHashMap.put("handlePkNativeView", new BaseStatefulMethod.Provider() { // from class: X.171d
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C172Y(C20901916k2.LJIIJ(), null, this.a.k, 2);
            }
        });
        linkedHashMap.put("handleBattleBgImage", new BaseStatefulMethod.Provider() { // from class: X.171o
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C210051171q(C20901916k2.LJIIJ(), this.a.c);
            }
        });
        linkedHashMap.put("modifyAnchorTopOffset", new BaseStatefulMethod.Provider() { // from class: X.171s
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C172Q(C20901916k2.LJIIJ(), this.a);
            }
        });
        linkedHashMap.put("observeRevenueInteractData", new BaseStatefulMethod.Provider() { // from class: X.171v
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C210063172c(this.a.h);
            }
        });
        linkedHashMap.putAll(this.g);
        return linkedHashMap;
    }

    @Override // X.InterfaceC210062172b
    public final boolean LIZLLL(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return this.k.LIZLLL(tag);
    }

    @Override // X.C171E
    public final void LIZIZ(final C17MI c17mi) {
        if (AnonymousClass1700.LIZ.LIZIZ() && c17mi != null) {
            c17mi.A20(new Function1() { // from class: X.171a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object it) {
                    C171Z c171z = this.a;
                    C17MI c17mi2 = c17mi;
                    Intrinsics.checkNotNullParameter(it, "it");
                    for (Map.Entry entry : ((LinkedHashMap) c171z.LJI()).entrySet()) {
                        C17NE<?> c17neM8 = c17mi2.m8();
                        if (c17neM8 != null) {
                            c17neM8.registerMethod((String) entry.getKey(), (BaseStatefulMethod.Provider) entry.getValue());
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // X.C172S
    public final void LJFF(int i) {
        if (((Boolean) this.l.getValue()).booleanValue()) {
            return;
        }
        this.f = i;
        C21028117Am c21028117Am = this.a;
        new C21031317Bs(AnonymousClass1702.LIZ.LIZ().getDynamicOffset(), UtilityKotlinExtentionsKt.LJIIJ(this.f));
        c21028117Am.getClass();
        c21028117Am.LIZIZ.getClass();
        c21028117Am.LIZIZ.LIZLLL();
    }

    @Override // X.C17AJ
    public final void LIZJ(List<? extends IAnchorLinkUser> list) {
        String string;
        StringBuilder sb = new StringBuilder("onOnlineListRefresh list = ");
        ArrayList arrayList = null;
        if (list != null) {
            string = list.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", wrappedList = ");
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<? extends IAnchorLinkUser> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C20972416vP(it.next()));
            }
        }
        sb.append(arrayList);
        C21223317um.LIZLLL("multi_lynx", sb.toString());
        this.i.LIZJ(list);
        this.j.LIZJ(list);
    }

    @Override // X.InterfaceC210062172b
    public final void LIZ(int i, List list) {
        this.k.LIZ(i, list);
    }

    public C171Z(C21028117Am bridge, FeedMultiWindowManager windowManager, C172M c172m, FeedMultiWindowManager dynamicWindowManager, Function0 getPlayerWH) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(windowManager, "windowManager");
        Intrinsics.checkNotNullParameter(dynamicWindowManager, "dynamicWindowManager");
        Intrinsics.checkNotNullParameter(getPlayerWH, "getPlayerWH");
        this.a = bridge;
        this.b = windowManager;
        this.c = c172m;
        this.d = getPlayerWH;
        this.e = new CompositeDisposable();
        this.g = new HashMap<>();
        this.i = new C171B(bridge, windowManager, c172m, dynamicWindowManager, getPlayerWH);
        this.j = new C171C(bridge, windowManager, c172m, dynamicWindowManager, getPlayerWH);
        this.k = new C20974316vi(new AObjectS332S0100000_43(this, 451));
        this.l = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(348));
    }
}
