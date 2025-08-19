package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lvideo.EntWebcastInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aVQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941770aVQ {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("base_info")
    public final C941760aVP LIZIZ;

    @SerializedName("webcast_info")
    public final EntWebcastInfo LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C941770aVQ)) {
            return false;
        }
        C941770aVQ c941770aVQ = (C941770aVQ) obj;
        return Intrinsics.areEqual(this.LIZ, c941770aVQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c941770aVQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c941770aVQ.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C941760aVP c941760aVP = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c941760aVP == null ? 0 : c941760aVP.hashCode())) * 31;
        EntWebcastInfo entWebcastInfo = this.LIZJ;
        return iHashCode2 + (entWebcastInfo != null ? entWebcastInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveBannerInfo(id=");
        sb.append(this.LIZ);
        sb.append(", baseInfo=");
        sb.append(this.LIZIZ);
        sb.append(", webcastInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C941760aVP LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final EntWebcastInfo LIZJ() {
        return this.LIZJ;
    }

    public C941770aVQ() {
        this(null, null, null);
    }

    public C941770aVQ(String str, C941760aVP c941760aVP, EntWebcastInfo entWebcastInfo) {
        this.LIZ = str;
        this.LIZIZ = c941760aVP;
        this.LIZJ = entWebcastInfo;
    }
}
