package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S0W, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S0W {
    public final List<C0S0Y> LIZ;
    public final C0S0X LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0S0W)) {
            return false;
        }
        C0S0W c0s0w = (C0S0W) obj;
        return Intrinsics.areEqual(this.LIZ, c0s0w.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0s0w.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C0S0X c0s0x = this.LIZIZ;
        return iHashCode + (c0s0x == null ? 0 : c0s0x.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DuxMultiStylePromptConfig(buttonList=");
        sb.append(this.LIZ);
        sb.append(", header=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0S0W(List<C0S0Y> buttonList, C0S0X c0s0x) {
        Intrinsics.checkNotNullParameter(buttonList, "buttonList");
        this.LIZ = buttonList;
        this.LIZIZ = c0s0x;
    }
}
