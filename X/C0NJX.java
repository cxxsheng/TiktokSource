package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0NJX, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NJX {

    @SerializedName("lynx_config")
    public String LIZ;

    @SerializedName("lynx_data")
    public String LIZIZ;

    @SerializedName("lynx_ssr")
    public C0NJV LIZJ;

    @SerializedName("lynx_item_type")
    public Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NJX)) {
            return false;
        }
        C0NJX c0njx = (C0NJX) obj;
        return Intrinsics.areEqual(this.LIZ, c0njx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0njx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0njx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0njx.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C0NJV c0njv = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c0njv == null ? 0 : c0njv.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowLynxItemDTO(lynxConfig=");
        sb.append(this.LIZ);
        sb.append(", lynxData=");
        sb.append(this.LIZIZ);
        sb.append(", lynxSsr=");
        sb.append(this.LIZJ);
        sb.append(", lynxItemType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final C0NJV LIZLLL() {
        return this.LIZJ;
    }

    public C0NJX() {
        this(null, null, null, null);
    }

    public final boolean LJ() {
        if (this.LIZ == null || !(!StringsKt__StringsKt.isBlank(r0))) {
            return false;
        }
        return true;
    }

    public C0NJX(String str, String str2, C0NJV c0njv, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c0njv;
        this.LIZLLL = num;
    }
}
