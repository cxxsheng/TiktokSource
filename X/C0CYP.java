package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYP, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CYP {
    public final String LIZ;
    public final int LIZIZ;
    public final Map<String, String> LIZJ;

    public C0CYP(String widgetCode, int i, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(widgetCode, "widgetCode");
        this.LIZ = widgetCode;
        this.LIZIZ = i;
        this.LIZJ = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CYP)) {
            return false;
        }
        C0CYP c0cyp = (C0CYP) obj;
        return Intrinsics.areEqual(this.LIZ, c0cyp.LIZ) && this.LIZIZ == c0cyp.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0cyp.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        Map<String, String> map = this.LIZJ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeedlingCardAction(widgetCode=");
        sb.append(this.LIZ);
        sb.append(", action=");
        sb.append(this.LIZIZ);
        sb.append(", param=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
