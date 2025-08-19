package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eu6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C383550Eu6 {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("layout_type")
    public final int LIZIZ;

    @SerializedName("layout_ratio")
    public final Float LIZJ;

    @SerializedName("retry_count")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C383550Eu6)) {
            return false;
        }
        C383550Eu6 c383550Eu6 = (C383550Eu6) obj;
        return Intrinsics.areEqual(this.LIZ, c383550Eu6.LIZ) && this.LIZIZ == c383550Eu6.LIZIZ && Intrinsics.areEqual((Object) this.LIZJ, (Object) c383550Eu6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c383550Eu6.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        Float f = this.LIZJ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rule(name=");
        sb.append(this.LIZ);
        sb.append(", layoutType=");
        sb.append(this.LIZIZ);
        sb.append(", layoutRatio=");
        sb.append(this.LIZJ);
        sb.append(", retryCount=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZLLL;
    }

    public C383550Eu6() {
        this(null, 0, null, null);
    }

    public C383550Eu6(String str, int i, Float f, Integer num) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = f;
        this.LIZLLL = num;
    }
}
