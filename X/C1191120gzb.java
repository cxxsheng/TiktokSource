package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gzb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1191120gzb {
    public static final /* synthetic */ int LIZJ = 0;
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1191120gzb)) {
            return false;
        }
        C1191120gzb c1191120gzb = (C1191120gzb) obj;
        return Intrinsics.areEqual(this.LIZ, c1191120gzb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1191120gzb.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiSearchEventParams(enterFromSecond=");
        sb.append(this.LIZ);
        sb.append(", contentType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1191120gzb(String enterFromSecond, String str) {
        Intrinsics.checkNotNullParameter(enterFromSecond, "enterFromSecond");
        this.LIZ = enterFromSecond;
        this.LIZIZ = str;
    }
}
