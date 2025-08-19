package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.user.engagement.service.model.DonationTiming;
import com.bytedance.user.engagement.service.model.DonationType;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hzb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463400Hzb {

    @SerializedName("feature_name")
    public final String LIZ;

    @SerializedName("message_data")
    public final List<C463430Hze> LIZIZ;

    @SerializedName("donation_type")
    public final DonationType LIZJ;

    @SerializedName("donation_timing")
    public final DonationTiming LIZLLL;

    @SerializedName("suggestion_version")
    public final String LJ;

    @SerializedName("client_feature_info")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C463400Hzb)) {
            return false;
        }
        C463400Hzb c463400Hzb = (C463400Hzb) obj;
        return Intrinsics.areEqual(this.LIZ, c463400Hzb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c463400Hzb.LIZIZ) && this.LIZJ == c463400Hzb.LIZJ && this.LIZLLL == c463400Hzb.LIZLLL && Intrinsics.areEqual(this.LJ, c463400Hzb.LJ) && Intrinsics.areEqual(this.LJFF, c463400Hzb.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<C463430Hze> list = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        DonationTiming donationTiming = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (donationTiming == null ? 0 : donationTiming.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageBodyRequest(featureName=");
        sb.append(this.LIZ);
        sb.append(", msgIdList=");
        sb.append(this.LIZIZ);
        sb.append(", donationType=");
        sb.append(this.LIZJ);
        sb.append(", donateTiming=");
        sb.append(this.LIZLLL);
        sb.append(", suggestionVersion=");
        sb.append((Object) this.LJ);
        sb.append(", clientFeatureInfo=");
        sb.append((Object) this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final DonationTiming LIZIZ() {
        return this.LIZLLL;
    }

    public final DonationType LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final List<C463430Hze> LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public C463400Hzb(String featureName, List<C463430Hze> list, DonationType donationType, DonationTiming donationTiming, String str, String str2) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(donationType, "donationType");
        this.LIZ = featureName;
        this.LIZIZ = list;
        this.LIZJ = donationType;
        this.LIZLLL = donationTiming;
        this.LJ = str;
        this.LJFF = str2;
    }
}
