package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EPf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C368280EPf {

    @SerializedName("half_screen_popup_title")
    public final String LIZ;

    @SerializedName("half_screen_sub_module_info")
    public final List<C964570b6C> LIZIZ;

    @SerializedName("personal_homepage_mask_show")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C368280EPf)) {
            return false;
        }
        C368280EPf c368280EPf = (C368280EPf) obj;
        return Intrinsics.areEqual(this.LIZ, c368280EPf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c368280EPf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c368280EPf.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C964570b6C> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HalfScreenPopupInfo(halfScreenPopupTitle=");
        sb.append(this.LIZ);
        sb.append(", halfScreenSubMoudule=");
        sb.append(this.LIZIZ);
        sb.append(", maskShowMobInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<C964570b6C> LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C368280EPf() {
        this(null, null, null);
    }

    public C368280EPf(String str, List<C964570b6C> list, String str2) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = str2;
    }
}
