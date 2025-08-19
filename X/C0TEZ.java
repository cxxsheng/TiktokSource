package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TEZ, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TEZ {
    public final AbstractC747590TEc LIZ;
    public final Integer LIZIZ;
    public final Float LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TEZ)) {
            return false;
        }
        C0TEZ c0tez = (C0TEZ) obj;
        return Intrinsics.areEqual(this.LIZ, c0tez.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0tez.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c0tez.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Float f = this.LIZJ;
        return iHashCode2 + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStyle(content=");
        sb.append(this.LIZ);
        sb.append(", textColor=");
        sb.append(this.LIZIZ);
        sb.append(", textSizeSp=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0TEZ(AbstractC747590TEc content, Integer num, int i) {
        num = (i & 2) != 0 ? null : num;
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = content;
        this.LIZIZ = num;
        this.LIZJ = null;
    }
}
