package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.03Sc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C887503Sc {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("max_length")
    public final int LIZJ;

    @SerializedName("main_key")
    public final String LIZLLL;

    @SerializedName("feature_list")
    public final String[] LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C887503Sc)) {
            return false;
        }
        C887503Sc c887503Sc = (C887503Sc) obj;
        return this.LIZ == c887503Sc.LIZ && Intrinsics.areEqual(this.LIZIZ, c887503Sc.LIZIZ) && this.LIZJ == c887503Sc.LIZJ && Intrinsics.areEqual(this.LIZLLL, c887503Sc.LIZLLL) && Intrinsics.areEqual(this.LJ, c887503Sc.LJ);
    }

    public final int hashCode() {
        return (((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + Arrays.hashCode(this.LJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultipleFeedSequenceConfigData(enable=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", maxLength=");
        sb.append(this.LIZJ);
        sb.append(", mainKey=");
        sb.append(this.LIZLLL);
        sb.append(", featureList=");
        sb.append(Arrays.toString(this.LJ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C887503Sc() {
        this(0, "", 0, "", new String[0]);
    }

    public final C888403Sl LIZ() {
        int i;
        if (this.LIZ > 0 && !StringsKt__StringsKt.isBlank(this.LIZIZ) && !StringsKt__StringsKt.isBlank(this.LIZLLL) && (i = this.LIZJ) > 0) {
            String[] strArr = this.LJ;
            if (strArr.length != 0) {
                return new C888403Sl(this.LIZIZ, i, this.LIZLLL, ArraysKt___ArraysKt.toSet(strArr), 16);
            }
            return null;
        }
        return null;
    }

    public C887503Sc(int i, String name, int i2, String mainKey, String[] featureList) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(mainKey, "mainKey");
        Intrinsics.checkNotNullParameter(featureList, "featureList");
        this.LIZ = i;
        this.LIZIZ = name;
        this.LIZJ = i2;
        this.LIZLLL = mainKey;
        this.LJ = featureList;
    }
}
