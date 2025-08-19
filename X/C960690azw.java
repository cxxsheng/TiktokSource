package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0azw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960690azw {

    @SerializedName(Scene.SCENE_SERVICE)
    public final Integer LIZ;

    @SerializedName("aweme_id")
    public final String LIZIZ;

    @SerializedName("city_code")
    public final String LIZJ;

    @SerializedName("display_scene")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C960690azw)) {
            return false;
        }
        C960690azw c960690azw = (C960690azw) obj;
        return Intrinsics.areEqual(this.LIZ, c960690azw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c960690azw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c960690azw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c960690azw.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportCardReqBody(scene=");
        sb.append(this.LIZ);
        sb.append(", awemeId=");
        sb.append(this.LIZIZ);
        sb.append(", cityCode=");
        sb.append(this.LIZJ);
        sb.append(", displayScene=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C960690azw() {
        this(0, null, null, 0);
    }

    public C960690azw(Integer num, String str, String str2, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = num2;
    }
}
