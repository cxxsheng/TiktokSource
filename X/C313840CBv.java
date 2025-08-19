package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CBv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C313840CBv {
    public final C0CCV LIZ;
    public final List<Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C313840CBv)) {
            return false;
        }
        C313840CBv c313840CBv = (C313840CBv) obj;
        return Intrinsics.areEqual(this.LIZ, c313840CBv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c313840CBv.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<Integer> list = this.LIZIZ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateLinkWindowLayoutConfigInfo(switchType=");
        sb.append(this.LIZ);
        sb.append(", playModes=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C313840CBv(C0CCI switchType, List list) {
        Intrinsics.checkNotNullParameter(switchType, "switchType");
        this.LIZ = switchType;
        this.LIZIZ = list;
    }
}
