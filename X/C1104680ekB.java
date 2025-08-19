package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ekB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104680ekB {

    @SerializedName("biz_type")
    public int LIZ;

    @SerializedName("func_type")
    public int LIZIZ;

    @SerializedName("batch_id")
    public final String LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C1104680ekB() {
        int i = 0;
        this(i, i, null, 0 == true ? 1 : 0, 15, 0 == true ? 1 : 0);
    }

    public final void LJ() {
        this.LIZ = 1;
    }

    public final void LJFF() {
        this.LIZIZ = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104680ekB)) {
            return false;
        }
        C1104680ekB c1104680ekB = (C1104680ekB) obj;
        return this.LIZ == c1104680ekB.LIZ && this.LIZIZ == c1104680ekB.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1104680ekB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1104680ekB.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportInfo(bizType=");
        sb.append(this.LIZ);
        sb.append(", funcType=");
        sb.append(this.LIZIZ);
        sb.append(", batchId=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C1104680ekB(int i, int i2, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }

    public /* synthetic */ C1104680ekB(int i, int i2, String str, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? null : str, (i3 & 8) != 0 ? "" : str2);
    }
}
