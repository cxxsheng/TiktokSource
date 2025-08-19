package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yL6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857930yL6 extends C1708580uSD {
    public final boolean b;
    public final C20541515Ji c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1857930yL6)) {
            return false;
        }
        C1857930yL6 c1857930yL6 = (C1857930yL6) obj;
        return this.b == c1857930yL6.b && Intrinsics.areEqual(this.c, c1857930yL6.c);
    }

    public final int hashCode() {
        int i = (this.b ? 1231 : 1237) * 31;
        C20541515Ji c20541515Ji = this.c;
        return i + (c20541515Ji == null ? 0 : c20541515Ji.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkyEyeBarState(show=");
        sb.append(this.b);
        sb.append(", configInfo=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1708580uSD
    public final boolean LIZ() {
        return this.b;
    }

    public C1857930yL6() {
        this(false, null);
    }

    public C1857930yL6(boolean z, C20541515Ji c20541515Ji) {
        super(z);
        this.b = z;
        this.c = c20541515Ji;
    }
}
