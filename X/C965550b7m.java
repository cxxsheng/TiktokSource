package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b7m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965550b7m {

    @SerializedName("report_url")
    public final String LIZ;

    @SerializedName("un_ban_url")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965550b7m)) {
            return false;
        }
        C965550b7m c965550b7m = (C965550b7m) obj;
        return Intrinsics.areEqual(this.LIZ, c965550b7m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965550b7m.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonFEUrlModel(reportUrl=");
        sb.append(this.LIZ);
        sb.append(", unBanUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C965550b7m() {
        this("https://api.amemv.com/falcon/douyin_falcon/report/", "https://api.amemv.com/falcon/douyin/user_banned_appeal/?hide_nav_bar=1&appeal_type=6&enter_from=ban_dialog_level2or3");
    }

    public C965550b7m(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
