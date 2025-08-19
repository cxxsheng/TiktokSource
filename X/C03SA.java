package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03SA, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03SA {

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String LIZ;

    @SerializedName("params")
    public final String[] LIZIZ;

    @SerializedName("custom_types")
    public final Map<String, String> LIZJ;

    @SerializedName("feature_list")
    public final String[] LIZLLL;

    @SerializedName("media_type")
    public final String LJ;

    @SerializedName("str_joiner")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C03SA)) {
            return false;
        }
        C03SA c03sa = (C03SA) obj;
        return Intrinsics.areEqual(this.LIZ, c03sa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c03sa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c03sa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c03sa.LIZLLL) && Intrinsics.areEqual(this.LJ, c03sa.LJ) && Intrinsics.areEqual(this.LJFF, c03sa.LJFF);
    }

    public final int hashCode() {
        return (((((((((this.LIZ.hashCode() * 31) + Arrays.hashCode(this.LIZIZ)) * 31) + this.LIZJ.hashCode()) * 31) + Arrays.hashCode(this.LIZLLL)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleFeatureUploadConfigData(path=");
        sb.append(this.LIZ);
        sb.append(", params=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", customTypes=");
        sb.append(this.LIZJ);
        sb.append(", featureList=");
        sb.append(Arrays.toString(this.LIZLLL));
        sb.append(", mediaType=");
        sb.append(this.LJ);
        sb.append(", strJoiner=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZJ;
    }

    public final String[] LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String[] LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public C03SA() {
        this("", new String[0], new LinkedHashMap(), new String[0], "application/json; charset=utf-8", "&");
    }

    public C03SA(String path, String[] params, Map<String, String> customTypes, String[] featureList, String mediaType, String strJoiner) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(customTypes, "customTypes");
        Intrinsics.checkNotNullParameter(featureList, "featureList");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(strJoiner, "strJoiner");
        this.LIZ = path;
        this.LIZIZ = params;
        this.LIZJ = customTypes;
        this.LIZLLL = featureList;
        this.LJ = mediaType;
        this.LJFF = strJoiner;
    }
}
