package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fLe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127910fLe {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1127910fLe)) {
            return false;
        }
        C1127910fLe c1127910fLe = (C1127910fLe) obj;
        return this.LIZ == c1127910fLe.LIZ && Intrinsics.areEqual(this.LIZIZ, c1127910fLe.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1127910fLe.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveRoomInfo(playing=");
        sb.append(this.LIZ);
        sb.append(", id=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1127910fLe(boolean z, String str, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = type;
    }
}
