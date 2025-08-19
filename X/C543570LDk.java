package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LDk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C543570LDk {

    @SerializedName("is_show")
    public boolean LIZ;

    @SerializedName("popup")
    public C087T LIZIZ;

    @SerializedName("toast")
    public String LIZJ;

    @SerializedName("log_extra")
    public HashMap<String, String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C543570LDk)) {
            return false;
        }
        C543570LDk c543570LDk = (C543570LDk) obj;
        return this.LIZ == c543570LDk.LIZ && Intrinsics.areEqual(this.LIZIZ, c543570LDk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c543570LDk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c543570LDk.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C087T c087t = this.LIZIZ;
        int iHashCode = (i + (c087t == null ? 0 : c087t.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        HashMap<String, String> map = this.LIZLLL;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DoubleCheckData(isShow=");
        sb.append(this.LIZ);
        sb.append(", popup=");
        sb.append(this.LIZIZ);
        sb.append(", toast=");
        sb.append(this.LIZJ);
        sb.append(", logExtra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HashMap<String, String> LIZ() {
        return this.LIZLLL;
    }

    public final C087T LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C543570LDk() {
        this(true, null, null, null);
    }

    public C543570LDk(boolean z, C087T c087t, String str, HashMap<String, String> map) {
        this.LIZ = z;
        this.LIZIZ = c087t;
        this.LIZJ = str;
        this.LIZLLL = map;
    }
}
