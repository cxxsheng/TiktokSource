package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319710CYk {

    @SerializedName("enable_photo_search")
    public final int LIZ;

    @SerializedName("bubble_content_text")
    public final String LIZIZ;

    @SerializedName("bubble_jump_text")
    public final String LIZJ;

    @SerializedName("entrance_whitelist")
    public final Set<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319710CYk)) {
            return false;
        }
        C319710CYk c319710CYk = (C319710CYk) obj;
        return this.LIZ == c319710CYk.LIZ && Intrinsics.areEqual(this.LIZIZ, c319710CYk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c319710CYk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c319710CYk.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Set<String> set = this.LIZLLL;
        return iHashCode2 + (set != null ? set.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommodityPhotoGuideSettingsData(enableGoodsScanSearch=");
        sb.append(this.LIZ);
        sb.append(", bubbleContentText=");
        sb.append(this.LIZIZ);
        sb.append(", bubbleJumpText=");
        sb.append(this.LIZJ);
        sb.append(", entranceWhitelist=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    public C319710CYk() {
        this(0, null, null, null);
    }

    public C319710CYk(int i, String str, String str2, Set<String> set) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = set;
    }
}
