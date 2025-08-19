package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fTw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133050fTw {

    @SerializedName("biz_type")
    public final String LIZ;

    @SerializedName("lottie_resource")
    public C1135700fYD LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public C1134380fW5 LIZJ;

    @SerializedName("sub_title")
    public final C1134380fW5 LIZLLL;

    @SerializedName("frequency_control")
    public final C1126140fIn LJ;

    @SerializedName("animate_key")
    public final String LJFF;

    @SerializedName("offset")
    public final Float LJI;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJII;

    public final void LIZJ() {
        this.LIZIZ = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1133050fTw)) {
            return false;
        }
        C1133050fTw c1133050fTw = (C1133050fTw) obj;
        return Intrinsics.areEqual(this.LIZ, c1133050fTw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1133050fTw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1133050fTw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1133050fTw.LIZLLL) && Intrinsics.areEqual(this.LJ, c1133050fTw.LJ) && Intrinsics.areEqual(this.LJFF, c1133050fTw.LJFF) && Intrinsics.areEqual((Object) this.LJI, (Object) c1133050fTw.LJI) && Intrinsics.areEqual(this.LJII, c1133050fTw.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1135700fYD c1135700fYD = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1135700fYD == null ? 0 : c1135700fYD.hashCode())) * 31;
        C1134380fW5 c1134380fW5 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1134380fW5 == null ? 0 : c1134380fW5.hashCode())) * 31;
        C1134380fW5 c1134380fW52 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1134380fW52 == null ? 0 : c1134380fW52.hashCode())) * 31;
        C1126140fIn c1126140fIn = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1126140fIn == null ? 0 : c1126140fIn.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.LJI;
        int iHashCode7 = (iHashCode6 + (f == null ? 0 : f.hashCode())) * 31;
        String str3 = this.LJII;
        return iHashCode7 + (str3 != null ? str3.hashCode() : 0);
    }

    public final C1135700fYD LIZ() {
        return this.LIZIZ;
    }

    public final C1134380fW5 LIZIZ() {
        return this.LIZJ;
    }

    public C1133050fTw() {
        this(null, null, null, null, null, null, null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantAnimate(bizType=");
        sb.append(this.LIZ);
        sb.append(", lottieResource=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", subTitle=");
        sb.append(this.LIZLLL);
        sb.append(", frequencyControl=");
        sb.append(this.LJ);
        sb.append(", animateKey=");
        sb.append(this.LJFF);
        sb.append(", offset=");
        sb.append(this.LJI);
        sb.append(", extra=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1133050fTw(String str, C1135700fYD c1135700fYD, C1134380fW5 c1134380fW5, C1134380fW5 c1134380fW52, C1126140fIn c1126140fIn, String str2, Float f, String str3) {
        this.LIZ = str;
        this.LIZIZ = c1135700fYD;
        this.LIZJ = c1134380fW5;
        this.LIZLLL = c1134380fW52;
        this.LJ = c1126140fIn;
        this.LJFF = str2;
        this.LJI = f;
        this.LJII = str3;
    }
}
