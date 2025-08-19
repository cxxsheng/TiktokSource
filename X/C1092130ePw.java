package X;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.experiment.DouPlusFeedConfig;

@SettingsKey("douplus_feed_enterprise")
/* renamed from: X.0ePw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092130ePw {

    @Group("默认开启")
    public static final DouPlusFeedConfig LIZ;

    static {
        DouPlusFeedConfig douPlusFeedConfig = new DouPlusFeedConfig(null, null, null);
        douPlusFeedConfig.setUrl("https://douplus-fe.amemv.com/falcon/douyin_falcon/dou_plus/professional-diversion?douplus_medium=share_panel&_pia_=1");
        douPlusFeedConfig.setSchemaParams("loader_name=forest&enable_preload=main&streaming_load=1&delay_preload=1&disable_bounces=1&append_common_params=1&bdhm_bid=fe_create&bdhm_pid=professional-diversion&loading_bgcolor=ffffff&should_full_screen=1&status_bar_color=ffffff&container_bg_color=ffffff&append_global_props=safeArea,isLogin&status_font_mode=dark");
        douPlusFeedConfig.setContainer("webview");
        LIZ = douPlusFeedConfig;
    }
}
