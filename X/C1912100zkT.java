package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zkT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1912100zkT {
    public static final /* synthetic */ int LIZJ = 0;
    public final int LIZ;
    public final String LIZIZ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1912100zkT)) {
            return false;
        }
        C1912100zkT c1912100zkT = (C1912100zkT) obj;
        return this.LIZ == c1912100zkT.LIZ && Intrinsics.areEqual(this.LIZIZ, c1912100zkT.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoNodeOpResp(state=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1912100zkT(int i) {
        this.LIZ = i;
    }
}
