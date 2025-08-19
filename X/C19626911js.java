package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11js, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19626911js {

    @SerializedName("text_color")
    public final String LIZ;

    @SerializedName("background_color")
    public final String LIZIZ;

    @SerializedName("icon_url")
    public final String LIZJ;

    @SerializedName("half_style")
    public final C1902550zV4 LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19626911js)) {
            return false;
        }
        C19626911js c19626911js = (C19626911js) obj;
        return Intrinsics.areEqual(this.LIZ, c19626911js.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19626911js.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19626911js.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19626911js.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C1902550zV4 c1902550zV4 = this.LIZLLL;
        return iHashCode3 + (c1902550zV4 != null ? c1902550zV4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LaunchBtnStyle(textColor=");
        sb.append(this.LIZ);
        sb.append(", backGroundColor=");
        sb.append(this.LIZIZ);
        sb.append(", iconUrl=");
        sb.append(this.LIZJ);
        sb.append(", halfStyle=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final C1902550zV4 LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C19626911js() {
        this(null, null, null, null);
    }

    public C19626911js(String str, String str2, String str3, C1902550zV4 c1902550zV4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = c1902550zV4;
    }
}
