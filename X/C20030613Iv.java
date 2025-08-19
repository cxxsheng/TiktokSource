package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.xiaoyi.FACardType;
import com.ss.android.ugc.aweme.xiaoyi.FeatureType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.13Iv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20030613Iv {
    public final FACardType LIZ;
    public final FeatureType LIZIZ;
    public final String LIZJ;
    public final List<C0IU3> LIZLLL;
    public final JSONArray LJ;
    public int LJFF;
    public final String LJI;
    public final String LJII;

    public C20030613Iv() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20030613Iv)) {
            return false;
        }
        C20030613Iv c20030613Iv = (C20030613Iv) obj;
        return this.LIZ == c20030613Iv.LIZ && this.LIZIZ == c20030613Iv.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20030613Iv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20030613Iv.LIZLLL) && Intrinsics.areEqual(this.LJ, c20030613Iv.LJ) && this.LJFF == c20030613Iv.LJFF && Intrinsics.areEqual(this.LJI, c20030613Iv.LJI) && Intrinsics.areEqual(this.LJII, c20030613Iv.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        JSONArray jSONArray = this.LJ;
        int iHashCode2 = (((iHashCode + (jSONArray == null ? 0 : jSONArray.hashCode())) * 31) + this.LJFF) * 31;
        String str = this.LJI;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJII;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DonationDataSlice(cardType=");
        sb.append(this.LIZ);
        sb.append(", featureType=");
        sb.append(this.LIZIZ);
        sb.append(", donationTiming=");
        sb.append(this.LIZJ);
        sb.append(", timeLine=");
        sb.append(this.LIZLLL);
        sb.append(", payload=");
        sb.append(this.LJ);
        sb.append(", composeOrder=");
        sb.append(this.LJFF);
        sb.append(", extraInfo=");
        sb.append(this.LJI);
        sb.append(", hwDid=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20030613Iv(FACardType cardType, FeatureType featureType, String donationTiming, List timeLine, JSONArray jSONArray, String str, String str2, int i) {
        str = (i & 64) != 0 ? "" : str;
        str2 = (i & 128) != 0 ? GeckoXAdapter.INVALID_BUCKET_ID : str2;
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(featureType, "featureType");
        Intrinsics.checkNotNullParameter(donationTiming, "donationTiming");
        Intrinsics.checkNotNullParameter(timeLine, "timeLine");
        this.LIZ = cardType;
        this.LIZIZ = featureType;
        this.LIZJ = donationTiming;
        this.LIZLLL = timeLine;
        this.LJ = jSONArray;
        this.LJFF = 0;
        this.LJI = str;
        this.LJII = str2;
    }
}
