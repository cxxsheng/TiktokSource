package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pbn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522320pbn {
    public boolean LIZ;
    public String[] LIZIZ;
    public boolean LIZJ;
    public String[] LIZLLL;
    public Map<String, Integer> LJ;

    public C1522320pbn() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1522320pbn)) {
            return false;
        }
        C1522320pbn c1522320pbn = (C1522320pbn) obj;
        return this.LIZ == c1522320pbn.LIZ && Intrinsics.areEqual(this.LIZIZ, c1522320pbn.LIZIZ) && this.LIZJ == c1522320pbn.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1522320pbn.LIZLLL) && Intrinsics.areEqual(this.LJ, c1522320pbn.LJ);
    }

    public final int hashCode() {
        return ((((((((this.LIZ ? 1231 : 1237) * 31) + Arrays.hashCode(this.LIZIZ)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + Arrays.hashCode(this.LIZLLL)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JSBAuthMethodAuthTypeSetting(enableWebForcePrivate=");
        sb.append(this.LIZ);
        sb.append(", webPublicMethod=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", enableLynxForcePrivate=");
        sb.append(this.LIZJ);
        sb.append(", lynxPublicMethod=");
        sb.append(Arrays.toString(this.LIZLLL));
        sb.append(", commonSecureMethod=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1522320pbn(Object obj) {
        Map<String, Integer> commonSecureMethod = MapsKt__MapsKt.emptyMap();
        Intrinsics.checkNotNullParameter(commonSecureMethod, "commonSecureMethod");
        this.LIZ = false;
        this.LIZIZ = new String[0];
        this.LIZJ = true;
        this.LIZLLL = new String[0];
        this.LJ = commonSecureMethod;
    }
}
