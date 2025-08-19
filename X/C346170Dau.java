package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dau, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346170Dau {

    @SerializedName("imageUrl")
    public final List<String> LIZ;

    @SerializedName("bizTag")
    public final String LIZIZ;

    @SerializedName("sceneTag")
    public final String LIZJ;

    @SerializedName("priority")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C346170Dau)) {
            return false;
        }
        C346170Dau c346170Dau = (C346170Dau) obj;
        return Intrinsics.areEqual(this.LIZ, c346170Dau.LIZ) && Intrinsics.areEqual(this.LIZIZ, c346170Dau.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c346170Dau.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c346170Dau.LIZLLL);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadImageConfig(imageUrl=");
        sb.append(this.LIZ);
        sb.append(", bizTag=");
        sb.append(this.LIZIZ);
        sb.append(", sceneTag=");
        sb.append(this.LIZJ);
        sb.append(", priority=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C346170Dau() {
        this(null, null, null, null);
    }

    public C346170Dau(List<String> list, String str, String str2, String str3) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
