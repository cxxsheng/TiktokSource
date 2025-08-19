package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.1202, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1202 {

    @SerializedName("exit_guide_schema")
    public String LIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AnonymousClass1202() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Finstant_play_douyin%2Fpages%2Fexit_guide%2Ftemplate.js%3FinitialProps%3D%255B%2522setting%253Alive_gmcp_cg_exit_dialog_strategy_config%2522%255D&business_type%3Dgamecp_group&bdhm_bid=instant_play&enable_latch=1&settings_keys=gcp_xplay_download_refactor&enable_font_scale=1&mix_container_type=annie&font_scale=");
        sb.append(HostProxy.getHostService().getHostAppService().getFontScale());
        this(StringBuilderCache.release(sb));
    }

    public AnonymousClass1202(String str) {
        this.LIZ = str;
    }
}
