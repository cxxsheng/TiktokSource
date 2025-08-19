package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fVz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134320fVz {

    @SerializedName("capsule_type")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final C1134380fW5 LIZIZ;

    @SerializedName("sub_title")
    public final C1134380fW5 LIZJ;

    @SerializedName("click_event")
    public final C1134330fW0 LIZLLL;

    @SerializedName("margin_top")
    public Integer LJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJFF;

    @SerializedName("frequency_control")
    public final C1126140fIn LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1134320fVz)) {
            return false;
        }
        C1134320fVz c1134320fVz = (C1134320fVz) obj;
        return Intrinsics.areEqual(this.LIZ, c1134320fVz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1134320fVz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1134320fVz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1134320fVz.LIZLLL) && Intrinsics.areEqual(this.LJ, c1134320fVz.LJ) && Intrinsics.areEqual(this.LJFF, c1134320fVz.LJFF) && Intrinsics.areEqual(this.LJI, c1134320fVz.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1134380fW5 c1134380fW5 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1134380fW5 == null ? 0 : c1134380fW5.hashCode())) * 31;
        C1134380fW5 c1134380fW52 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1134380fW52 == null ? 0 : c1134380fW52.hashCode())) * 31;
        C1134330fW0 c1134330fW0 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1134330fW0 == null ? 0 : c1134330fW0.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1126140fIn c1126140fIn = this.LJI;
        return iHashCode6 + (c1126140fIn != null ? c1126140fIn.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final C1134330fW0 LIZIZ() {
        return this.LIZLLL;
    }

    public final C1126140fIn LIZJ() {
        return this.LJI;
    }

    public final Integer LIZLLL() {
        return this.LJ;
    }

    public final C1134380fW5 LJ() {
        return this.LIZJ;
    }

    public final C1134380fW5 LJFF() {
        return this.LIZIZ;
    }

    public C1134320fVz() {
        this(null, null, null, null, null, null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantCapsule(capsuleType=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZJ);
        sb.append(", clickEvent=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJI(Integer num) {
        this.LJ = num;
    }

    public C1134320fVz(String str, C1134380fW5 c1134380fW5, C1134380fW5 c1134380fW52, C1134330fW0 c1134330fW0, Integer num, String str2, C1126140fIn c1126140fIn) {
        this.LIZ = str;
        this.LIZIZ = c1134380fW5;
        this.LIZJ = c1134380fW52;
        this.LIZLLL = c1134330fW0;
        this.LJ = num;
        this.LJFF = str2;
        this.LJI = c1126140fIn;
    }
}
