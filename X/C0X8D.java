package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X8D, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X8D {

    @SerializedName(Scene.SCENE_SERVICE)
    public final long LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    @SerializedName("suffix_text")
    public final String LIZJ;

    @SerializedName("logo")
    public final String LIZLLL;

    @SerializedName("use_dy_logo")
    public final boolean LJ;

    @SerializedName("link_action")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0X8D)) {
            return false;
        }
        C0X8D c0x8d = (C0X8D) obj;
        return this.LIZ == c0x8d.LIZ && Intrinsics.areEqual(this.LIZIZ, c0x8d.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0x8d.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0x8d.LIZLLL) && this.LJ == c0x8d.LJ && Intrinsics.areEqual(this.LJFF, c0x8d.LJFF);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str4 = this.LJFF;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideContent(scene=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", suffixText=");
        sb.append(this.LIZJ);
        sb.append(", logo=");
        sb.append(this.LIZLLL);
        sb.append(", useDouyinLogo=");
        sb.append(this.LJ);
        sb.append(", link=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public C0X8D() {
        this(0L, null, null, null, true, null);
    }

    public C0X8D(long j, String str, String str2, String str3, boolean z, String str4) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = z;
        this.LJFF = str4;
    }
}
