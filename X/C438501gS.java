package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01gS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C438501gS {

    @SerializedName("notice_type_feature_default_name")
    public final String LIZ;

    @SerializedName("notice_config_list")
    public final List<C438401gR> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C438501gS)) {
            return false;
        }
        C438501gS c438501gS = (C438501gS) obj;
        return Intrinsics.areEqual(this.LIZ, c438501gS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c438501gS.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C438401gR> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeatureTypeConfig(defaultFeatureType=");
        sb.append(this.LIZ);
        sb.append(", noticeFeatureConfigList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<C438401gR> LIZIZ() {
        return this.LIZIZ;
    }

    public C438501gS() {
        this("other", CollectionsKt__CollectionsKt.emptyList());
    }

    public C438501gS(String str, List<C438401gR> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
