package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0asu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956330asu {
    public String LIZ;
    public String LIZIZ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C956330asu() {
        String str = null;
        this(str, str, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C956330asu)) {
            return false;
        }
        C956330asu c956330asu = (C956330asu) obj;
        return Intrinsics.areEqual(this.LIZ, c956330asu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c956330asu.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateDataSource(content=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C956330asu(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }

    public /* synthetic */ C956330asu(String str, String str2, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }
}
