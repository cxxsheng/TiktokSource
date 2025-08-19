package X;

import java.util.Collection;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iIX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241300iIX {
    public final String LIZ;
    public Map<String, C1241300iIX> LIZIZ;
    public C01XH LIZJ;
    public boolean LIZLLL;

    public C1241300iIX() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1241300iIX)) {
            return false;
        }
        C1241300iIX c1241300iIX = (C1241300iIX) obj;
        return Intrinsics.areEqual(this.LIZ, c1241300iIX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1241300iIX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1241300iIX.LIZJ) && this.LIZLLL == c1241300iIX.LIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Map<String, C1241300iIX> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map != null ? map.hashCode() : 0)) * 31;
        C01XH c01xh = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c01xh != null ? c01xh.hashCode() : 0)) * 31;
        boolean z = this.LIZLLL;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode3 + i;
    }

    public final String toString() {
        Collection<C1241300iIX> collectionValues;
        boolean z;
        Map<String, C1241300iIX> map = this.LIZIZ;
        if (map != null) {
            collectionValues = map.values();
        } else {
            collectionValues = null;
        }
        StringBuilder sb = new StringBuilder();
        if (collectionValues != null && !collectionValues.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        Object obj = "";
        if (z) {
            sb.append("");
        } else {
            for (C1241300iIX c1241300iIX : collectionValues) {
                sb.append(c1241300iIX);
                if (CollectionsKt___CollectionsKt.indexOf(collectionValues, c1241300iIX) < collectionValues.size() - 1) {
                    sb.append(", ");
                }
            }
        }
        StringBuilder sb2 = new StringBuilder("TreeNode(name='");
        sb2.append(this.LIZ);
        sb2.append("', children=[");
        sb2.append((Object) sb);
        sb2.append("], value=");
        Object obj2 = this.LIZJ;
        if (obj2 != null) {
            obj = obj2;
        }
        sb2.append(obj);
        sb2.append(')');
        return sb2.toString();
    }

    public C1241300iIX(String str) {
        this.LIZ = str;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = false;
    }
}
