package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UZv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778720UZv {

    @SerializedName("vv_type")
    public final String LIZ;

    @SerializedName("speed_rate")
    public final Float LIZIZ;

    @SerializedName("speed_rates")
    public final List<Float> LIZJ;

    @SerializedName("not_disturb_interval")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C778720UZv)) {
            return false;
        }
        C778720UZv c778720UZv = (C778720UZv) obj;
        return Intrinsics.areEqual(this.LIZ, c778720UZv.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c778720UZv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c778720UZv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c778720UZv.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Float f = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        List<Float> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final Integer LIZ() {
        return this.LIZLLL;
    }

    public final Float LIZIZ() {
        return this.LIZIZ;
    }

    public final List<Float> LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C778720UZv() {
        this(null, null, null, null);
    }

    public final String toString() {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedVVStyleConfig(vvType=");
        sb.append(this.LIZ);
        sb.append(", speedRate=");
        sb.append(this.LIZIZ);
        sb.append(", speedRates=");
        List<Float> list = this.LIZJ;
        if (list != null) {
            string = list.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", interval is ");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C778720UZv(String str, Float f, List<Float> list, Integer num) {
        this.LIZ = str;
        this.LIZIZ = f;
        this.LIZJ = list;
        this.LIZLLL = num;
    }
}
