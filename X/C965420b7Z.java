package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b7Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965420b7Z {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Map<String, String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965420b7Z)) {
            return false;
        }
        C965420b7Z c965420b7Z = (C965420b7Z) obj;
        return Intrinsics.areEqual(this.LIZ, c965420b7Z.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965420b7Z.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c965420b7Z.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c965420b7Z.LIZLLL) && Intrinsics.areEqual(this.LJ, c965420b7Z.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.LJ;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(oldHost=");
        sb.append(this.LIZ);
        sb.append(", tmpHost=");
        sb.append(this.LIZIZ);
        sb.append(", newHost=");
        sb.append(this.LIZJ);
        sb.append(", popupHost=");
        sb.append(this.LIZLLL);
        sb.append(", appendParams=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C965420b7Z(String oldHost, String str, String newHost, String str2, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(oldHost, "oldHost");
        Intrinsics.checkNotNullParameter(newHost, "newHost");
        this.LIZ = oldHost;
        this.LIZIZ = str;
        this.LIZJ = newHost;
        this.LIZLLL = str2;
        this.LJ = map;
    }
}
