package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.data.NearbyLifeExp;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bPb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976600bPb implements InterfaceC975820bOL {

    @SerializedName("status_code")
    public final int a;

    @SerializedName("has_more")
    public final int b;

    @SerializedName("card_list")
    public final List<C976630bPe> c;

    @SerializedName("current_city")
    public final NearbyCities.CityBean d;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Extra e;

    @SerializedName("log_pb")
    public final LogPbBean f;

    @SerializedName("nearby_life_exp")
    public final NearbyLifeExp g;

    @SerializedName("server_latency")
    public final String h;

    @SerializedName("delivery_info")
    public final String i;

    @SerializedName("feed_debug_filter")
    public final String j;

    @SerializedName("feed_config")
    public final C976610bPc k;

    @SerializedName("control_info")
    public final C978060bRx l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, String> f2757m;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C976600bPb)) {
            return false;
        }
        C976600bPb c976600bPb = (C976600bPb) obj;
        return this.a == c976600bPb.a && this.b == c976600bPb.b && Intrinsics.areEqual(this.c, c976600bPb.c) && Intrinsics.areEqual(this.d, c976600bPb.d) && Intrinsics.areEqual(this.e, c976600bPb.e) && Intrinsics.areEqual(this.f, c976600bPb.f) && Intrinsics.areEqual(this.g, c976600bPb.g) && Intrinsics.areEqual(this.h, c976600bPb.h) && Intrinsics.areEqual(this.i, c976600bPb.i) && Intrinsics.areEqual(this.j, c976600bPb.j) && Intrinsics.areEqual(this.k, c976600bPb.k) && Intrinsics.areEqual(this.l, c976600bPb.l);
    }

    public final int hashCode() {
        int iHashCode = ((((this.a * 31) + this.b) * 31) + this.c.hashCode()) * 31;
        NearbyCities.CityBean cityBean = this.d;
        int iHashCode2 = (iHashCode + (cityBean == null ? 0 : cityBean.hashCode())) * 31;
        Extra extra = this.e;
        int iHashCode3 = (iHashCode2 + (extra == null ? 0 : extra.hashCode())) * 31;
        LogPbBean logPbBean = this.f;
        int iHashCode4 = (iHashCode3 + (logPbBean == null ? 0 : logPbBean.hashCode())) * 31;
        NearbyLifeExp nearbyLifeExp = this.g;
        int iHashCode5 = (iHashCode4 + (nearbyLifeExp == null ? 0 : nearbyLifeExp.hashCode())) * 31;
        String str = this.h;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.i;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C976610bPc c976610bPc = this.k;
        int iHashCode9 = (iHashCode8 + (c976610bPc == null ? 0 : c976610bPc.hashCode())) * 31;
        C978060bRx c978060bRx = this.l;
        return iHashCode9 + (c978060bRx != null ? c978060bRx.hashCode() : 0);
    }

    public final String toString() {
        return "NearbyGrouponResponse(statusCode=" + this.a + ", hasMore=" + this.b + ", cardList=" + this.c + ", currentCity=" + this.d + ", extra=" + this.e + ", logPb=" + this.f + ", nearbyLifeExp=" + this.g + ", serverLatency=" + this.h + ", deliveryInfo=" + this.i + ", feedDebugFilterText=" + this.j + ", feedConfig=" + this.k + ", feedControlInfo=" + this.l + ')';
    }

    public final List<C976630bPe> LIZ() {
        return this.c;
    }

    public final NearbyCities.CityBean LIZIZ() {
        return this.d;
    }

    public final String LIZJ() {
        return this.i;
    }

    public final Extra LIZLLL() {
        return this.e;
    }

    public final C976610bPc LJ() {
        return this.k;
    }

    public final C978060bRx LJFF() {
        return this.l;
    }

    public final String LJI() {
        return this.j;
    }

    public final int LJII() {
        return this.b;
    }

    public final LogPbBean LJIIIIZZ() {
        return this.f;
    }

    public final NearbyLifeExp LJIIIZ() {
        return this.g;
    }

    public final String LJIIJ() {
        return this.h;
    }

    public final int LJIIJJI() {
        return this.a;
    }

    public C976600bPb() {
        this(0, 0, new ArrayList(), null, null, null, null, null, null, null, null, null);
    }

    @Override // X.InterfaceC975820bOL
    public final void setParameters(Map<String, String> parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        ((HashMap) this.f2757m).clear();
        ((HashMap) this.f2757m).putAll(parameters);
    }

    public C976600bPb(int i, int i2, List<C976630bPe> cardList, NearbyCities.CityBean cityBean, Extra extra, LogPbBean logPbBean, NearbyLifeExp nearbyLifeExp, String str, String str2, String str3, C976610bPc c976610bPc, C978060bRx c978060bRx) {
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        this.a = i;
        this.b = i2;
        this.c = cardList;
        this.d = cityBean;
        this.e = extra;
        this.f = logPbBean;
        this.g = nearbyLifeExp;
        this.h = str;
        this.i = str2;
        this.j = str3;
        this.k = c976610bPc;
        this.l = c978060bRx;
        this.f2757m = new HashMap();
    }
}
