package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.11yb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19718211yb {

    @SerializedName("schema")
    public String LIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public C19718211yb() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Finstant_play_douyin%2Fpages%2Fgame_announce_dialog%2Ftemplate.js%3FinitialProps%3D%255B%2522setting%253Alive_gmcp_cg_exit_dialog_strategy_config%2522%255D&business_type%3Dgamecp_group&bdhm_bid=instant_play&enable_latch=1&enable_font_scale=1&mix_container_type=annie&font_scale=");
        sb.append(HostProxy.getHostService().getHostAppService().getFontScale());
        this.LIZ = StringBuilderCache.release(sb);
    }
}
