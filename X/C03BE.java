package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03BE, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03BE {

    @SerializedName("aweme_id")
    public final String LIZ;

    @SerializedName("label")
    public final AnonymousClass0324 LIZIZ;

    @SerializedName("guide_btn")
    public final AnonymousClass0325 LIZJ;

    @SerializedName("cloud_features")
    public AwemeStatistics LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C03BE)) {
            return false;
        }
        C03BE c03be = (C03BE) obj;
        return Intrinsics.areEqual(this.LIZ, c03be.LIZ) && Intrinsics.areEqual(this.LIZIZ, c03be.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c03be.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c03be.LIZLLL) && Intrinsics.areEqual(this.LJ, c03be.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        AnonymousClass0324 anonymousClass0324 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (anonymousClass0324 == null ? 0 : anonymousClass0324.hashCode())) * 31;
        AnonymousClass0325 anonymousClass0325 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (anonymousClass0325 == null ? 0 : anonymousClass0325.hashCode())) * 31;
        AwemeStatistics awemeStatistics = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (awemeStatistics == null ? 0 : awemeStatistics.hashCode())) * 31;
        Map<String, String> map = this.LJ;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeResq(awemeId=");
        sb.append(this.LIZ);
        sb.append(", guideLabel=");
        sb.append(this.LIZIZ);
        sb.append(", guideButton=");
        sb.append(this.LIZJ);
        sb.append(", cloudFeatures=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C03BE() {
        this(null, null, null, null, null);
    }

    public C03BE(String str, AnonymousClass0324 anonymousClass0324, AnonymousClass0325 anonymousClass0325, AwemeStatistics awemeStatistics, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = anonymousClass0324;
        this.LIZJ = anonymousClass0325;
        this.LIZLLL = awemeStatistics;
        this.LJ = map;
    }
}
