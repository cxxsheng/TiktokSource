package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import android.content.Context;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.live.revenue.platform.container.api.CenterServiceType;
import com.bytedance.android.live.revenue.platform.container.impl.core.NotifyRoomStateRequestState;
import com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.aio.context.AioCallContext;
import com.bytedance.revenue.platform.api.core.List_jvmAndroidSharedKt;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.17eQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21121917eQ implements InterfaceC21092017Zb {
    public final InterfaceC21093617Zr LIZ;
    public final InterfaceC21122117eS LIZIZ;
    public final C21092317Ze LIZJ;
    public final Context LIZLLL;
    public final RevenueInstanceScope LJ;
    public C21122317eU LJFF;
    public final BehaviorSubject<String> LJI;
    public final CompositeDisposable LJII;
    public boolean LJIIIIZZ;

    @Override // X.InterfaceC21092017Zb
    public final BehaviorSubject LIZ() {
        return this.LJI;
    }

    @Override // X.InterfaceC21092017Zb
    public final C21133517gI LIZJ() {
        C21122317eU c21122317eU = this.LJFF;
        if (c21122317eU != null) {
            return c21122317eU.LIZ;
        }
        return null;
    }

    @Override // X.InterfaceC21092017Zb
    public final C17MI getServiceCenter() {
        C21122317eU c21122317eU = this.LJFF;
        if (c21122317eU != null) {
            return c21122317eU.LIZIZ;
        }
        return null;
    }

    @Override // X.InterfaceC21092017Zb
    public final String getServiceVersion() {
        String str;
        C21122317eU c21122317eU = this.LJFF;
        if (c21122317eU == null || (str = c21122317eU.LIZJ) == null) {
            return "0.0.0.0";
        }
        return str;
    }

    @Override // X.InterfaceC21092017Zb
    public final void onWidgetLoaded() {
        C17NE<?> c17neM8;
        C17MI serviceCenter = getServiceCenter();
        if (serviceCenter != null && (c17neM8 = serviceCenter.m8()) != null) {
            c17neM8.updateGlobalProps(GlobalPropsHelper.INSTANCE.getPageGlobalPropsByActivity(this.LIZLLL));
        }
        if (!this.LJIIIIZZ) {
            this.LJIIIIZZ = true;
            DisposableKt.bind(((InterfaceC21122017eR) this.LIZ.LJIIJ(Reflection.getOrCreateKotlinClass(InterfaceC21122017eR.class), CenterServiceType.CENTER_SERVICE)).notifyRoomState(NotifyRoomStateRequestState.ENTERED.getTag()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(276), 926), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(277), 927)), this.LJII);
        }
    }

    @Override // X.InterfaceC21092017Zb
    public final void LIZLLL() throws NumberFormatException {
        int i;
        int i2;
        DisposableKt.bind(((InterfaceC21122017eR) this.LIZ.LJIIJ(Reflection.getOrCreateKotlinClass(InterfaceC21122017eR.class), CenterServiceType.CENTER_SERVICE)).notifyRoomState(NotifyRoomStateRequestState.LEFT.getTag()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(274), 928), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(278), 929)), this.LJII);
        if (getServiceVersion().length() != 0) {
            String version1 = getServiceVersion();
            Intrinsics.checkNotNullParameter(version1, "version1");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) version1, new char[]{'.'}, false, 0, 6, (Object) null);
            List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) "1.0.0.3007", new char[]{'.'}, false, 0, 6, (Object) null);
            int iMax = Math.max(listSplit$default.size(), listSplit$default2.size());
            for (int i3 = 0; i3 < iMax; i3++) {
                if (i3 < listSplit$default.size()) {
                    i = Integer.parseInt((String) listSplit$default.get(i3));
                } else {
                    i = 0;
                }
                if (i3 < listSplit$default2.size()) {
                    i2 = Integer.parseInt((String) listSplit$default2.get(i3));
                } else {
                    i2 = 0;
                }
                if (i > i2) {
                    break;
                }
                if (i < i2) {
                    ((AbstractC21092417Zf) C1486800ogV.LIZ(C21092317Ze.class)).LIZLLL();
                    break;
                }
            }
            C21133517gI c21133517gILIZJ = LIZJ();
            if (c21133517gILIZJ != null) {
                this.LIZIZ.LJJII(c21133517gILIZJ);
            }
        } else {
            ((AbstractC21092417Zf) C1486800ogV.LIZ(C21092317Ze.class)).LIZLLL();
            break;
        }
        ((AbstractC21092417Zf) C1486800ogV.LIZ(C21092317Ze.class)).LJIIIZ(this, this.LJ);
        this.LJII.dispose();
    }

    @Override // X.InterfaceC21092017Zb
    public final void onStart() {
        C17NE<?> c17neM8;
        String secUid;
        Observable<Boolean> observablePq0;
        Disposable disposableSubscribe;
        C21122317eU c21122317eULJIIJ = this.LIZJ.LJIIJ(this.LIZLLL, new AObjectS521S0100000_43(this, 244));
        this.LJFF = c21122317eULJIIJ;
        this.LIZJ.LJIILIIL(this, this.LJ);
        C21133517gI c21133517gI = c21122317eULJIIJ.LIZ;
        if (c21133517gI != null) {
            InterfaceC1641950sik interfaceC1641950sik = c21122317eULJIIJ.LIZIZ;
            Intrinsics.checkNotNull(interfaceC1641950sik, "null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.hybrid.impl.ui.BaseHybridComponentContainerBase");
            C1634510sWk aioCallContext = C21093217Zn.LIZ(((C21092917Zk) ((AbstractC21093117Zm) interfaceC1641950sik)).e, null);
            Intrinsics.checkNotNullParameter(aioCallContext, "aioCallContext");
            C21093317Zo c21093317Zo = C21093317Zo.LIZ;
            Object obj = aioCallContext.get(c21093317Zo.LIZ());
            if (obj != null) {
                AioCallContext aioCallContext2 = c21133517gI.b;
                Intrinsics.checkNotNull(aioCallContext2, "null cannot be cast to non-null type com.bytedance.platform.aio.context.MutableAioCallContext");
                ((C1634510sWk) aioCallContext2).LIZ(c21093317Zo.LIZ(), obj);
            }
            Object obj2 = aioCallContext.get(c21093317Zo.LIZIZ());
            if (obj2 != null) {
                AioCallContext aioCallContext3 = c21133517gI.b;
                Intrinsics.checkNotNull(aioCallContext3, "null cannot be cast to non-null type com.bytedance.platform.aio.context.MutableAioCallContext");
                ((C1634510sWk) aioCallContext3).LIZ(c21093317Zo.LIZIZ(), obj2);
            }
        }
        DisposableKt.bind(((InterfaceC21122017eR) this.LIZ.LJIIJ(Reflection.getOrCreateKotlinClass(InterfaceC21122017eR.class), CenterServiceType.PRE_CENTER_SERVICE)).notifyRoomState(NotifyRoomStateRequestState.PRE_ENTERED.getTag()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(279), 930), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(280), 931)), this.LJII);
        RevenueInstanceScope revenueInstanceScope = this.LJ;
        ScopeManager.LIZ.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) ScopeManager.LJFF(revenueInstanceScope, InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (observablePq0 = interfaceC1642330sjM.Pq0()) != null && (disposableSubscribe = observablePq0.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 547), 924))) != null) {
            DisposableKt.bind(disposableSubscribe, this.LJII);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C17G5 c17g5 = (C17G5) ScopeManager.LJFF(this.LJ, C17G5.class);
        if (c17g5 != null) {
            linkedHashMap.put("room_id", Long.valueOf(c17g5.k6().getId()));
            String anchorId = c17g5.k6().getAnchorId();
            Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
            linkedHashMap.put("anchor_id", anchorId);
            IBaseUser owner = c17g5.k6().getOwner();
            if (owner != null && (secUid = owner.getSecUid()) != null) {
                linkedHashMap.put("sec_anchor_id", secUid);
            }
            linkedHashMap.put("user_id", c17g5.m51().getIdString());
            linkedHashMap.put("sec_user_id", c17g5.m51().getSecUid());
        }
        C17MI serviceCenter = getServiceCenter();
        if (serviceCenter != null && (c17neM8 = serviceCenter.m8()) != null) {
            c17neM8.updateGlobalProps(linkedHashMap);
        }
    }

    @Override // X.InterfaceC21092017Zb
    public final void LIZIZ(NotifyServiceCenterStateRequest request) {
        List<InterfaceC21123317ee> listEmptyList;
        Intrinsics.checkNotNullParameter(request, "request");
        int state = request.getState();
        if (state == NotifyServiceCenterStateRequest.State.STARTED.getTag()) {
            String value = request.getServiceVersion();
            if (value == null) {
                value = getServiceVersion();
            }
            Intrinsics.checkNotNullParameter(value, "value");
            C21122317eU c21122317eU = this.LJFF;
            if (c21122317eU != null) {
                c21122317eU.LIZJ = value;
                this.LJI.onNext(value);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("center started, version is: ");
            sb.append(getServiceVersion());
            C21223317um.LIZLLL("DynamicCenterServiceManager", StringBuilderCache.release(sb));
            C21133517gI c21133517gILIZJ = LIZJ();
            if (c21133517gILIZJ != null) {
                this.LIZIZ.LJIILJJIL(List_jvmAndroidSharedKt.kmpListOf("core.service.DynamicHostService"), c21133517gILIZJ);
                return;
            }
            throw C21129117fa.LIZJ("update dynamic service before jsb ready, initialize failed", null);
        }
        if (state == NotifyServiceCenterStateRequest.State.SCRIPTS_LOADED.getTag()) {
            InterfaceC21122617eX stateLoaded = request.getStateLoaded();
            if (stateLoaded == null || (listEmptyList = stateLoaded.getServices()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
            Iterator<T> it = listEmptyList.iterator();
            while (it.hasNext()) {
                arrayList.add(((InterfaceC21123317ee) it.next()).getInterfaceId());
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateDynamicServices: ");
            sb2.append(arrayList);
            C21223317um.LIZLLL("DynamicCenterServiceManager", StringBuilderCache.release(sb2));
            C21133517gI c21133517gILIZJ2 = LIZJ();
            if (c21133517gILIZJ2 != null) {
                this.LIZIZ.LIZLLL(arrayList, c21133517gILIZJ2);
                return;
            }
            throw C21129117fa.LIZJ("update dynamic service before jsb ready, initialize failed", null);
        }
        if (state == NotifyServiceCenterStateRequest.State.STOPPED.getTag()) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("receive unknown state: ");
        sb3.append(request.getState());
        C21223317um.LIZJ(4, "DynamicCenterServiceManager", StringBuilderCache.release(sb3), null);
    }

    public C21121917eQ(InterfaceC21093617Zr rpcService, InterfaceC21122117eS centerService, C21092317Ze nativeHostServiceImpl, Context context, RevenueInstanceScope scope) {
        Intrinsics.checkNotNullParameter(rpcService, "rpcService");
        Intrinsics.checkNotNullParameter(centerService, "centerService");
        Intrinsics.checkNotNullParameter(nativeHostServiceImpl, "nativeHostServiceImpl");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LIZ = rpcService;
        this.LIZIZ = centerService;
        this.LIZJ = nativeHostServiceImpl;
        this.LIZLLL = context;
        this.LJ = scope;
        BehaviorSubject<String> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.LJI = behaviorSubjectCreate;
        this.LJII = new CompositeDisposable();
    }
}
