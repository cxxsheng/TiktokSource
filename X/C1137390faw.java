package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0faw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137390faw {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1137390faw)) {
            return false;
        }
        C1137390faw c1137390faw = (C1137390faw) obj;
        return Intrinsics.areEqual(this.LIZ, c1137390faw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1137390faw.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public C1137390faw() {
        this(null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MetaInfo(token=");
        sb.append(this.LIZ);
        sb.append(", taskId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1137390faw(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
