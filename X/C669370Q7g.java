package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Q7g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C669370Q7g extends C0Q89 {
    public final List<C0Q8Q> b;
    public final List<ILinkPlayerInfoBridge> c;

    @Override // X.C0Q8Q
    public final void LIZIZ() {
    }

    @Override // X.C0Q8Q
    public final void detach() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C669370Q7g(List<? extends C0Q8Q> childHandlers) {
        Intrinsics.checkNotNullParameter(childHandlers, "childHandlers");
        this.b = childHandlers;
        this.c = new ArrayList();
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
