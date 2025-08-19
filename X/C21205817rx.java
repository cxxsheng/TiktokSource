package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.17rx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21205817rx extends SSettingKey<C21205917ry> {
    public static final C21205817rx LIZ = new C21205817rx();

    public C21205817rx() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_bg_game_dialog.png");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb2.append("/obj/live-android/ttlive_wgameinvite_dialog_top_bg_lottery.png");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("https://");
        sb3.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb3.append("/obj/live-android/wgame_invite_loading.webp");
        C21205917ry c21205917ry = new C21205917ry(strRelease, strRelease2, StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("https://");
        sb4.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb4.append("/obj/live-android/ttlive_bg_game_dialog.png");
        String strRelease3 = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("https://");
        sb5.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb5.append("/obj/live-android/ttlive_wgameinvite_dialog_top_bg_lottery.png");
        String strRelease4 = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("https://");
        sb6.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb6.append("/obj/live-android/wgame_invite_loading.webp");
        super("live_interact_game_config", "互动小游戏的一些动态配置(背景图等)", c21205917ry, new C21205917ry(strRelease3, strRelease4, StringBuilderCache.release(sb6)));
    }
}
