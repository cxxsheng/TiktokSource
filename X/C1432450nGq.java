package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nGq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1432450nGq {

    @SerializedName("LiveSearchTips")
    public final String LIZ;

    @SerializedName("LiveSearchRecommend")
    public final String LIZIZ;

    @SerializedName("LiveRecommendTips")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1432450nGq)) {
            return false;
        }
        C1432450nGq c1432450nGq = (C1432450nGq) obj;
        return Intrinsics.areEqual(this.LIZ, c1432450nGq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1432450nGq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1432450nGq.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerPanelExtraBean(liveSearchTips=");
        sb.append(this.LIZ);
        sb.append(", liveSearchRecommend=");
        sb.append(this.LIZIZ);
        sb.append(", liveRecommendTips=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1432450nGq() {
        this("", "", "");
    }

    public C1432450nGq(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
