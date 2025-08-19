package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iWA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249750iWA {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("value")
    public final String LIZ;

    @SerializedName("operation")
    public final String LIZIZ;

    @SerializedName("ignore_case")
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1249750iWA)) {
            return false;
        }
        C1249750iWA c1249750iWA = (C1249750iWA) obj;
        return Intrinsics.areEqual(this.LIZ, c1249750iWA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1249750iWA.LIZIZ) && this.LIZJ == c1249750iWA.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StringRule(value=");
        sb.append(this.LIZ);
        sb.append(", operation=");
        sb.append(this.LIZIZ);
        sb.append(", ignoreCase=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1249750iWA() {
        this(null, "equals", true);
    }

    public final boolean LIZ(String str) {
        String lowerCase = this.LIZ;
        if (lowerCase == null) {
            return false;
        }
        if (this.LIZJ) {
            lowerCase = lowerCase.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (this.LIZJ) {
            if (str != null) {
                str = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(str, "toLowerCase(...)");
            } else {
                str = null;
            }
        }
        return C1249740iW9.LIZ(lowerCase, str, this.LIZIZ);
    }

    public C1249750iWA(String str, String str2, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
    }
}
