package com.bytedance.android.livesdk.config;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes8.dex */
public final class MULTI_LINK_BASE_COMMON_WINDOW_UI_LAYOUT_SUPPORT_LIST extends SSettingKey<List<? extends String>> {
    public static final MULTI_LINK_BASE_COMMON_WINDOW_UI_LAYOUT_SUPPORT_LIST INSTANCE = new MULTI_LINK_BASE_COMMON_WINDOW_UI_LAYOUT_SUPPORT_LIST();

    public MULTI_LINK_BASE_COMMON_WINDOW_UI_LAYOUT_SUPPORT_LIST() {
        super("multi_link_base_common_window_ui_layout_support_list", "支持使用通用布局的uiLayout列表", CollectionsKt__CollectionsKt.mutableListOf("11", "12", "3", "4", "5", "13", "14", ProfileManager.VERSION, "6", "7", GeckoXAdapter.DEFAULT_BUCKET_ID, "51", "56", "57", "58", "102", "103", "104", "105", "106", "107", "108", "109", "110", "111", "112", "2", "21", "22", "43", "15", "16", "26", "27", "28", "29", "30"), CollectionsKt__CollectionsKt.mutableListOf("11", "12", "3", "4", "5", "13", "14", ProfileManager.VERSION, "6", "7", GeckoXAdapter.DEFAULT_BUCKET_ID, "51", "56", "57", "58", "102", "103", "104", "105", "106", "107", "108", "109", "110", "111", "112", "2", "21", "22", "43", "15", "16", "26", "27", "28", "29", "30"));
    }
}
