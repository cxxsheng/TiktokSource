package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ydf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869440ydf {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;
    public final Map<String, Object> LIZJ;
    public final boolean LIZLLL;
    public final InterfaceC1869520ydn LJ;
    public final InterfaceC1869520ydn LJFF;
    public final long LJI;

    public final String toString() {
        return this.LIZ;
    }

    public final C1869440ydf LIZIZ(C1869440ydf updateRequestData) {
        Intrinsics.checkNotNullParameter(updateRequestData, "updateRequestData");
        if (updateRequestData.LIZLLL == this.LIZLLL && Intrinsics.areEqual(updateRequestData.LIZ, this.LIZ)) {
            Map<String, Object> mutableMap = updateRequestData.LIZIZ;
            if (mutableMap == null) {
                mutableMap = this.LIZIZ;
            } else {
                Map<String, Object> map = this.LIZIZ;
                if (map != null) {
                    mutableMap = MapsKt__MapsKt.toMutableMap(map);
                    mutableMap.putAll(updateRequestData.LIZIZ);
                }
            }
            Map<String, Object> mutableMap2 = updateRequestData.LIZJ;
            if (mutableMap2 == null) {
                mutableMap2 = this.LIZJ;
            } else {
                Map<String, Object> map2 = this.LIZJ;
                if (map2 != null) {
                    mutableMap2 = MapsKt__MapsKt.toMutableMap(map2);
                    mutableMap2.putAll(updateRequestData.LIZJ);
                }
            }
            return new C1869440ydf(this.LIZ, mutableMap, mutableMap2, this.LIZLLL, LIZ(this.LJ, updateRequestData.LJ), LIZ(this.LJFF, updateRequestData.LJFF), this.LJI);
        }
        return null;
    }

    public static InterfaceC1869520ydn LIZ(InterfaceC1869520ydn interfaceC1869520ydn, InterfaceC1869520ydn interfaceC1869520ydn2) {
        if (interfaceC1869520ydn == null) {
            if (interfaceC1869520ydn2 == null) {
                return null;
            }
            return interfaceC1869520ydn2;
        }
        if (interfaceC1869520ydn2 == null) {
            return interfaceC1869520ydn;
        }
        if (interfaceC1869520ydn instanceof C1869450ydg) {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) ((C1869450ydg) interfaceC1869520ydn).LIZ);
            mutableList.add(interfaceC1869520ydn2);
            return new C1869450ydg(mutableList);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(interfaceC1869520ydn);
        arrayList.add(interfaceC1869520ydn2);
        return new C1869450ydg(arrayList);
    }

    public C1869440ydf(String instanceId, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, boolean z, InterfaceC1869520ydn interfaceC1869520ydn, InterfaceC1869520ydn interfaceC1869520ydn2, long j) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        this.LIZ = instanceId;
        this.LIZIZ = map;
        this.LIZJ = map2;
        this.LIZLLL = z;
        this.LJ = interfaceC1869520ydn;
        this.LJFF = interfaceC1869520ydn2;
        this.LJI = j;
    }
}
