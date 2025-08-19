package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zzt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1921660zzt {

    @SerializedName("single_title")
    public final String LIZ;

    @SerializedName("double_title")
    public final String LIZIZ;

    @SerializedName("enter_animation_duration")
    public final Float LIZJ;

    @SerializedName("exit_animation_duration")
    public final Float LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1921660zzt)) {
            return false;
        }
        C1921660zzt c1921660zzt = (C1921660zzt) obj;
        return Intrinsics.areEqual(this.LIZ, c1921660zzt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1921660zzt.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c1921660zzt.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c1921660zzt.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LIZLLL;
        return iHashCode3 + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VerticalLayoutConfig(singleTitle=");
        sb.append(this.LIZ);
        sb.append(", doubleTitle=");
        sb.append(this.LIZIZ);
        sb.append(", enterAnimationDuration=");
        sb.append(this.LIZJ);
        sb.append(", exitAnimationDuration=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Float LIZIZ() {
        return this.LIZJ;
    }

    public final Float LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C1921660zzt() {
        this("去「双列」探索更多", "去「单列」探索更多", Float.valueOf(0.0f), Float.valueOf(0.0f));
    }

    public C1921660zzt(String str, String str2, Float f, Float f2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = f;
        this.LIZLLL = f2;
    }
}
