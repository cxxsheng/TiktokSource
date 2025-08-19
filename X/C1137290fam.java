package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fam, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137290fam {
    public final C1137390faw LIZ;
    public final C1137370fau LIZIZ;
    public final C1137350fas LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1137290fam)) {
            return false;
        }
        C1137290fam c1137290fam = (C1137290fam) obj;
        return Intrinsics.areEqual(this.LIZ, c1137290fam.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1137290fam.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1137290fam.LIZJ);
    }

    public final int hashCode() {
        C1137390faw c1137390faw = this.LIZ;
        int iHashCode = (c1137390faw == null ? 0 : c1137390faw.hashCode()) * 31;
        C1137370fau c1137370fau = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1137370fau == null ? 0 : c1137370fau.hashCode())) * 31;
        C1137350fas c1137350fas = this.LIZJ;
        return iHashCode2 + (c1137350fas != null ? c1137350fas.hashCode() : 0);
    }

    public C1137290fam() {
        this(null, null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentivePlayTaskData(metaInfo=");
        sb.append(this.LIZ);
        sb.append(", activationRule=");
        sb.append(this.LIZIZ);
        sb.append(", taskConstructionInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1137290fam LIZ() {
        String str;
        String str2;
        List<String> list;
        List<String> list2;
        String str3;
        String str4;
        Object obj;
        Boolean bool;
        String str5;
        C1137390faw c1137390faw = this.LIZ;
        Map mutableMap = null;
        if (c1137390faw != null) {
            str = c1137390faw.LIZ;
            str2 = c1137390faw.LIZIZ;
        } else {
            str = null;
            str2 = null;
        }
        C1137390faw c1137390faw2 = new C1137390faw(str, str2);
        C1137370fau c1137370fau = this.LIZIZ;
        if (c1137370fau != null) {
            list = c1137370fau.LIZ;
            list2 = c1137370fau.LIZIZ;
        } else {
            list = null;
            list2 = null;
        }
        C1137370fau c1137370fau2 = new C1137370fau(list, list2);
        C1137350fas c1137350fas = this.LIZJ;
        if (c1137350fas != null) {
            str3 = c1137350fas.LIZ;
            str4 = c1137350fas.LIZIZ;
            obj = c1137350fas.LIZJ;
            bool = c1137350fas.LIZLLL;
            str5 = c1137350fas.LJ;
            Map<String, Object> map = c1137350fas.LJFF;
            if (map != null) {
                mutableMap = MapsKt__MapsKt.toMutableMap(map);
            }
        } else {
            str3 = null;
            str4 = null;
            obj = null;
            bool = null;
            str5 = null;
        }
        return new C1137290fam(c1137390faw2, c1137370fau2, new C1137350fas(str3, str4, obj, bool, str5, mutableMap));
    }

    public C1137290fam(C1137390faw c1137390faw, C1137370fau c1137370fau, C1137350fas c1137350fas) {
        this.LIZ = c1137390faw;
        this.LIZIZ = c1137370fau;
        this.LIZJ = c1137350fas;
    }
}
