package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.03Sx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C889603Sx {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("first_group_size")
    public int LIZJ;

    @SerializedName("second_group_size")
    public int LIZLLL;

    @SerializedName("content_key")
    public String LJ;

    @SerializedName("feature_list")
    public final String[] LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C889603Sx)) {
            return false;
        }
        C889603Sx c889603Sx = (C889603Sx) obj;
        return this.LIZ == c889603Sx.LIZ && Intrinsics.areEqual(this.LIZIZ, c889603Sx.LIZIZ) && this.LIZJ == c889603Sx.LIZJ && this.LIZLLL == c889603Sx.LIZLLL && Intrinsics.areEqual(this.LJ, c889603Sx.LJ) && Intrinsics.areEqual(this.LJFF, c889603Sx.LJFF);
    }

    public final int hashCode() {
        return (((((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31) + Arrays.hashCode(this.LJFF);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedSecondarySequenceConfigData(enable=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", firstGroupSize=");
        sb.append(this.LIZJ);
        sb.append(", secondGroupSize=");
        sb.append(this.LIZLLL);
        sb.append(", contentKey=");
        sb.append(this.LJ);
        sb.append(", featureList=");
        sb.append(Arrays.toString(this.LJFF));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C889603Sx() {
        this(0, "", 0, 0, "", new String[0]);
    }

    public final C889503Sw LIZ() {
        if (this.LIZ > 0 && !StringsKt__StringsKt.isBlank(this.LIZIZ) && this.LIZJ > 0 && this.LIZLLL > 0 && !StringsKt__StringsKt.isBlank(this.LJ) && this.LJFF.length != 0) {
            return new C889503Sw(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, ArraysKt___ArraysKt.toSet(this.LJFF), 32);
        }
        return null;
    }

    public C889603Sx(int i, String name, int i2, int i3, String contentKey, String[] featureList) {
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
