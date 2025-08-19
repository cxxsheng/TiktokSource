package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lw1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563100Lw1 {
    public String LIZ;
    public boolean LIZIZ;

    public C563100Lw1() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C563100Lw1)) {
            return false;
        }
        C563100Lw1 c563100Lw1 = (C563100Lw1) obj;
        return Intrinsics.areEqual(this.LIZ, c563100Lw1.LIZ) && this.LIZIZ == c563100Lw1.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoteConfigResult(config=");
        sb.append(this.LIZ);
        sb.append(", needUpdate=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C563100Lw1(int i) {
        this(null, true);
    }

    public C563100Lw1(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
