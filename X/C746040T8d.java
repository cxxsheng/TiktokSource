package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T8d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C746040T8d {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C746040T8d)) {
            return false;
        }
        C746040T8d c746040T8d = (C746040T8d) obj;
        return Intrinsics.areEqual(this.LIZ, c746040T8d.LIZ) && Intrinsics.areEqual(this.LIZIZ, c746040T8d.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c746040T8d.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupIdCheckerModel(fromGroupId=");
        sb.append(this.LIZ);
        sb.append(", groupId=");
        sb.append(this.LIZIZ);
        sb.append(", lastGroupId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C746040T8d() {
        this(null, null, null);
    }

    public C746040T8d(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
