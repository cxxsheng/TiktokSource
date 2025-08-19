package com.bytedance.android.livesdk.gift.grouplive.component;

import X.C07VH;
import X.C1424950n4k;
import X.C1483690obU;
import X.C1486800ogV;
import X.C1635670sYc;
import X.C1643180skj;
import X.C17G4;
import X.C17HY;
import X.C21117317dg;
import X.C21209117sU;
import X.C21223317um;
import X.C658270Pl8;
import X.InterfaceC1162204Zt;
import X.InterfaceC1635630sYY;
import X.InterfaceC1636030sZC;
import X.InterfaceC1642330sjM;
import X.InterfaceC21118217dp;
import Y.AConsumerS117S0100000_30;
import Y.AObjectS180S0100000_43;
import androidx.lifecycle.MediatorLiveData;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.gift.grouplive.component.GroupComponentState;
import com.bytedance.android.livesdk.gift.grouplive.component.model.ContainerPosition;
import com.bytedance.android.livesdk.gift.grouplive.component.model.Layout;
import com.bytedance.android.livesdk.gift.grouplive.component.service.GroupCardCreateService;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.revenue.room.RevPadOrientation;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS119S0400000_43;
import kotlin.jvm.internal.ALambdaS124S1200000_43;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* loaded from: classes39.dex */
public final class GroupComponentDataStore extends BaseMVIDataStore<GroupComponentDataStore> implements C07VH {
    public static final /* synthetic */ KProperty<Object>[] C;
    public GroupComponentState.Style A;
    public final AObjectS180S0100000_43 B;
    public final GroupScope e;
    public final GroupCardCreateService f;
    public final C17G4 g;
    public final InterfaceC1642330sjM h;
    public final ReadOnlyProperty i;
    public final ReadOnlyProperty j;
    public final ReadOnlyProperty k;
    public final ReadOnlyProperty l;

    /* renamed from: m, reason: collision with root package name */
    public final ReadOnlyProperty f6460m;
    public final ReadOnlyProperty n;
    public final ReadOnlyProperty o;
    public final ReadOnlyProperty p;
    public final ReadOnlyProperty q;
    public final ReadOnlyProperty r;
    public final InterfaceC21118217dp s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC21118217dp f6461t;
    public final InterfaceC21118217dp u;
    public final InterfaceC21118217dp v;
    public final InterfaceC21118217dp w;
    public final InterfaceC21118217dp x;
    public final CompositeDisposable y;
    public final boolean z;

    public final InterfaceC21118217dp<GroupComponentDataStore, String> LJIIJJI() {
        return (InterfaceC21118217dp) this.o.getValue(this, C[6]);
    }

    public final InterfaceC21118217dp<GroupComponentDataStore, Integer> LJIILIIL() {
        return (InterfaceC21118217dp) this.p.getValue(this, C[7]);
    }

    public final InterfaceC21118217dp<GroupComponentDataStore, C21209117sU> LJIILJJIL() {
        return (InterfaceC21118217dp) this.i.getValue(this, C[0]);
    }

    public final InterfaceC21118217dp<GroupComponentDataStore, GroupComponentState.Mode> LJIILL() {
        return (InterfaceC21118217dp) this.k.getValue(this, C[2]);
    }

    public final InterfaceC21118217dp<GroupComponentDataStore, Layout> LJIILLIIL() {
        return (InterfaceC21118217dp) this.l.getValue(this, C[3]);
    }

    public final InterfaceC21118217dp<GroupComponentDataStore, GroupComponentState.Style> LJIIZILJ() {
        return (InterfaceC21118217dp) this.f6460m.getValue(this, C[4]);
    }

    public final InterfaceC21118217dp<GroupComponentDataStore, String> LJIJ() {
        return (InterfaceC21118217dp) this.n.getValue(this, C[5]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C21209117sU LJIJI() {
        return (C21209117sU) this.s.getValue(this, C[10]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final GroupComponentState.Style LJIJJ() {
        return (GroupComponentState.Style) this.v.getValue(this, C[13]);
    }

    @Override // X.C07VH
    public final void onStop() {
        this.y.clear();
        this.A = null;
        this.h.getDataCenter().removeObserver(this.B);
    }

    @Override // X.C07VH
    public final void onStart() {
        Observable<RevPadOrientation> observableU9;
        Disposable disposableSubscribe;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe2;
        LIZLLL(null, new ALambdaS927S0100000_43(this, 290));
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtPO0 = ((InterfaceC1636030sZC) C658270Pl8.LIZ(InterfaceC1636030sZC.class)).pO0();
        if (interfaceC1162204ZtPO0 != null && (observableOnValueChanged = interfaceC1162204ZtPO0.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS927S0100000_43(this, 291), 503))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.y);
        }
        RxUtilKt.LIZIZ(this.h.Pq0().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS927S0100000_43(this, 292), 503)), this.y);
        this.h.getDataCenter().observe("data_is_hiding_landscape_buttons", this.B);
        if (PadConfigUtils.LIZJ() && (observableU9 = this.g.U9()) != null && (disposableSubscribe = observableU9.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS927S0100000_43(this, 293), 503))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.y);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupComponentDataStore.class, "currentShowComponentItem", "getCurrentShowComponentItem()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GroupComponentDataStore.class, "currentComponentList", "getCurrentComponentList()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GroupComponentDataStore.class, "currentShowMode", "getCurrentShowMode()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GroupComponentDataStore.class, "currentShowPosition", "getCurrentShowPosition()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GroupComponentDataStore.class, "currentShowStyle", "getCurrentShowStyle()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(GroupComponentDataStore.class, "currentShowUrl", "getCurrentShowUrl()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(GroupComponentDataStore.class, "currentPayload", "getCurrentPayload()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(GroupComponentDataStore.class, "currentPlaceHolderHeight", "getCurrentPlaceHolderHeight()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(GroupComponentDataStore.class, "enableDrag", "getEnableDrag()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(GroupComponentDataStore.class, "currentVisibility", "getCurrentVisibility()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(GroupComponentDataStore.class, "_currentShowItem", "get_currentShowItem()Lcom/bytedance/android/livesdk/gift/grouplive/component/model/GroupContainerItem;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(GroupComponentDataStore.class, "_placeHolderHeight", "get_placeHolderHeight()I", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(GroupComponentDataStore.class, "_currentShowModel", "get_currentShowModel()Lcom/bytedance/android/livesdk/gift/grouplive/component/GroupComponentState$Mode;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(GroupComponentDataStore.class, "_currentShowStyle", "get_currentShowStyle()Lcom/bytedance/android/livesdk/gift/grouplive/component/GroupComponentState$Style;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(GroupComponentDataStore.class, "_currentLayout", "get_currentLayout()Lcom/bytedance/android/livesdk/gift/grouplive/component/model/Layout;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(GroupComponentDataStore.class, "_currentPayload", "get_currentPayload()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl16);
        C = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16};
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.bytedance.android.livesdk.gift.grouplive.component.GroupComponentState$Mode] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.bytedance.android.livesdk.gift.grouplive.component.GroupComponentState$Mode] */
    public final void LJIIJ(int i) {
        String value;
        ContainerPosition containerPosition;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r1 = GroupComponentState.Mode.EXPAND;
        objectRef.element = r1;
        if (i == r1.getValue()) {
            objectRef.element = r1;
        } else {
            ?? r12 = GroupComponentState.Mode.CLOSE;
            if (i == r12.getValue()) {
                objectRef.element = r12;
            }
        }
        C21209117sU c21209117sULJIJI = LJIJI();
        if (c21209117sULJIJI == null || (containerPosition = c21209117sULJIJI.LIZLLL) == null || (value = containerPosition.getUse()) == null) {
            value = GroupComponentState.Style.DEFAULT.getValue();
        }
        LIZLLL(null, new ALambdaS124S1200000_43(objectRef, (Ref.ObjectRef<GroupComponentState.Mode>) value, (String) this, (GroupComponentDataStore) 2));
    }

    public final void LJIL(List<C21209117sU> data) {
        int i;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.isEmpty()) {
            LJIIIIZZ(null, false);
            return;
        }
        C21209117sU c21209117sU = data.get(0);
        C21209117sU c21209117sULJIJI = LJIJI();
        C21209117sU c21209117sULJIJI2 = LJIJI();
        if (c21209117sULJIJI2 != null) {
            i = c21209117sULJIJI2.LIZ;
        } else {
            i = 0;
        }
        if (i != c21209117sU.LIZ && c21209117sU.LJ.length() == 0 && c21209117sU.LJFF.length() == 0 && c21209117sU.LJI.length() == 0) {
            return;
        }
        LJIJI();
        if (c21209117sU.LJ.length() == 0 && c21209117sU.LJFF.length() == 0 && c21209117sU.LJI.length() == 0) {
            LJIIIIZZ(c21209117sU, false);
            return;
        }
        LJIIIIZZ(c21209117sU, true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCurrentComponentList, layout:");
        sb.append(c21209117sU.LIZLLL.getLayout());
        C21223317um.LIZ("GroupComponentView", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setCurrentComponentList, timestamp");
        sb2.append(c21209117sU.LJIIIIZZ);
        sb2.append(", Payload:");
        sb2.append(c21209117sU.LIZJ);
        C21223317um.LIZ("GroupComponentView", StringBuilderCache.release(sb2));
        LIZLLL(null, new ALambdaS119S0400000_43(c21209117sULJIJI, c21209117sU, (C21209117sU) this, (GroupComponentDataStore) data, (List<C21209117sU>) 6));
    }

    public final void LJIIIIZZ(C21209117sU c21209117sU, boolean z) {
        if (z && c21209117sU != null) {
            this.f.LIZ(c21209117sU, this.z);
        } else {
            GroupCardCreateService groupCardCreateService = this.f;
            CompositeDisposable compositeDisposable = groupCardCreateService.i;
            if (compositeDisposable != null) {
                compositeDisposable.dispose();
            }
            groupCardCreateService.i = null;
            InterfaceC1635630sYY interfaceC1635630sYY = groupCardCreateService.g;
            if (interfaceC1635630sYY != null) {
                interfaceC1635630sYY.dismiss();
            }
            groupCardCreateService.g = null;
            LIZLLL(null, new ALambdaS927S0100000_43(this, 289));
        }
        GroupScope groupScope = this.e;
        ScopeManager.LIZ.getClass();
        C1483690obU c1483690obU = (C1483690obU) ScopeManager.LJFF(groupScope, C1483690obU.class);
        if (z && c21209117sU != null) {
            if (c1483690obU != null) {
                c1483690obU.LIZ(new C1424950n4k(true, Integer.valueOf(c21209117sU.LIZ), c21209117sU.LIZJ));
            }
        } else {
            if (c1483690obU == null) {
                return;
            }
            c1483690obU.LIZ(new C1424950n4k(0));
        }
    }

    public final void LJIIIZ(Layout layout, boolean z) {
        Object objCreateFailure;
        int i;
        String name;
        int standardWidth;
        int standardHeight;
        ContainerPosition containerPosition;
        ContainerPosition containerPosition2;
        ContainerPosition containerPosition3;
        Intrinsics.checkNotNullParameter(layout, "layout");
        LIZLLL(null, new ALambdaS516S0200000_43(this, layout, 64));
        if (z) {
            Object obj = "";
            try {
                ContainerPosition containerPosition4 = new ContainerPosition();
                C21209117sU c21209117sULJIJI = LJIJI();
                if (c21209117sULJIJI == null || (containerPosition3 = c21209117sULJIJI.LIZLLL) == null || (name = containerPosition3.getName()) == null) {
                    name = "";
                }
                containerPosition4.setName(name);
                C21209117sU c21209117sULJIJI2 = LJIJI();
                if (c21209117sULJIJI2 != null && (containerPosition2 = c21209117sULJIJI2.LIZLLL) != null) {
                    standardWidth = containerPosition2.getStandardWidth();
                } else {
                    standardWidth = 375;
                }
                containerPosition4.setStandardWidth(standardWidth);
                C21209117sU c21209117sULJIJI3 = LJIJI();
                if (c21209117sULJIJI3 != null && (containerPosition = c21209117sULJIJI3.LIZLLL) != null) {
                    standardHeight = containerPosition.getStandardHeight();
                } else {
                    standardHeight = 812;
                }
                containerPosition4.setStandardHeight(standardHeight);
                containerPosition4.setUse(LJIJJ().getValue());
                containerPosition4.setLayout(layout);
                objCreateFailure = GsonHelper.get().toJson(containerPosition4);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.gi.gro6.com3.gro63", "rposcha", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            String str = (String) obj;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("position: ");
            sb.append(str);
            C21223317um.LIZ("GroupComponentView", StringBuilderCache.release(sb));
            C17HY c17hy = C17HY.LIZ;
            C1643180skj c1643180skj = new C1643180skj();
            c17hy.getClass();
            C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
            c1635670sYc.LIZ("room_id", Long.valueOf(this.g.getRoom().getValue().getRoomId()).toString());
            c1635670sYc.LIZ("anchor_id", this.g.getRoom().getValue().getAnchorId());
            c1635670sYc.LIZ("position", str);
            C21209117sU c21209117sULJIJI4 = LJIJI();
            if (c21209117sULJIJI4 != null) {
                i = c21209117sULJIJI4.LIZ;
            } else {
                i = 0;
            }
            c1635670sYc.LIZ("type", Integer.valueOf(i).toString());
            RxUtilKt.LIZIZ(((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/anchor/interaction_container/update_container_position/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS369S0000000_15.get$arr$(129), 503), new AConsumerS117S0100000_30((Function1) AFLambdaS401S0000000_42.get$arr$(9), 503)), this.y);
        }
    }

    public GroupComponentDataStore(GroupScope scope, GroupCardCreateService cardCreateService, C17G4 roomContext, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(cardCreateService, "cardCreateService");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.e = scope;
        this.f = cardCreateService;
        this.g = roomContext;
        this.h = roomDataService;
        C21117317dg c21117317dgLIZ = LJII(null).LIZ();
        KProperty<Object>[] kPropertyArr = C;
        this.i = c21117317dgLIZ.LIZ(kPropertyArr[0]);
        this.j = LJFF(new ArrayList()).LIZ().LIZ(kPropertyArr[1]);
        this.k = LJFF(GroupComponentState.Mode.EXPAND).LIZ().LIZ(kPropertyArr[2]);
        this.l = LJFF(new Layout(0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f)).LIZ().LIZ(kPropertyArr[3]);
        this.f6460m = LJFF(GroupComponentState.Style.DEFAULT).LIZ().LIZ(kPropertyArr[4]);
        this.n = LJII("").LIZ().LIZ(kPropertyArr[5]);
        this.o = LJFF("").LIZ().LIZ(kPropertyArr[6]);
        this.p = LJFF(0).LIZ().LIZ(kPropertyArr[7]);
        this.q = LJFF(Boolean.FALSE).LIZ().LIZ(kPropertyArr[8]);
        this.r = LJFF(Boolean.TRUE).LIZ().LIZ(kPropertyArr[9]);
        this.s = LJIILJJIL();
        this.f6461t = LJIILIIL();
        this.u = LJIILL();
        this.v = LJIIZILJ();
        this.w = LJIILLIIL();
        this.x = LJIIJJI();
        this.y = new CompositeDisposable();
        this.z = roomContext.isAnchor().getValue().booleanValue();
        this.B = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 17);
    }
}
