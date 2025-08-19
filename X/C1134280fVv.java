package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fVv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134280fVv {

    @SerializedName("pendant_capsule")
    public final C1134320fVz LIZ;

    @SerializedName("background")
    public final C1134270fVu LIZIZ;

    @SerializedName("biz_type")
    public final String LIZJ;

    @SerializedName("priority")
    public final Integer LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJ;

    @SerializedName("log_extra")
    public final Map<String, String> LJFF;

    @SerializedName("interrupt_capsule")
    public C1134320fVz LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1134280fVv)) {
            return false;
        }
        C1134280fVv c1134280fVv = (C1134280fVv) obj;
        return Intrinsics.areEqual(this.LIZ, c1134280fVv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1134280fVv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1134280fVv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1134280fVv.LIZLLL) && Intrinsics.areEqual(this.LJ, c1134280fVv.LJ) && Intrinsics.areEqual(this.LJFF, c1134280fVv.LJFF) && Intrinsics.areEqual(this.LJI, c1134280fVv.LJI);
    }

    public final int hashCode() {
        C1134320fVz c1134320fVz = this.LIZ;
        int iHashCode = (c1134320fVz == null ? 0 : c1134320fVz.hashCode()) * 31;
        C1134270fVu c1134270fVu = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1134270fVu == null ? 0 : c1134270fVu.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.LJFF;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        C1134320fVz c1134320fVz2 = this.LJI;
        return iHashCode6 + (c1134320fVz2 != null ? c1134320fVz2.hashCode() : 0);
    }

    public final C1134270fVu LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final C1134320fVz LIZJ() {
        return this.LJI;
    }

    public final C1134320fVz LIZLLL() {
        return this.LIZ;
    }

    public C1134280fVv() {
        this(null, null, null, null, null, null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantBottomArea(pendantCapsule=");
        sb.append(this.LIZ);
        sb.append(", background=");
        sb.append(this.LIZIZ);
        sb.append(", bizType=");
        sb.append(this.LIZJ);
        sb.append(", priority=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(", logExtra=");
        sb.append(this.LJFF);
        sb.append(", interruptCapsule=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJ(C1134320fVz c1134320fVz) {
        this.LJI = c1134320fVz;
    }

    public C1134280fVv(C1134320fVz c1134320fVz, C1134270fVu c1134270fVu, String str, Integer num, String str2, Map<String, String> map, C1134320fVz c1134320fVz2) {
        this.LIZ = c1134320fVz;
        this.LIZIZ = c1134270fVu;
        this.LIZJ = str;
        this.LIZLLL = num;
        this.LJ = str2;
        this.LJFF = map;
        this.LJI = c1134320fVz2;
    }
}
