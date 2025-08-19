package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YOR, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YOR {

    @SerializedName("ad_data")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public final C400020FfZ LIZ;

    @SerializedName("ad_card_list")
    public final List<String> LIZIZ;

    @SerializedName("card_top_title")
    public final String LIZJ;

    @SerializedName("ad_style_type")
    public Integer LIZLLL;

    @SerializedName("ad_item")
    public Aweme LJ;

    @SerializedName("brand_live_appointment_img_data")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public final AwemeRawAd LJFF;

    @SerializedName("ad_items")
    public final List<Aweme> LJI;

    @SerializedName("ad_user")
    public User LJII;

    @SerializedName("challenges")
    public List<? extends Challenge> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0YOR)) {
            return false;
        }
        C0YOR c0yor = (C0YOR) obj;
        return Intrinsics.areEqual(this.LIZ, c0yor.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0yor.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0yor.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0yor.LIZLLL) && Intrinsics.areEqual(this.LJ, c0yor.LJ) && Intrinsics.areEqual(this.LJFF, c0yor.LJFF) && Intrinsics.areEqual(this.LJI, c0yor.LJI) && Intrinsics.areEqual(this.LJII, c0yor.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0yor.LJIIIIZZ);
    }

    public final int hashCode() {
        C400020FfZ c400020FfZ = this.LIZ;
        int iHashCode = (c400020FfZ == null ? 0 : c400020FfZ.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Aweme aweme = this.LJ;
        int iHashCode5 = (iHashCode4 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        AwemeRawAd awemeRawAd = this.LJFF;
        int iHashCode6 = (iHashCode5 + (awemeRawAd == null ? 0 : awemeRawAd.hashCode())) * 31;
        List<Aweme> list2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        User user = this.LJII;
        int iHashCode8 = (iHashCode7 + (user == null ? 0 : user.hashCode())) * 31;
        List<? extends Challenge> list3 = this.LJIIIIZZ;
        return iHashCode8 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAdModule(adItem=");
        sb.append(this.LIZ);
        sb.append(", adItemGroup=");
        sb.append(this.LIZIZ);
        sb.append(", topTitle=");
        sb.append(this.LIZJ);
        sb.append(", adStyleType=");
        sb.append(this.LIZLLL);
        sb.append(", aweme=");
        sb.append(this.LJ);
        sb.append(", brandLiveAppointmentImgData=");
        sb.append(this.LJFF);
        sb.append(", awemeList=");
        sb.append(this.LJI);
        sb.append(", adUser=");
        sb.append(this.LJII);
        sb.append(", challenges=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C400020FfZ LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final Aweme LIZLLL() {
        return this.LJ;
    }

    public final List<Aweme> LJ() {
        return this.LJI;
    }

    public final AwemeRawAd LJFF() {
        return this.LJFF;
    }

    public final List<Challenge> LJI() {
        return this.LJIIIIZZ;
    }

    public C0YOR() {
        this(null, null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0YOR(C400020FfZ c400020FfZ, List<String> list, String str, Integer num, Aweme aweme, AwemeRawAd awemeRawAd, List<? extends Aweme> list2, User user, List<? extends Challenge> list3) {
        this.LIZ = c400020FfZ;
        this.LIZIZ = list;
        this.LIZJ = str;
        this.LIZLLL = num;
        this.LJ = aweme;
        this.LJFF = awemeRawAd;
        this.LJI = list2;
        this.LJII = user;
        this.LJIIIIZZ = list3;
    }
}
