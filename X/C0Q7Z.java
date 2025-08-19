package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Q7Z, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q7Z extends C0Q89 {
    public final List<C0Q8Q> b;
    public final List<ILinkPlayerInfoBridge> c;
    public final List<ILinkPlayerInfoBridge> d;
    public List<LinkmicPositionItem> e;

    @Override // X.C0Q8Q
    public final void LIZIZ() {
    }

    @Override // X.C0Q8Q
    public final void detach() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0Q7Z(List<? extends C0Q8Q> childHandlers) {
        Intrinsics.checkNotNullParameter(childHandlers, "childHandlers");
        this.b = childHandlers;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(java.util.List<? extends com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem> r4) {
        /*
            r3 = this;
            java.util.List<com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem> r0 = r3.e
            boolean r0 = X.C307660Buz.LJ(r0, r4)
            r0 = r0 ^ 1
            if (r0 == 0) goto L4b
            if (r4 == 0) goto L35
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r4.iterator()
        L1b:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r1.next()
            com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem r0 = (com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem) r0
            com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem r0 = com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItemKt.copy(r0)
            r2.add(r0)
            goto L1b
        L2f:
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r2)
            if (r0 != 0) goto L3a
        L35:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L3a:
            r3.e = r0
            X.0Py5 r1 = r3.LJ()
            java.util.List<com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem> r0 = r3.e
            if (r0 != 0) goto L48
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L48:
            r1.LJJLIL(r0)
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Q7Z.LJI(java.util.List):void");
    }

    public final void LJII(List<ILinkPlayerInfoBridge> list) {
        if (!C307660Buz.LJFF(this.c, list)) {
            ((ArrayList) this.c).clear();
            if (list != null) {
                ((ArrayList) this.c).addAll(list);
            }
            C0Q85 c0q85LIZJ = LIZJ(LJ().LJJLJ());
            boolean z = c0q85LIZJ.LIZ;
            Iterator<C0Q8Q> it = this.b.iterator();
            while (it.hasNext()) {
                c0q85LIZJ = it.next().LIZJ(c0q85LIZJ.LIZIZ);
                if (c0q85LIZJ.LIZ) {
                    z = true;
                }
            }
            if (z) {
                c0q85LIZJ.LIZ = true;
                LJ().LJLIIL(c0q85LIZJ);
            }
        }
    }

    @Override // X.C0Q89, X.C0Q8Q
    public final C0Q85 LIZ(List<C0CI6> oldMergeDataList) {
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
        return new C0Q85(z, arrayList, c0ci62);
    }

    @Override // X.C0Q89, X.C0Q8Q
    public final C0Q85 LIZJ(List<C0CI6> oldMergeDataList) {
        C0CI6 c0ci6;
        String idString;
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldMergeDataList, 10)), 16));
        for (Object obj : oldMergeDataList) {
            linkedHashMap.put(((C0CI6) obj).LIZ.getInteractId(), obj);
        }
        List<ILinkPlayerInfoBridge> list = this.c;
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
        return new C0Q85(z, arrayList, c0ci62);
    }
}
