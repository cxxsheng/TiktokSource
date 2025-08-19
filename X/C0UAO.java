package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UAO, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UAO {

    @SerializedName("category_name")
    public final String LIZ;

    @SerializedName("first_effect_show_count")
    public final int LIZIZ;

    @SerializedName("waiting_time")
    public final float LIZJ;

    @SerializedName("max_placeholder_count")
    public final int LIZLLL;

    @SerializedName("waiting_time_for_url")
    public final float LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UAO)) {
            return false;
        }
        C0UAO c0uao = (C0UAO) obj;
        return Intrinsics.areEqual(this.LIZ, c0uao.LIZ) && this.LIZIZ == c0uao.LIZIZ && Float.compare(this.LIZJ, c0uao.LIZJ) == 0 && this.LIZLLL == c0uao.LIZLLL && Float.compare(this.LJ, c0uao.LJ) == 0;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + this.LIZLLL) * 31) + Float.floatToIntBits(this.LJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditPageEffectRecommendConfig(categoryName=");
        sb.append(this.LIZ);
        sb.append(", firstShowEffectsCount=");
        sb.append(this.LIZIZ);
        sb.append(", globalWaitingTime=");
        sb.append(this.LIZJ);
        sb.append(", maxPlaceholderCount=");
        sb.append(this.LIZLLL);
        sb.append(", waitingTimeForUrl=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final float LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final float LJ() {
        return this.LJ;
    }

    public C0UAO() {
        this("editing_recommend", 4, 5.0f, 20, 2.0f);
    }

    public C0UAO(String str, int i, float f, int i2, float f2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = f;
        this.LIZLLL = i2;
        this.LJ = f2;
    }
}
