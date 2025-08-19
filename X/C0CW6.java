package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CW6, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CW6 {

    @SerializedName("v")
    public final String LIZ;

    @SerializedName("h")
    public final Map<String, String> LIZIZ;

    @SerializedName("d")
    public final Map<String, String> LIZJ;

    @SerializedName("hf")
    public final C0CW5 LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CW6)) {
            return false;
        }
        C0CW6 c0cw6 = (C0CW6) obj;
        return Intrinsics.areEqual(this.LIZ, c0cw6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cw6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cw6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0cw6.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        C0CW5 c0cw5 = this.LIZLLL;
        return iHashCode3 + (c0cw5 != null ? c0cw5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicEventProguard(version=");
        sb.append(this.LIZ);
        sb.append(", hashDict=");
        sb.append(this.LIZIZ);
        sb.append(", paramDict=");
        sb.append(this.LIZJ);
        sb.append(", proguardResult=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LIZJ;
    }

    public final C0CW5 LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C0CW6() {
        this(null, null, null, null);
    }

    public C0CW6(String str, Map<String, String> map, Map<String, String> map2, C0CW5 c0cw5) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = map2;
        this.LIZLLL = c0cw5;
    }
}
