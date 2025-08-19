package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IlK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480030IlK {

    @SerializedName("data_type")
    public final int LIZ;

    @SerializedName("value")
    public final String LIZIZ;

    @SerializedName("priority")
    public final Integer LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LIZLLL;

    @SerializedName("zone_id")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C480030IlK)) {
            return false;
        }
        C480030IlK c480030IlK = (C480030IlK) obj;
        return this.LIZ == c480030IlK.LIZ && Intrinsics.areEqual(this.LIZIZ, c480030IlK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c480030IlK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c480030IlK.LIZLLL) && Intrinsics.areEqual(this.LJ, c480030IlK.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RankItem(dataType=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(", priority=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(", zoneId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public C480030IlK(int i, String value, Integer num, String str, String str2) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = i;
        this.LIZIZ = value;
        this.LIZJ = num;
        this.LIZLLL = str;
        this.LJ = str2;
    }
}
