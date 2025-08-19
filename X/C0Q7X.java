package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Q7X, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q7X extends C0Q89 {
    public final IRoom b;
    public final InterfaceC669760Q8t c;
    public final String d;
    public final List<C315640CIt> e;

    @Override // X.C0Q8Q
    public final void LIZIZ() {
    }

    @Override // X.C0Q8Q
    public final void detach() {
    }

    @Override // X.C0Q89, X.C0Q8Q
    public final C0Q85 LIZ(List<C0CI6> oldMergeDataList) {
        C0CI6 c0ci6LIZ;
        String idString;
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        List<C315640CIt> list = this.e;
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
        return new C0Q85(z, arrayList, c0ci6);
    }

    public final void LJI(SeiAppData sei) {
        Long lValueOf;
        Object next;
        Intrinsics.checkNotNullParameter(sei, "sei");
        String strLIZJ = sei.LIZJ();
        IRoom room = this.c.getRoom();
        Long lValueOf2 = null;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        if (!Intrinsics.areEqual(strLIZJ, String.valueOf(lValueOf))) {
            String str = this.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sei channel id wrong ");
            sb.append(sei.LIZJ());
            sb.append(" room ");
            IRoom room2 = this.c.getRoom();
            if (room2 != null) {
                lValueOf2 = Long.valueOf(room2.getId());
            }
            sb.append(lValueOf2);
            ALogger.d(str, StringBuilderCache.release(sb));
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = sei.LJFF().size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            SeiRegion seiRegion = sei.LJFF().get(i);
            Iterator it = ((ArrayList) this.e).iterator();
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
                if (seiRegion.getType() == c315640CIt.LIZJ && seiRegion.position == c315640CIt.LIZLLL && seiRegion.isTalking() == c315640CIt.LIZIZ) {
                    arrayList.add(c315640CIt);
                } else if (seiRegion.getType() == c315640CIt.LIZJ && seiRegion.position == c315640CIt.LIZLLL) {
                    arrayList.add(C315640CIt.LIZ(c315640CIt, seiRegion.isTalking(), 0, 0, false, 29));
                } else {
                    arrayList.add(C315640CIt.LIZ(c315640CIt, false, seiRegion.getType(), seiRegion.position, false, 19));
                }
            } else {
                String interactId = seiRegion.getInteractId();
                Intrinsics.checkNotNullExpressionValue(interactId, "getInteractId(...)");
                arrayList.add(new C315640CIt(seiRegion.getType(), seiRegion.position, interactId, seiRegion.isTalking(), true));
            }
            z = true;
        }
        if (z || arrayList.isEmpty()) {
            ((ArrayList) this.e).clear();
            ((ArrayList) this.e).addAll(arrayList);
            if (z) {
                C0Q85 c0q85LIZ = LIZ(LJ().LJJLJLI());
                if (c0q85LIZ.LIZ) {
                    LJ().LJLILLLLZI(c0q85LIZ);
                }
            }
        }
    }

    public C0Q7X(IRoom iRoom, InterfaceC669760Q8t callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b = iRoom;
        this.c = callback;
        this.d = "RemoteFeedViewSeiHandler";
        this.e = new ArrayList();
    }
}
