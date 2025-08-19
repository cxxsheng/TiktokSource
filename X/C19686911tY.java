package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.11tY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19686911tY {

    @SerializedName("enable_preload")
    public boolean LIZ = true;

    @SerializedName("enable_cache")
    public boolean LIZIZ = true;

    @SerializedName("xplay_function_panel_schema")
    public String LIZJ;

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C19686911tY() {
        String strRelease;
        if (C19662011pX.LIZ()) {
            strRelease = "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Finstant_play_douyin%2Fpages%2Fxplay_function_panel%2Ftemplate.js%3Fbusiness_type%3Dgamecp_group&bdhm_bid=instant_play&enable_latch=1&xplay_background_color=%23161616fa&xplay_container_height=376&xplay_container_width=454&xplay_container_radius=12&settings_keys=gcp_xplay_download_refactor&mix_container_type=annie";
        } else {
            float fontScale = HostProxy.getHostService().getHostAppService().getFontScale();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Finstant_play_douyin%2Fpages%2Fxplay_function_panel%2Ftemplate.js%3Fbusiness_type%3Dgamecp_group&bdhm_bid=instant_play&enable_latch=1&xplay_background_color=%23161616fa&xplay_container_height=483&xplay_container_width=454&xplay_container_radius=12&settings_keys=gcp_xplay_download_refactor&enable_font_scale=1&mix_container_type=annie&font_scale=");
            sb.append(fontScale);
            strRelease = StringBuilderCache.release(sb);
        }
        this.LIZJ = strRelease;
    }
}
