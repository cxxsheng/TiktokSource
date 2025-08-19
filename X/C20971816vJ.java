package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16vJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20971816vJ {
    public final List<C20971516vG> LIZ;
    public final String LIZIZ;
    public final C170D LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20971816vJ)) {
            return false;
        }
        C20971816vJ c20971816vJ = (C20971816vJ) obj;
        return Intrinsics.areEqual(this.LIZ, c20971816vJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20971816vJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20971816vJ.LIZJ);
    }

    public final int hashCode() {
        List<C20971516vG> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C170D c170d = this.LIZJ;
        return iHashCode2 + (c170d != null ? c170d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiLayoutStatus(status=");
        sb.append(this.LIZ);
        sb.append(", seiRaw=");
        sb.append(this.LIZIZ);
        sb.append(", visibleLayoutStatus=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20971816vJ(List<C20971516vG> list, String str, C170D c170d) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = c170d;
    }
}
