package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OSP, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OSP<T> {

    @SerializedName("service")
    public final String LIZ;
    public final String LIZIZ;
    public final T LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OSP)) {
            return false;
        }
        C0OSP c0osp = (C0OSP) obj;
        return Intrinsics.areEqual(this.LIZ, c0osp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0osp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0osp.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        T t2 = this.LIZJ;
        return iHashCode + (t2 != null ? t2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveAtomicAction(service=");
        sb.append(this.LIZ);
        sb.append(", action=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0OSP(String str, String action, T t2) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = str;
        this.LIZIZ = action;
        this.LIZJ = t2;
    }
}
