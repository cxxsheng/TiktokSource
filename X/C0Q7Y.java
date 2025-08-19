package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Q7Y, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q7Y extends C0Q89 {
    public final InterfaceC669640Q8h b;
    public final String c;
    public final List<C315640CIt> d;
    public int e;

    @Override // X.C0Q8Q
    public final void LIZIZ() {
    }

    @Override // X.C0Q8Q
    public final void detach() {
    }

    public C0Q7Y(InterfaceC669640Q8h callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b = callback;
        this.c = "FeedViewSeiHandler";
        this.d = new ArrayList();
    }

    @Override // X.C0Q89, X.C0Q8Q
    public final C0Q85 LIZJ(List<C0CI6> oldMergeDataList) {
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
        return new C0Q85(z, arrayList, c0ci6);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.bytedance.android.livesdkapi.model.SeiAppData r19) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Q7Y.LJI(com.bytedance.android.livesdkapi.model.SeiAppData):void");
    }
}
