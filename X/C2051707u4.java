package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07u4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2051707u4 {

    @SerializedName("setting_page_subtitle")
    public final String LIZ;

    @SerializedName("about_douyin_subtitle")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2051707u4)) {
            return false;
        }
        C2051707u4 c2051707u4 = (C2051707u4) obj;
        return Intrinsics.areEqual(this.LIZ, c2051707u4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2051707u4.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VersionUpdateRedDotUI(settingSubTitle=");
        sb.append(this.LIZ);
        sb.append(", aboutDouyinSubTitle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C2051707u4() {
        this(null, null);
    }

    public C2051707u4(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
