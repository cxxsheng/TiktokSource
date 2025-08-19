package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.124C, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C124C {

    @SerializedName("url")
    public String LIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public C124C() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://webcast_lynxview?url=");
        sb.append("https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Finstant_play_douyin%2Fpages%2Fcloud_map_play_end_page%2Ftemplate.js");
        sb.append("?business_type=gamecp_group&gravity=bottom&type=popup&height=800&horizontal_width=800&lynx_thread=2&window_floating=0&enable_lynx_bg=1&pull_down_indicator_not_show=1&abandon_coordinate=0&mix_container_type=annie&route_params=%7B%22previous_module%22%3A%5B%5D%2C%22previous_module_attr%22%3A%5B%5D%2C%22previous_page_attr%22%3A%7B%7D%2C%22previous_page%22%3A%22live_detail%22%7D");
        this.LIZ = StringBuilderCache.release(sb);
    }
}
