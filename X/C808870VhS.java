package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VhS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C808870VhS {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C808870VhS)) {
            return false;
        }
        C808870VhS c808870VhS = (C808870VhS) obj;
        return Intrinsics.areEqual(this.LIZ, c808870VhS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c808870VhS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c808870VhS.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c808870VhS.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SafeAccountItemGroup(groupID=");
        sb.append(this.LIZ);
        sb.append(", itemTags=");
        sb.append(this.LIZIZ);
        sb.append(", groupName=");
        sb.append(this.LIZJ);
        sb.append(", description=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C808870VhS() {
        this(null, null, null, null);
    }

    public C808870VhS(String str, List<String> list, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
