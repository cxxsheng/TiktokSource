package X;

import com.bytedance.android.gamecp.common.setting.SettingKey;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.11SF, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11SF extends SettingKey<C11SG> {
    public static final C11SF LIZ = new C11SF();

    public C11SF() {
        super("live_gamecp_download_pause_page_config", "暂停弹窗配置", new C11SG(CollectionsKt__CollectionsKt.arrayListOf("promote_detail", "game_ad", "search", "comment_detail", "strategy_detail", "game_benefit_detail", "platform_benefit_detail", "floating_window", "quit_end", "recruit_page"), "https://apps.bytesfield.com/app/download?from_scene=dygame_pause_dialog"), new C11SG(CollectionsKt__CollectionsKt.arrayListOf("promote_detail", "game_ad", "search", "comment_detail", "strategy_detail", "game_benefit_detail", "platform_benefit_detail", "floating_window", "quit_end", "recruit_page"), "https://apps.bytesfield.com/app/download?from_scene=dygame_pause_dialog"));
    }
}
