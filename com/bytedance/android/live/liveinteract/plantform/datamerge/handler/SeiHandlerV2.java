package com.bytedance.android.live.liveinteract.plantform.datamerge.handler;

import X.AbstractC315700CIz;
import X.C0C3B;
import X.C0CI6;
import X.C307660Buz;
import X.C309360Bxj;
import X.C315210CHc;
import X.C315300CHl;
import X.C315640CIt;
import X.C315660CIv;
import X.C315670CIw;
import X.C315680CIx;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC315330CHo;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.plantform.datamerge.handler.SeiHandlerV2;
import com.bytedance.android.live.liveinteract.plantform.model.MultiLinkFeedStoreData;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS943S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes52.dex */
public final class SeiHandlerV2 extends AbstractC315700CIz {
    public final InterfaceC315330CHo b;
    public C315660CIv c;
    public final List<C315640CIt> d;
    public final long e;
    public SeiAppData f;
    public final AtomicLong g;
    public final BehaviorSubject<SeiAppData> h;
    public final CompositeDisposable i;
    public final C315670CIw j;

    @Override // X.C0CHV
    public final void detach() {
        this.i.clear();
        this.b.LJJIIJZLJL(this.j);
    }

    @Override // X.C0CHV
    public final void LIZIZ() {
        ILiveRoomBackendUtils liveRoomBackendUtils;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        ILiveRoomBackendUtils liveRoomBackendUtils2;
        long id;
        RxUtilKt.LIZIZ(LIZ().LJI().subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 279), 125)), this.i);
        this.b.LJJJZ(this.j);
        Observable observableShare = this.h.distinctUntilChanged().map(new AFunctionS440S0100000_6((Function1) new ALambdaS890S0100000_6(this, 282), 8)).share();
        final AFLambdaS358S0000000_6 aFLambdaS358S0000000_6 = AFLambdaS358S0000000_6.get$arr$(84);
        Observable map = observableShare.filter(new Predicate(aFLambdaS358S0000000_6) { // from class: X.0CJ1
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS358S0000000_6, "function");
                this.a = aFLambdaS358S0000000_6;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).map(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(85), 8));
        final AFLambdaS358S0000000_6 aFLambdaS358S0000000_62 = AFLambdaS358S0000000_6.get$arr$(86);
        Observable observableMerge = Observable.merge(map, observableShare.filter(new Predicate(aFLambdaS358S0000000_62) { // from class: X.0CJ1
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS358S0000000_62, "function");
                this.a = aFLambdaS358S0000000_62;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).map(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(87), 8)).sample(this.e, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()));
        final ALambdaS890S0100000_6 aLambdaS890S0100000_6 = new ALambdaS890S0100000_6(this, 280);
        this.i.add(observableMerge.filter(new Predicate(aLambdaS890S0100000_6) { // from class: X.0CJ1
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS890S0100000_6, "function");
                this.a = aLambdaS890S0100000_6;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 281), 125)));
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        long id2 = 0;
        if (iRoomModuleService != null && (liveRoomBackendUtils2 = iRoomModuleService.getLiveRoomBackendUtils()) != null) {
            Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
            if (currentRoom != null) {
                id = currentRoom.getId();
            } else {
                id = 0;
            }
            liveRoomBackendUtils2.runPreBackend(id, MultiLinkFeedStoreData.class, new ALambdaS943S0100000_6(this, 5));
        }
        IRoomModuleService iRoomModuleService2 = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService2 != null && (liveRoomBackendUtils = iRoomModuleService2.getLiveRoomBackendUtils()) != null) {
            InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
            if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null) {
                id2 = value.getId();
            }
            liveRoomBackendUtils.runPreBackend(id2, C315680CIx.class, new ALambdaS943S0100000_6(this, 6));
        }
    }

    @Override // X.AbstractC315700CIz
    public final void LJFF(SeiAppData sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        this.h.onNext(sei);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0CIw] */
    public SeiHandlerV2(InterfaceC315330CHo rtcManagerForDataMerge) {
        Intrinsics.checkNotNullParameter(rtcManagerForDataMerge, "rtcManagerForDataMerge");
        this.b = rtcManagerForDataMerge;
        this.c = new C315660CIv(0, 0, 0, 0);
        this.d = new ArrayList();
        this.e = C0C3B.LIZ.getValue().LJI();
        this.g = new AtomicLong(-1L);
        BehaviorSubject<SeiAppData> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.h = behaviorSubjectCreate;
        this.i = new CompositeDisposable();
        this.j = new C315300CHl() { // from class: X.0CIw
            @Override // X.C315300CHl, X.C0CLD
            public final void LJ(String str) {
                super.LJ(str);
                SeiHandlerV2 seiHandlerV2 = this.LIZ;
                if (!((ArrayList) seiHandlerV2.d).isEmpty()) {
                    C307660Buz.LIZ("SeiHandlerV2", "clear", false);
                    ((ArrayList) seiHandlerV2.d).clear();
                    seiHandlerV2.LJ();
                }
            }
        };
    }

    @Override // X.C0CHR, X.C0CHV
    public final C315210CHc LIZJ(List<C0CI6> oldMergeDataList) {
        C0CI6 c0ci6LIZ;
        String idString;
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        List<C315640CIt> list = this.d;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            linkedHashMap.put(((C315640CIt) next).LIZ, next);
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldMergeDataList, 10));
        boolean z = false;
        C0CI6 c0ci6 = null;
        for (C0CI6 c0ci62 : oldMergeDataList) {
            C315640CIt c315640CIt = (C315640CIt) linkedHashMap.get(c0ci62.LIZ.getInteractId());
            if (c0ci62.LIZLLL(c315640CIt)) {
                c0ci6LIZ = c0ci62;
            } else {
                c0ci6LIZ = C0CI6.LIZ(c0ci62, null, null, c315640CIt, null, 11);
                z = true;
            }
            IBaseUser user = c0ci6LIZ.LIZ.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, C307660Buz.LIZJ()) && c0ci6LIZ != c0ci62) {
                c0ci6 = c0ci6LIZ;
            }
            arrayList.add(c0ci6LIZ);
        }
        return new C315210CHc(z, arrayList, c0ci6);
    }
}
