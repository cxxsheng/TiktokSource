package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Byn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310020Byn extends C0CHT {
    public final List<C0CHM> LIZIZ;
    public final ILinkUserInfoCenter<ILinkPlayerInfoBridge> LIZJ;
    public final List<ILinkPlayerInfoBridge> LIZLLL;
    public final C0CHN LJ;

    @Override // X.C0CHM
    public final void detach() {
        this.LIZJ.B(this.LJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0CHM
    public final void LIZIZ() {
        this.LIZJ.K(this.LJ);
        List<T> onlineUserList = this.LIZJ.getOnlineUserList();
        List<T> listN = this.LIZJ.N();
        if (onlineUserList != 0 && listN != 0) {
            LJIIL(onlineUserList, listN);
        }
    }

    @Override // X.C0CHT, X.C0CHM
    public final C315210CHc LIZ(List<C0CI6> oldMergeDataList) {
        C0CI6 c0ci6;
        String idString;
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldMergeDataList, 10)), 16));
        for (Object obj : oldMergeDataList) {
            linkedHashMap.put(((C0CI6) obj).LIZ.getInteractId(), obj);
        }
        List<ILinkPlayerInfoBridge> list = this.LIZLLL;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        boolean z = false;
        C0CI6 c0ci62 = null;
        while (true) {
            boolean z2 = true;
            if (!it.hasNext()) {
                break;
            }
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) it.next();
            C0CI6 c0ci63 = (C0CI6) linkedHashMap.get(iLinkPlayerInfoBridge.getInteractId());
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
        if ((!oldMergeDataList.isEmpty()) && ((ArrayList) this.LIZLLL).isEmpty()) {
            z = true;
        }
        return new C315210CHc(z, arrayList, c0ci62);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0CHN] */
    public C310020Byn(List<? extends C0CHM> remoteChildHandlers, ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserCenter) {
        Intrinsics.checkNotNullParameter(remoteChildHandlers, "remoteChildHandlers");
        Intrinsics.checkNotNullParameter(linkUserCenter, "linkUserCenter");
        this.LIZIZ = remoteChildHandlers;
        this.LIZJ = linkUserCenter;
        this.LIZLLL = new ArrayList();
        this.LJ = new C310000Byl() { // from class: X.0CHN
            @Override // X.C310000Byl, X.C0CAI
            public final void LJIIJ(List<ILinkPlayerInfoBridge> list) {
                Intrinsics.checkNotNullParameter(list, "list");
            }

            @Override // X.C310000Byl, X.C0CAI
            public final void LJIILJJIL(List<ILinkPlayerInfoBridge> list) {
                Intrinsics.checkNotNullParameter(list, "list");
            }

            @Override // X.C310000Byl, X.C0CAI
            public final void LJIIL(List<ILinkPlayerInfoBridge> list, List<ILinkPlayerInfoBridge> peerList) {
                C0CHU c0chu;
                Intrinsics.checkNotNullParameter(list, "list");
                Intrinsics.checkNotNullParameter(peerList, "peerList");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call onLinkRoomOnlineListChanged by linkUserCenter, listSize: ");
                sb.append(Integer.valueOf(list.size()));
                sb.append(", peerListSize: ");
                sb.append(Integer.valueOf(peerList.size()));
                C307660Buz.LIZ("LinkUserCenterHandler", StringBuilderCache.release(sb), false);
                for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : peerList) {
                    iLinkPlayerInfoBridge.setLinkRoomUser(true);
                    C309440Bxr.LIZIZ(iLinkPlayerInfoBridge, C0C58.LJIIL().LJIILJJIL);
                }
                boolean z = !C307660Buz.LJFF(peerList, this.a.LIZLLL);
                this.a.getClass();
                StringBuilder sb2 = new StringBuilder("\n");
                int size = peerList.size();
                int i = 0;
                while (true) {
                    c0chu = null;
                    String nickName = null;
                    if (i >= size) {
                        break;
                    }
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = peerList.get(i);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("position: ");
                    sb3.append(i);
                    sb3.append(", GuestItemData, nickName = ");
                    IBaseUser user = iLinkPlayerInfoBridge2.getUser();
                    if (user != null) {
                        nickName = user.getNickName();
                    }
                    sb3.append(nickName);
                    sb3.append(", linkType = ");
                    sb3.append(iLinkPlayerInfoBridge2.getLinkType());
                    sb3.append('\n');
                    sb2.append(StringBuilderCache.release(sb3));
                    i++;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onOnlineListChanged:  hasModified = ");
                sb4.append(z);
                sb4.append(", ");
                sb4.append((Object) sb2);
                C666540PyT.LIZ("DataMerge", StringBuilderCache.release(sb4), false);
                if (z) {
                    ((ArrayList) this.a.LIZLLL).clear();
                    ((ArrayList) this.a.LIZLLL).addAll(peerList);
                    C310020Byn c310020Byn = this.a;
                    C0CHU c0chu2 = c310020Byn.LIZ;
                    if (c0chu2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("proxy");
                        c0chu2 = null;
                    }
                    C315210CHc c315210CHcLIZ = c310020Byn.LIZ(c0chu2.LJJLJLI());
                    boolean z2 = c315210CHcLIZ.LIZ;
                    Iterator<C0CHM> it = c310020Byn.LIZIZ.iterator();
                    while (it.hasNext()) {
                        c315210CHcLIZ = it.next().LIZ(c315210CHcLIZ.LIZIZ);
                        if (c315210CHcLIZ.LIZ) {
                            z2 = true;
                        }
                    }
                    if (z2) {
                        c315210CHcLIZ.LIZ = true;
                        C0CHU c0chu3 = c310020Byn.LIZ;
                        if (c0chu3 != null) {
                            c0chu = c0chu3;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("proxy");
                        }
                        c0chu.LJIIZILJ(c315210CHcLIZ);
                    }
                }
            }
        };
    }
}
