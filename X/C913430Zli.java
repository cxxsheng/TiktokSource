package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zli, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913430Zli {
    public static final /* synthetic */ int LJIIJJI = 0;

    @SerializedName("feature_type")
    public int LIZ;

    @SerializedName("id")
    public int LIZIZ;

    @SerializedName("image_feature")
    public String LIZJ;

    @SerializedName("live_id")
    public int LIZLLL;

    @SerializedName("stream_id")
    public final long LJ;

    @SerializedName("room_id")
    public final long LJFF;

    @SerializedName("user_id")
    public final String LJI;

    @SerializedName("model_name")
    public final String LJII;

    @SerializedName("multi_feature_type")
    public final List<Integer> LJIIIIZZ;

    @SerializedName("business_feature")
    public final String LJIIIZ;

    @SerializedName("crypto_type")
    public int LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C913430Zli)) {
            return false;
        }
        C913430Zli c913430Zli = (C913430Zli) obj;
        return this.LIZ == c913430Zli.LIZ && this.LIZIZ == c913430Zli.LIZIZ && Intrinsics.areEqual(this.LIZJ, c913430Zli.LIZJ) && this.LIZLLL == c913430Zli.LIZLLL && this.LJ == c913430Zli.LJ && this.LJFF == c913430Zli.LJFF && Intrinsics.areEqual(this.LJI, c913430Zli.LJI) && Intrinsics.areEqual(this.LJII, c913430Zli.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c913430Zli.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c913430Zli.LJIIIZ) && this.LJIIJ == c913430Zli.LJIIJ;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31;
        long j = this.LJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJFF;
        int iHashCode2 = (((((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        String str = this.LJIIIZ;
        return ((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.LJIIJ;
    }

    public final String toString() {
        return "ImageFeatureRequest(type=" + this.LIZ + ", id=" + this.LIZIZ + ", imageFeature=" + this.LIZJ + ", liveId=" + this.LIZLLL + ", streamId=" + this.LJ + ", roomId=" + this.LJFF + ", userId=" + this.LJI + ", modelName=" + this.LJII + ", multiFeatureType=" + this.LJIIIIZZ + ", businessFeature=" + this.LJIIIZ + ", cryptoType=" + this.LJIIJ + ')';
    }

    public C913430Zli(int i, int i2, String imageFeature, int i3, long j, long j2, String userId, String modelName, List<Integer> multiFeatureType, String str, int i4) {
        Intrinsics.checkNotNullParameter(imageFeature, "imageFeature");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(multiFeatureType, "multiFeatureType");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = imageFeature;
        this.LIZLLL = i3;
        this.LJ = j;
        this.LJFF = j2;
        this.LJI = userId;
        this.LJII = modelName;
        this.LJIIIIZZ = multiFeatureType;
        this.LJIIIZ = str;
        this.LJIIJ = i4;
    }
}
