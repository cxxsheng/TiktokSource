package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iWB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249760iWB {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("value")
    public final String LIZIZ;

    @SerializedName("operation")
    public final String LIZJ;

    @SerializedName("ignore_case")
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1249760iWB)) {
            return false;
        }
        C1249760iWB c1249760iWB = (C1249760iWB) obj;
        return Intrinsics.areEqual(this.LIZ, c1249760iWB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1249760iWB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1249760iWB.LIZJ) && this.LIZLLL == c1249760iWB.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryRule(key=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(", operation=");
        sb.append(this.LIZJ);
        sb.append(", ignoreCase=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1249760iWB() {
        this(null, null, "equals", true);
    }

    public final boolean LIZ(Map<String, String> queryMap) {
        String str;
        String lowerCase;
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        if (this.LIZIZ == null || (str = this.LIZ) == null) {
            return false;
        }
        String lowerCase2 = queryMap.get(str);
        if (this.LIZLLL) {
            lowerCase = this.LIZIZ.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = this.LIZIZ;
        }
        if (this.LIZLLL) {
            if (lowerCase2 != null) {
                lowerCase2 = lowerCase2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            } else {
                lowerCase2 = null;
            }
        }
        return C1249740iW9.LIZ(lowerCase, lowerCase2, this.LIZJ);
    }

    public C1249760iWB(String str, String str2, String str3, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = z;
    }
}
