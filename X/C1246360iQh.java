package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iQh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246360iQh {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String[] LJ;
    public final int LJFF;
    public final boolean LJI;
    public final List<String> LJII;
    public final String LJIIIIZZ;

    public C1246360iQh() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SensitiveApiConfig(id=");
        sb.append(this.LIZ);
        sb.append(", abstractOfApi=");
        sb.append(this.LIZIZ);
        sb.append(", resourceName=");
        sb.append(this.LIZJ);
        sb.append(", resourceId=");
        sb.append(this.LIZLLL);
        sb.append(", permissions=");
        sb.append(Arrays.toString(this.LJ));
        sb.append(", permissionMode=");
        sb.append(this.LJFF);
        sb.append(", isCustomApi=");
        sb.append(this.LJI);
        sb.append(", dataTypes=");
        sb.append(this.LJII);
        sb.append(", invokeType=");
        sb.append(this.LJIIIIZZ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int i;
        int iHashCode = ((((((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + Arrays.hashCode(this.LJ)) * 31) + this.LJFF) * 31;
        if (this.LJI) {
            i = 1231;
        } else {
            i = 1237;
        }
        return ((iHashCode + i) * 31) + this.LJII.hashCode();
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1246360iQh.class, cls)) {
            return false;
        }
        if (obj != null) {
            C1246360iQh c1246360iQh = (C1246360iQh) obj;
            if (this.LIZ == c1246360iQh.LIZ && !(!Intrinsics.areEqual(this.LIZIZ, c1246360iQh.LIZIZ)) && !(!Intrinsics.areEqual(this.LIZJ, c1246360iQh.LIZJ)) && !(!Intrinsics.areEqual(this.LIZLLL, c1246360iQh.LIZLLL)) && Arrays.equals(this.LJ, c1246360iQh.LJ) && this.LJFF == c1246360iQh.LJFF && this.LJI == c1246360iQh.LJI && !(!Intrinsics.areEqual(this.LJII, c1246360iQh.LJII))) {
                return true;
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.sdk.config.SensitiveApiConfig");
    }

    public C1246360iQh(int i, String str, String str2, String str3, String[] strArr, int i2, List list, String str4, int i3) {
        str = (i3 & 2) != 0 ? "" : str;
        str2 = (i3 & 4) != 0 ? "" : str2;
        str3 = (i3 & 8) != 0 ? "" : str3;
        strArr = (i3 & 16) != 0 ? new String[0] : strArr;
        i2 = (i3 & 32) != 0 ? 0 : i2;
        list = (i3 & 128) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list;
        str4 = (i3 & 256) != 0 ? "before" : str4;
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = strArr;
        this.LJFF = i2;
        this.LJI = false;
        this.LJII = list;
        this.LJIIIIZZ = str4;
    }
}
