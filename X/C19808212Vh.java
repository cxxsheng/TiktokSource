package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Vh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19808212Vh {
    public String LIZ;
    public String LIZIZ;
    public int LIZJ;

    public C19808212Vh() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19808212Vh)) {
            return false;
        }
        C19808212Vh c19808212Vh = (C19808212Vh) obj;
        return Intrinsics.areEqual(this.LIZ, c19808212Vh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19808212Vh.LIZIZ) && this.LIZJ == c19808212Vh.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WeChatParamModel(tag=");
        sb.append(this.LIZ);
        sb.append(", refer=");
        sb.append(this.LIZIZ);
        sb.append(", clickFrom=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19808212Vh(int i) {
        this.LIZ = "draw_ad";
        this.LIZIZ = null;
        this.LIZJ = 0;
    }
}
