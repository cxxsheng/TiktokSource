package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01gR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C438401gR {

    @SerializedName("notice_type_feature_name")
    public final String LIZ;

    @SerializedName("notice_type_list")
    public final List<Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C438401gR)) {
            return false;
        }
        C438401gR c438401gR = (C438401gR) obj;
        return Intrinsics.areEqual(this.LIZ, c438401gR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c438401gR.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Integer> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeatureTypeConfigMeta(featureType=");
        sb.append(this.LIZ);
        sb.append(", noticeTypeList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZIZ;
    }

    public C438401gR() {
        this("", CollectionsKt__CollectionsKt.emptyList());
    }

    public C438401gR(String str, List<Integer> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
