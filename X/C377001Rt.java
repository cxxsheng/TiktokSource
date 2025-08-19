package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Rt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C377001Rt<T> {
    public final String LIZ;
    public final int LIZIZ;
    public final T LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C377001Rt)) {
            return false;
        }
        C377001Rt c377001Rt = (C377001Rt) obj;
        return Intrinsics.areEqual(this.LIZ, c377001Rt.LIZ) && this.LIZIZ == c377001Rt.LIZIZ && Intrinsics.areEqual(this.LIZJ, c377001Rt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c377001Rt.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        T t2 = this.LIZJ;
        return ((iHashCode + (t2 == null ? 0 : t2.hashCode())) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupInfo(name=");
        sb.append(this.LIZ);
        sb.append(", ratio=");
        sb.append(this.LIZIZ);
        sb.append(", value=");
        sb.append(this.LIZJ);
        sb.append(", vid=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C377001Rt(int i, Object obj, String name, String vid) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(vid, "vid");
        this.LIZ = name;
        this.LIZIZ = i;
        this.LIZJ = obj;
        this.LIZLLL = vid;
    }
}
