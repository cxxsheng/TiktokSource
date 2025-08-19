package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Sz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C889803Sz {

    @SerializedName("enable_feature_upload")
    public final int LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("feature_sequence_gid_length")
    public final int LIZJ;

    @SerializedName("second_sequence_gid_length")
    public final int LIZLLL;

    @SerializedName("content_key")
    public final String LJ;

    @SerializedName("feature_list")
    public final String[] LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C889803Sz)) {
            return false;
        }
        C889803Sz c889803Sz = (C889803Sz) obj;
        return this.LIZ == c889803Sz.LIZ && Intrinsics.areEqual(this.LIZIZ, c889803Sz.LIZIZ) && this.LIZJ == c889803Sz.LIZJ && this.LIZLLL == c889803Sz.LIZLLL && Intrinsics.areEqual(this.LJ, c889803Sz.LJ) && Intrinsics.areEqual(this.LJFF, c889803Sz.LJFF);
    }

    public final int hashCode() {
        return (((((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31) + Arrays.hashCode(this.LJFF);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentSecondarySequenceConfigData(enable=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", firstGroupLength=");
        sb.append(this.LIZJ);
        sb.append(", secondGroupLength=");
        sb.append(this.LIZLLL);
        sb.append(", contentKey=");
        sb.append(this.LJ);
        sb.append(", featureList=");
        sb.append(Arrays.toString(this.LJFF));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String[] LIZJ() {
        return this.LJFF;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public C889803Sz() {
        this(0, "feed_comment_sequence", 10, 5, "comment_list", new String[0]);
    }

    public C889803Sz(int i, String name, int i2, int i3, String contentKey, String[] featureList) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(contentKey, "contentKey");
        Intrinsics.checkNotNullParameter(featureList, "featureList");
        this.LIZ = i;
        this.LIZIZ = name;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = contentKey;
        this.LJFF = featureList;
    }
}
