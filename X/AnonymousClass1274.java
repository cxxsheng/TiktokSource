package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: X.1274, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1274 {

    @SerializedName("enjoy_card_schema")
    public String LIZ;

    @SerializedName("enable_fallback_enjoy_card_request")
    public boolean LIZIZ;

    @SerializedName("ad_show_suc_delay_check_time")
    public long LIZJ;

    @SerializedName("ad_modal_icon_url")
    public String LIZLLL;

    @SerializedName("enable_benefit_page_lmm_protect")
    public boolean LJ;

    public AnonymousClass1274() {
        this(null, false, 0L, null, false, 31, null);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public AnonymousClass1274(String str, boolean z, long j, String str2, boolean z2) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = j;
        this.LIZLLL = str2;
        this.LJ = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AnonymousClass1274(String str, boolean z, long j, String str2, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i & 1) != 0 ? "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Finstant_play_douyin%2Fpages%2Funlimited_play_card%2Ftemplate.js&business_type%3Dgamecp_group&bdhm_bid=instant_play&enable_latch=1&mix_container_type=annie" : str;
        z = (i & 2) != 0 ? true : z;
        j = (i & 4) != 0 ? 1500L : j;
        if ((i & 8) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            String str3 = C19704211wL.LIZ;
            sb.append(C19704211wL.LIZIZ);
            sb.append("/obj/live-android/live_gmcp_xplay_ad_transparent_modal_icon.png");
            str2 = StringBuilderCache.release(sb);
        }
        this(str, z, j, str2, (i & 16) != 0 ? false : z2);
    }
}
