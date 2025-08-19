package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fW0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134330fW0 {

    @SerializedName("jump_schema")
    public String LIZ;

    @SerializedName("landing_type")
    public final String LIZIZ;

    @SerializedName("show_style")
    public final Integer LIZJ;

    @SerializedName("call_type")
    public final Integer LIZLLL;

    @SerializedName("must_login")
    public boolean LJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LJFF;
    public Map<String, String> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1134330fW0)) {
            return false;
        }
        C1134330fW0 c1134330fW0 = (C1134330fW0) obj;
        return Intrinsics.areEqual(this.LIZ, c1134330fW0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1134330fW0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1134330fW0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1134330fW0.LIZLLL) && this.LJ == c1134330fW0.LJ && Intrinsics.areEqual(this.LJFF, c1134330fW0.LJFF) && Intrinsics.areEqual(this.LJI, c1134330fW0.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, String> map = this.LJI;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1134330fW0() {
        this(null, null, null, null, false, null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickEvent(jumpSchema=");
        sb.append(this.LIZ);
        sb.append(", landingType=");
        sb.append(this.LIZIZ);
        sb.append(", showStyle=");
        sb.append(this.LIZJ);
        sb.append(", callType=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZJ(String str) {
        this.LIZ = str;
    }

    public C1134330fW0(String str, String str2, Integer num, Integer num2, boolean z, String str3, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = z;
        this.LJFF = str3;
        this.LJI = map;
    }
}
