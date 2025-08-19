package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS93S0100100_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0CHP, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CHP extends C0CHR {
    public final List<C0CHV> b;
    public final ILinkUserInfoCenter<ILinkPlayerInfoBridge> c;
    public final List<ILinkPlayerInfoBridge> d;
    public List<LinkmicPositionItem> e;
    public C0CHQ f;
    public final C0CHO g;

    @Override // X.C0CHV
    public final void detach() {
        this.c.B(this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0CHV
    public final void LIZIZ() {
        ILiveRoomBackendUtils liveRoomBackendUtils;
        long id;
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
            multiSceneEnterRoomStatisticsUtilsLIZ.LJFF();
        }
        this.c.K(this.g);
        List<T> onlineUserList = this.c.getOnlineUserList();
        Intrinsics.checkNotNull(onlineUserList);
        if (!onlineUserList.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initListData list is not empty, listSize=");
            sb.append(onlineUserList.size());
            C0Q4F.LJ("LinkUserCenterHandler", StringBuilderCache.release(sb));
            LJIIJ(onlineUserList);
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            if (iRoomModuleService != null && (liveRoomBackendUtils = iRoomModuleService.getLiveRoomBackendUtils()) != null) {
                IRoom iRoomLIZIZ = LinkPanelUtilKt.LIZIZ();
                if (iRoomLIZIZ != null) {
                    id = iRoomLIZIZ.getId();
                } else {
                    id = 0;
                }
                liveRoomBackendUtils.runPreBackend(id, C315680CIx.class, new ALambdaS93S0100100_6(jCurrentTimeMillis, this, 1));
            }
        }
        List<LinkmicPositionItem> listQ = this.c.Q();
        Intrinsics.checkNotNull(listQ);
        if (!listQ.isEmpty()) {
            LJIILIIL(listQ);
        }
    }

    @Override // X.C0CHR, X.C0CHV
    public final C315210CHc LIZJ(List<C0CI6> oldMergeDataList) {
        C0CI6 c0ci6;
        String idString;
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldMergeDataList, 10)), 16));
        for (Object obj : oldMergeDataList) {
            linkedHashMap.put(((C0CI6) obj).LIZ.getInteractId(), obj);
        }
        List<ILinkPlayerInfoBridge> list = this.d;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        boolean z = false;
        C0CI6 c0ci62 = null;
        while (it.hasNext()) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) it.next();
            C0CI6 c0ci63 = (C0CI6) linkedHashMap.get(iLinkPlayerInfoBridge.getInteractId());
            boolean z2 = true;
            if (c0ci63 != null) {
                if (c0ci63.LIZIZ(iLinkPlayerInfoBridge)) {
                    z2 = z;
                    c0ci6 = c0ci63;
                } else {
                    c0ci6 = C0CI6.LIZ(c0ci63, iLinkPlayerInfoBridge, null, null, null, 14);
                }
            } else {
                c0ci6 = new C0CI6(iLinkPlayerInfoBridge);
            }
            IBaseUser user = c0ci6.LIZ.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, C307660Buz.LIZJ()) && c0ci6 != c0ci63) {
                c0ci62 = c0ci6;
            }
            arrayList.add(c0ci6);
            z = z2;
        }
        return new C315210CHc(z, arrayList, c0ci62);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0CHO] */
    public C0CHP(List<? extends C0CHV> childHandlers, ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserCenter) {
        Intrinsics.checkNotNullParameter(childHandlers, "childHandlers");
        Intrinsics.checkNotNullParameter(linkUserCenter, "linkUserCenter");
        this.b = childHandlers;
        this.c = linkUserCenter;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new C0CHQ(new ArrayList(), 0L, null);
        this.g = new C310000Byl() { // from class: X.0CHO
            @Override // X.C310000Byl, X.C0CAI
            public final void LJIILJJIL(List<ILinkPlayerInfoBridge> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                LJIIJ(list);
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
            @Override // X.C310000Byl, X.C0CAI
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIILIIL(java.util.List<com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem> r5) {
                /*
                    r4 = this;
                    X.0CHP r0 = r4.a
                    java.util.List<com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem> r0 = r0.e
                    boolean r0 = X.C307660Buz.LJ(r0, r5)
                    r3 = r0 ^ 1
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "call onLockListChanged by linkUserCenter, hasModified = "
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = ",  lockList: "
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r1 = "LinkUserCenterHandler"
                    r0 = 0
                    X.C307660Buz.LIZ(r1, r2, r0)
                    if (r3 == 0) goto L71
                    X.0CHP r3 = r4.a
                    if (r5 == 0) goto L57
                    java.util.ArrayList r2 = new java.util.ArrayList
                    r0 = 10
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r5, r0)
                    r2.<init>(r0)
                    java.util.Iterator r1 = r5.iterator()
                L3d:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto L51
                    java.lang.Object r0 = r1.next()
                    com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem r0 = (com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem) r0
                    com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem r0 = com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItemKt.copy(r0)
                    r2.add(r0)
                    goto L3d
                L51:
                    java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r2)
                    if (r0 != 0) goto L5c
                L57:
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                L5c:
                    r3.e = r0
                    X.0CHP r0 = r4.a
                    X.0CHS r1 = r0.LIZ()
                    X.0CHP r0 = r4.a
                    java.util.List<com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem> r0 = r0.e
                    if (r0 != 0) goto L6e
                    java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
                L6e:
                    r1.LJJLIL(r0)
                L71:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0CHO.LJIILIIL(java.util.List):void");
            }

            @Override // X.C310000Byl, X.C0CAI
            public final void LJIIJ(List<ILinkPlayerInfoBridge> list) {
                String nickName;
                Intrinsics.checkNotNullParameter(list, "list");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call onOnlineListChanged by linkUserCenter, listSize: ");
                sb.append(Integer.valueOf(list.size()));
                C307660Buz.LIZ("LinkUserCenterHandler", StringBuilderCache.release(sb), false);
                boolean z = !C307660Buz.LJFF(this.a.d, list);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("call onOnlineListChanged, listSize: ");
                sb2.append(Integer.valueOf(list.size()));
                sb2.append(", hasModified = ");
                sb2.append(z);
                C0Q4F.LJ("LinkUserCenterHandler", StringBuilderCache.release(sb2));
                if (z) {
                    ((ArrayList) this.a.d).clear();
                    ((ArrayList) this.a.d).addAll(list);
                    C0CHP c0chp = this.a;
                    C315210CHc c315210CHcLIZJ = c0chp.LIZJ(c0chp.LIZ().LJJLJ());
                    boolean z2 = c315210CHcLIZJ.LIZ;
                    Iterator<C0CHV> it = c0chp.b.iterator();
                    while (it.hasNext()) {
                        c315210CHcLIZJ = it.next().LIZJ(c315210CHcLIZJ.LIZIZ);
                        if (c315210CHcLIZJ.LIZ) {
                            z2 = true;
                        }
                    }
                    boolean z3 = c315210CHcLIZJ.LIZ;
                    List<C0CI6> list2 = c315210CHcLIZJ.LIZIZ;
                    StringBuilder sb3 = new StringBuilder("\n");
                    int size = list2.size();
                    for (int i = 0; i < size; i++) {
                        C0CI6 c0ci6 = list2.get(i);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("position: ");
                        sb4.append(i);
                        sb4.append(", nickName = ");
                        IBaseUser user = c0ci6.LIZ.getUser();
                        Boolean boolValueOf = null;
                        if (user != null) {
                            nickName = user.getNickName();
                        } else {
                            nickName = null;
                        }
                        sb4.append(nickName);
                        sb4.append(", fanTicket = [");
                        sb4.append(c0ci6.LIZ.getFanTicket());
                        sb4.append(", ");
                        sb4.append(c0ci6.LIZ.getFanTicketDisplayStr());
                        sb4.append(", ");
                        sb4.append(c0ci6.LIZ.getFuzzyFanTicket());
                        sb4.append("], isEnlarged = ");
                        sb4.append(c0ci6.LIZ.isEnlarged());
                        sb4.append(", isBackground = ");
                        sb4.append(c0ci6.LIZ.isBackground());
                        sb4.append(", isMysteryMan = ");
                        IBaseUser user2 = c0ci6.LIZ.getUser();
                        if (user2 != null) {
                            boolValueOf = Boolean.valueOf(user2.isMysteryMan());
                        }
                        sb4.append(boolValueOf);
                        sb4.append(", linkTypeIsVideoOrAvatar = ");
                        sb4.append(C0CI5.LIZJ(c0ci6));
                        sb4.append(", mediaTypeIsVideoOrAvatar = ");
                        sb4.append(C0CI5.LIZLLL(c0ci6));
                        sb4.append('\n');
                        sb3.append(StringBuilderCache.release(sb4));
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("onOnlineListChanged:  hasModified = ");
                    sb5.append(z3);
                    sb5.append(", ");
                    sb5.append((Object) sb3);
                    C666540PyT.LIZ("DataMerge", StringBuilderCache.release(sb5), false);
                    if (z2) {
                        c315210CHcLIZJ.LIZ = true;
                        c0chp.LIZ().LJIIIZ(c315210CHcLIZJ);
                    }
                    C0CHS c0chsLIZ = this.a.LIZ();
                    List<? extends ILinkPlayerInfoBridge> listLIZ = KotlinTypeUtilsKt.LIZ(list);
                    if (listLIZ == null) {
                        listLIZ = CollectionsKt__CollectionsKt.emptyList();
                    }
                    c0chsLIZ.LJJLIIIJLLLLLLLZ(listLIZ);
                }
            }

            @Override // X.C310000Byl, X.C0CAI
            public final void LJIIL(List<ILinkPlayerInfoBridge> list, List<ILinkPlayerInfoBridge> peerList) {
                Intrinsics.checkNotNullParameter(list, "list");
                Intrinsics.checkNotNullParameter(peerList, "peerList");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call onLinkRoomOnlineListChanged by linkUserCenter, listSize: ");
                sb.append(Integer.valueOf(((CopyOnWriteArrayList) list).size()));
                sb.append(", peerListSize: ");
                sb.append(Integer.valueOf(peerList.size()));
                C307660Buz.LIZ("LinkUserCenterHandler", StringBuilderCache.release(sb), false);
            }

            @Override // X.C310000Byl, X.C0CAI
            public final void LJIIZILJ(List<ILinkPlayerInfoBridge> list, long j, IWaitingListUser iWaitingListUser) {
                String idString;
                IBaseUser userFlex;
                Intrinsics.checkNotNullParameter(list, "list");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call onWaitingListChanged by linkUserCenter, listSize: ");
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
                sb.append(Integer.valueOf(copyOnWriteArrayList.size()));
                sb.append(", totalCount: ");
                sb.append(j);
                sb.append(", waitingUserId: ");
                if (iWaitingListUser != null && (userFlex = iWaitingListUser.getUserFlex()) != null) {
                    idString = userFlex.getIdString();
                } else {
                    idString = null;
                }
                sb.append(idString);
                C307660Buz.LIZ("LinkUserCenterHandler", StringBuilderCache.release(sb), false);
                C0CHQ c0chq = new C0CHQ(copyOnWriteArrayList, j, iWaitingListUser);
                if (Intrinsics.areEqual(this.a.f, c0chq)) {
                    C0CHP c0chp = this.a;
                    c0chp.f = c0chq;
                    c0chp.LIZ().LIZJ(this.a.f);
                }
            }
        };
    }
}
