package com.bytedance.android.live.liveinteract.plantform.datamerge.handler;

import X.AbstractC315700CIz;
import X.C0CI6;
import X.C307660Buz;
import X.C309360Bxj;
import X.C315210CHc;
import X.C315300CHl;
import X.C315640CIt;
import X.C315650CIu;
import X.C315660CIv;
import X.C315680CIx;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC315330CHo;
import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.plantform.datamerge.handler.SeiHandlerV1;
import com.bytedance.android.live.liveinteract.plantform.model.MultiLinkFeedStoreData;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS943S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes52.dex */
public final class SeiHandlerV1 extends AbstractC315700CIz {
    public final InterfaceC315330CHo b;
    public C315660CIv c;
    public final List<C315640CIt> d;
    public final CompositeDisposable e;
    public final C315650CIu f;

    @Override // X.C0CHV
    public final void detach() {
        this.e.clear();
        this.b.LJJIIJZLJL(this.f);
    }

    @Override // X.C0CHV
    public final void LIZIZ() {
        ILiveRoomBackendUtils liveRoomBackendUtils;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        ILiveRoomBackendUtils liveRoomBackendUtils2;
        long id;
        RxUtilKt.LIZIZ(LIZ().LJI().subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 278), 124)), this.e);
        this.b.LJJJZ(this.f);
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        long id2 = 0;
        if (iRoomModuleService != null && (liveRoomBackendUtils2 = iRoomModuleService.getLiveRoomBackendUtils()) != null) {
            Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
            if (currentRoom != null) {
                id = currentRoom.getId();
            } else {
                id = 0;
            }
            liveRoomBackendUtils2.runPreBackend(id, MultiLinkFeedStoreData.class, new ALambdaS943S0100000_6(this, 3));
        }
        IRoomModuleService iRoomModuleService2 = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService2 != null && (liveRoomBackendUtils = iRoomModuleService2.getLiveRoomBackendUtils()) != null) {
            InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
            if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null) {
                id2 = value.getId();
            }
            liveRoomBackendUtils.runPreBackend(id2, C315680CIx.class, new ALambdaS943S0100000_6(this, 4));
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0CIu] */
    public SeiHandlerV1(InterfaceC315330CHo rtcManagerForDataMerge) {
        Intrinsics.checkNotNullParameter(rtcManagerForDataMerge, "rtcManagerForDataMerge");
        this.b = rtcManagerForDataMerge;
        this.c = new C315660CIv(0, 0, 0, 0);
        this.d = new ArrayList();
        this.e = new CompositeDisposable();
        this.f = new C315300CHl() { // from class: X.0CIu
            @Override // X.C315300CHl, X.C0CLD
            public final void LJ(String str) {
                super.LJ(str);
                SeiHandlerV1 seiHandlerV1 = this.LIZ;
                if (!((ArrayList) seiHandlerV1.d).isEmpty()) {
                    C307660Buz.LIZ("SeiHandlerV1", "clear", false);
                    ((ArrayList) seiHandlerV1.d).clear();
                    seiHandlerV1.LJ();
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

    @Override // X.AbstractC315700CIz
    public final void LJFF(SeiAppData sei) {
        String string;
        Object next;
        IRoom value;
        Intrinsics.checkNotNullParameter(sei, "sei");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            string = Long.valueOf(value.getId()).toString();
        } else {
            string = null;
        }
        if (!Intrinsics.areEqual(sei.LIZJ(), string)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sei channel id wrong ");
            sb.append(sei.LIZJ());
            sb.append(" room ");
            sb.append(string);
            ALogger.d("SeiHandlerV1", StringBuilderCache.release(sb));
            return;
        }
        if (this.c.LIZ != sei.LJIILIIL() || this.c.LIZIZ != sei.LJIIL() || this.c.LIZJ != sei.LJII() || this.c.LIZLLL != sei.LJIIIZ()) {
            this.c = new C315660CIv(sei.LJIILIIL(), sei.LJIIL(), sei.LJII(), sei.LJIIIZ());
            LIZ().LIZIZ(this.c);
        }
        ArrayList arrayList = new ArrayList();
        int size = sei.LJFF().size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            SeiRegion seiRegion = sei.LJFF().get(i);
            Iterator it = ((ArrayList) this.d).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C315640CIt) next).LIZ, seiRegion.getInteractId())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C315640CIt c315640CIt = (C315640CIt) next;
            if (c315640CIt != null) {
                if (seiRegion.getType() == c315640CIt.LIZJ && seiRegion.position == c315640CIt.LIZLLL && seiRegion.isTalking() == c315640CIt.LIZIZ && seiRegion.isVisible() == c315640CIt.LJ) {
                    arrayList.add(c315640CIt);
                } else {
                    arrayList.add(C315640CIt.LIZ(c315640CIt, seiRegion.isTalking(), seiRegion.getType(), seiRegion.position, seiRegion.isVisible(), 1));
                }
            } else {
                String interactId = seiRegion.getInteractId();
                Intrinsics.checkNotNullExpressionValue(interactId, "getInteractId(...)");
                arrayList.add(new C315640CIt(seiRegion.getType(), seiRegion.position, interactId, seiRegion.isTalking(), seiRegion.isVisible()));
            }
            z = true;
        }
        if (z || arrayList.isEmpty()) {
            ((ArrayList) this.d).clear();
            ((ArrayList) this.d).addAll(arrayList);
            if (z) {
                LJ();
            }
        }
    }
}
