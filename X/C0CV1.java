package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CV1, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CV1 {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0CV1) && Intrinsics.areEqual(this.LIZ, ((C0CV1) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchoolDailyReadEvent(schoolId=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CV1() {
        this(null);
    }

    public C0CV1(String str) {
        this.LIZ = str;
    }
}
