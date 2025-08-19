package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.01ji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C458701ji extends SSettingKey<List<? extends String>> {
    public static final C458701ji LIZ = new C458701ji();

    public C458701ji() {
        super("live_inner_feed_enable_pull_refresh", "直播间支持下拉刷新入口配置", new ArrayList(), new ArrayList());
    }
}
