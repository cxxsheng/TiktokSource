package com.bytedance.android.gamecp.business.monitor;

import com.bytedance.android.gamecp.common.setting.SettingKey;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class GameDetailFmpConfig {
    public static final List<String> LIZ;
    public static final Lazy LIZIZ;
    public static final List<String> LIZJ;
    public static final List<String> LIZLLL;

    public static boolean LIZ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Boolean) value).booleanValue();
    }

    static {
        List<String> listEmptyList;
        List<String> value;
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"tab_navi", "lynx_tab", "title_bar_info", "title_score_info", "two_action_button", "col", "nav_bar_v3", "row", "title_beta_test_button", "title_download_button", "title_miniplay_button", "title_reserve_button", "security_info", "tab_col_list_v3", "row_title_bar", "release_game_button", "col_game_intro_v3"});
        LIZ = listListOf;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(10));
        if (LIZ() && (value = new SettingKey<List<String>>() { // from class: X.0FqA
            {
                new ArrayList();
                new ArrayList();
            }
        }.getValue()) != null) {
            listListOf = value;
        }
        LIZJ = listListOf;
        if (!LIZ() || (listEmptyList = new SettingKey<List<String>>() { // from class: X.0Fpr
            {
                new ArrayList();
                new ArrayList();
            }
        }.getValue()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        LIZLLL = listEmptyList;
    }
}
