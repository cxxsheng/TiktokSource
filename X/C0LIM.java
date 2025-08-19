package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.openplatform.settings.OpenConfigAuthBean;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("openplatform_auth_config")
/* renamed from: X.0LIM, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LIM {

    @Group(isDefault = true, value = "默认配置")
    public static final OpenConfigAuthBean LIZ = new OpenConfigAuthBean(1, 168, 1, 0, 1, null, null, 2, 1, "aweme://lynxview/?surl=https%3A%2F%2Flf-normal-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fopen%2Fability%2Fauthorize%2Fdouyin_auth_lynx%2Fpages%2Findex%2Ftemplate.js&channel=douyin_auth_lynx&bundle=pages/index/template.js&accessKey=5fb33cde3ebff01c8433ddc22aac0816&hide_nav_bar=true&block_back_press=1&loader_name=forest&enable_preload=main&enable_prefetch=1&enable_code_cache=1&bdhm_bid=douyin_open_lynx_auth&bdhm_pid=index_v1", new String[]{"sdk", "jsb", "native", "scan", "schema", "template", "native_landscape"}, new String[]{"half", "full"}, 1, 1, 1, CollectionsKt__CollectionsKt.mutableListOf("snssdk1128", "snssdk2329", "sslocal", "snssdk8663"), 1, 0, 0, 0, 0, null, 1, 1, 1);

    public static OpenConfigAuthBean LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        OpenConfigAuthBean openConfigAuthBean = LIZ;
        OpenConfigAuthBean openConfigAuthBean2 = (OpenConfigAuthBean) settingsManager.getValueSafely("openplatform_auth_config", OpenConfigAuthBean.class, openConfigAuthBean);
        if (openConfigAuthBean2 != null) {
            return openConfigAuthBean2;
        }
        return openConfigAuthBean;
    }
}
