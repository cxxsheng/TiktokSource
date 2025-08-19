package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* renamed from: X.0Zuj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC919020Zuj {
    public static final SettingKey<AnonymousClass0257> LIZ;

    static {
        final ArrayList arrayList = new ArrayList();
        final String str = "live_safe_domain_list";
        new SettingKey<T>(str, arrayList) { // from class: X.0Zuh
            @Override // com.bytedance.android.live.core.setting.SettingKey
            public final T getValue() {
                String name = getName();
                Type type = getType();
                T defaultValue = getDefaultValue();
                Gson gson = C937190aO2.LIZ;
                return (T) C937180aO1.LJ(name, type, defaultValue, false);
            }
        };
        new SettingKey("hotsoon_safe_host_list", new ArrayList());
        new SettingKey("force_js_permission", -1);
        new SettingKey("allow_html_video", Boolean.TRUE);
        new SettingKey("wap_load_time_limit_wifi", -1L);
        new SettingKey("wap_load_time_limit_mobile", -1L);
        new SettingKey("webview_destroy_mode", -1);
        final String str2 = "js_actlog_url";
        final String str3 = "";
        new SettingKey<T>(str2, str3) { // from class: X.0Zuh
            @Override // com.bytedance.android.live.core.setting.SettingKey
            public final T getValue() {
                String name = getName();
                Type type = getType();
                T defaultValue = getDefaultValue();
                Gson gson = C937190aO2.LIZ;
                return (T) C937180aO1.LJ(name, type, defaultValue, false);
            }
        };
        new SettingKey("enable_webview_debugging", Boolean.FALSE, "webview debug");
        new SettingKey("advert_cooperation_url", "https://www.chengzijianzhan.com/tetris/page/1614465171474436/");
        LIZ = new SettingKey<>("live_webview_download_config", new AnonymousClass0257());
    }
}
