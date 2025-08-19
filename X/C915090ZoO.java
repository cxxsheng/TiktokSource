package X;

import com.bytedance.android.livesdk.config.OtherwiseKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.ThenKt;

/* renamed from: X.0ZoO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915090ZoO extends SSettingKey<String> {
    public static final C915090ZoO LIZ = new C915090ZoO();

    /* JADX WARN: Illegal instructions before constructor call */
    public C915090ZoO() {
        Boolean bool = Boolean.FALSE;
        super("game_live_permissions_apply_url", "申请录屏直播和电脑直播权限页面", OtherwiseKt.otherwise(ThenKt.then(bool, "sslocal://webcast_webview?type=popup&gravity=bottom&height=311&hide_nav_bar=1&hide_status_bar=1&url=https%3A%2F%2Fwebcast.huoshan.com%2Ffalcon%2Fwebcast_huoshan%2Fpage%2Fapply_live_permission%2Findex.html"), OtherwiseKt.otherwise(ThenKt.then(bool, ""), OtherwiseKt.otherwise(ThenKt.then(bool, ""), "sslocal://webcast_webview?type=popup&gravity=bottom&height=311&hide_nav_bar=1&hide_status_bar=1&url=https%3A%2F%2Fwebcast.amemv.com%2Ffalcon%2Fwebcast_douyin%2Fpage%2Fapply_live_permission%2Findex.html"))), OtherwiseKt.otherwise(ThenKt.then(bool, "sslocal://webcast_webview?type=popup&gravity=bottom&height=311&hide_nav_bar=1&hide_status_bar=1&url=https%3A%2F%2Fwebcast.huoshan.com%2Ffalcon%2Fwebcast_huoshan%2Fpage%2Fapply_live_permission%2Findex.html"), OtherwiseKt.otherwise(ThenKt.then(bool, ""), OtherwiseKt.otherwise(ThenKt.then(bool, ""), "sslocal://webcast_webview?type=popup&gravity=bottom&height=311&hide_nav_bar=1&hide_status_bar=1&url=https%3A%2F%2Fwebcast.amemv.com%2Ffalcon%2Fwebcast_douyin%2Fpage%2Fapply_live_permission%2Findex.html"))), false);
    }
}
