package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XHP, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XHP {

    @SerializedName("business_id")
    public final String LIZ;

    @SerializedName("business_type")
    public final String LIZIZ;

    @SerializedName("is_dynamic")
    public final boolean LIZJ;

    @SerializedName("can_use_entry_anim")
    public final boolean LIZLLL;

    @SerializedName("data")
    public final Map<String, Object> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XHP)) {
            return false;
        }
        C0XHP c0xhp = (C0XHP) obj;
        return Intrinsics.areEqual(this.LIZ, c0xhp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xhp.LIZIZ) && this.LIZJ == c0xhp.LIZJ && this.LIZLLL == c0xhp.LIZLLL && Intrinsics.areEqual(this.LJ, c0xhp.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Map<String, Object> map = this.LJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemBean(businessId=");
        sb.append(this.LIZ);
        sb.append(", businessType=");
        sb.append(this.LIZIZ);
        sb.append(", isDynamic=");
        sb.append(this.LIZJ);
        sb.append(", canUseEntryAnim=");
        sb.append(this.LIZLLL);
        sb.append(", businessData=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public C0XHP() {
        this("", "", false, false, new LinkedHashMap());
    }

    public C0XHP(String str, String str2, boolean z, boolean z2, Map<String, Object> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = map;
    }
}
