package com.bytedance.android.ec.core.opt.ab;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.dataplatform.config.SettingPanel;

/* loaded from: classes53.dex */
public final class BusinessSample {
    public static final BusinessSample INSTANCE = new BusinessSample();

    public static final int getAB_DETAIL_EVENT_ASYNC_POST() {
        return 0;
    }

    public static final int getEC_ANCHOR_V3_PERFORMANCE_OPT() {
        return 0;
    }

    public static final int getIESEC_NEW_SHOP_ENTRY_EDITION() {
        return 0;
    }

    @SettingPanel("商详主图tab样式调优")
    public static final int LIZLLL() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_goods_detail_image_tab_optimize", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_goods_detail_image_tab_optimize", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_goods_detail_image_tab_optimize", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    @SettingPanel("商详预加载开关")
    public static final int LJ() {
        Object value;
        Object value2;
        Object hostSettings = -1;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_pdp_enable_preload_douyin", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_pdp_enable_preload_douyin", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_pdp_enable_preload_douyin", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    @SettingPanel("商详性能优化反转实验")
    public static final String LJI() {
        Object value;
        Object value2;
        Object hostSettings = "";
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_pdp_perf_opt_reverse_2025", "", true)) == null) {
                value2 = "";
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_pdp_perf_opt_reverse_2025", value2, "");
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_pdp_perf_opt_reverse_2025", "", true)) != null) {
                hostSettings = value;
            }
        }
        return (String) hostSettings;
    }

    @SettingPanel("商详预加载配置")
    public static final String LJII() {
        Object value;
        Object value2;
        Object hostSettings = "";
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_pdp_preload_config_douyin", "", true)) == null) {
                value2 = "";
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_pdp_preload_config_douyin", value2, "");
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_pdp_preload_config_douyin", "", true)) != null) {
                hostSettings = value;
            }
        }
        return (String) hostSettings;
    }

    public static final int LJIIIZ() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_ad_popup", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_ad_popup", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_ad_popup", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    public static final boolean LJIIL() {
        Object value;
        Object value2;
        Object hostSettings = Boolean.FALSE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("detail_favorite_bff", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("detail_favorite_bff", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("detail_favorite_bff", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Boolean) hostSettings).booleanValue();
    }

    public static final int LJIILIIL() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_detail_header_size_ab", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_detail_header_size_ab", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_detail_header_size_ab", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    public static final int LJIILJJIL() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_video_performance_opt", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_video_performance_opt", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_video_performance_opt", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    public static final int LJIJ() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_pdp_bff_optimize", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_pdp_bff_optimize", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_pdp_bff_optimize", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    public static final int LJIJI() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_pdp_find_same_opt", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_pdp_find_same_opt", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_pdp_find_same_opt", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    public static final int LJIJJ() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_pdp_new_style_bottom", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_pdp_new_style_bottom", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_pdp_new_style_bottom", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    public static final int LJIJJLI() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_ecom_pdp_update_exp", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_ecom_pdp_update_exp", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_ecom_pdp_update_exp", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    public static final int LJIL() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_pdp_fit_width", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_pdp_fit_width", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_pdp_fit_width", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    public static final int LJJ() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_pdp_new_style_top", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_pdp_new_style_top", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_pdp_new_style_top", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    public static final int LJJI() {
        Object value;
        Object value2;
        Object hostSettings = 1;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_pdp_slice_gecko", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_pdp_slice_gecko", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_pdp_slice_gecko", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    public static final int LJJIFFI() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_pdp_top_nav_slice", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_pdp_top_nav_slice", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_pdp_top_nav_slice", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    public static final int LJJII() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_pdp_video_preload_opt", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_pdp_video_preload_opt", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_pdp_video_preload_opt", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    public static final boolean LJJIIJ() {
        Object value;
        Object value2;
        Object hostSettings = Boolean.FALSE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("detail_first_render_opt_chunk", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("detail_first_render_opt_chunk", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("detail_first_render_opt_chunk", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Boolean) hostSettings).booleanValue();
    }

    public static final boolean LJJIIJZLJL() {
        Object value;
        Object value2;
        Object hostSettings = Boolean.FALSE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("not_include_service_panel", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("not_include_service_panel", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("not_include_service_panel", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Boolean) hostSettings).booleanValue();
    }

    public static final int LJJIIZ() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ies_pdp_optimize_q3_batch_1", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ies_pdp_optimize_q3_batch_1", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ies_pdp_optimize_q3_batch_1", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    public static final int LJJIIZI() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ies_pdp_optimize_q3_batch_2", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ies_pdp_optimize_q3_batch_2", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ies_pdp_optimize_q3_batch_2", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    @SettingPanel("商详搜索框")
    public static final int getIESEC_DETAIL_HEAD_SEARCH_PLAN() {
        Object value;
        Object value2;
        Object hostSettings = 2;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_detail_head_search_plan", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_detail_head_search_plan", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_detail_head_search_plan", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    public static final boolean LIZ() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_pdp_two_stage_render", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_pdp_two_stage_render", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_pdp_two_stage_render", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        if (((Number) hostSettings).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static final boolean LJFF() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_community_comment_fps_optimize_v2", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_community_comment_fps_optimize_v2", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_community_comment_fps_optimize_v2", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        if (((Number) hostSettings).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIJ() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_kol_video_evaluation_detail", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_kol_video_evaluation_detail", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_kol_video_evaluation_detail", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        if (((Number) hostSettings).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIJJI() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_detail_schema_trans", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_detail_schema_trans", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_detail_schema_trans", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        if (((Number) hostSettings).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static final boolean getAB_OPTIMIZE_ANCHOR_V4_FIRST_FRAME() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("android_anchorv4_detail_firstframe_optimize_ab", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("android_anchorv4_detail_firstframe_optimize_ab", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("android_anchorv4_detail_firstframe_optimize_ab", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        if (((Number) hostSettings).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static final boolean getIESEC_APT_SWITCHER() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_apt_on", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_apt_on", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_apt_on", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        if (((Number) hostSettings).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static final boolean getIESEC_NEW_GOODS_DETAIL_VIEW_CACHE() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("android_anchorv4_detail_view_cache_ab", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("android_anchorv4_detail_view_cache_ab", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("android_anchorv4_detail_view_cache_ab", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        if (((Number) hostSettings).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static final boolean getIESEC_SMALL_WINDOW_REPOSITION() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("goods_window_reposition", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("goods_window_reposition", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("goods_window_reposition", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        if (((Number) hostSettings).intValue() != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007e A[PHI: r0
      0x007e: PHI (r0v15 java.lang.Object) = (r0v8 java.lang.Object), (r0v17 java.lang.Object) binds: [B:46:0x00ae, B:33:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZIZ() {
        /*
            r5 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r3 = 1
            java.lang.String r2 = "anchor_sku_selected_all_refresh"
            if (r0 == 0) goto L66
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L34
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L34
        L26:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
        L2a:
            java.lang.Number r4 = (java.lang.Number) r4
            int r0 = r4.intValue()
            if (r0 != r3) goto L33
            r5 = 1
        L33:
            return r5
        L34:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L52
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L4d
        L4c:
            r0 = r4
        L4d:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L26
        L52:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L64
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L26
        L64:
            r0 = r4
            goto L26
        L66:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L80
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L80
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L80
        L7e:
            r4 = r0
            goto L2a
        L80:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L9e
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L98
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L99
        L98:
            r0 = r4
        L99:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L2a
        L9e:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L7e
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.opt.ab.BusinessSample.LIZIZ():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007b A[PHI: r0
      0x007b: PHI (r0v16 java.lang.Object) = (r0v9 java.lang.Object), (r0v18 java.lang.Object) binds: [B:44:0x00ab, B:31:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LIZJ() {
        /*
            r0 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r4 = 1
            java.lang.String r2 = "ec_anim_delay"
            if (r0 == 0) goto L63
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L31
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L31
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L31
        L26:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
        L2a:
            java.lang.Number r3 = (java.lang.Number) r3
            int r0 = r3.intValue()
            return r0
        L31:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L4f
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L49
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L4a
        L49:
            r0 = r3
        L4a:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L26
        L4f:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L61
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L26
        L61:
            r0 = r3
            goto L26
        L63:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L7d
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L7d
        L7b:
            r3 = r0
            goto L2a
        L7d:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L9b
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L95
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L96
        L95:
            r0 = r3
        L96:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L2a
        L9b:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L7b
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.opt.ab.BusinessSample.LIZJ():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007b A[PHI: r0
      0x007b: PHI (r0v16 java.lang.Object) = (r0v9 java.lang.Object), (r0v18 java.lang.Object) binds: [B:44:0x00ab, B:31:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LJIIIIZZ() {
        /*
            r0 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r4 = 1
            java.lang.String r2 = "iesec_address_sdk_ab"
            if (r0 == 0) goto L63
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L31
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L31
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L31
        L26:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
        L2a:
            java.lang.Number r3 = (java.lang.Number) r3
            int r0 = r3.intValue()
            return r0
        L31:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L4f
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L49
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L4a
        L49:
            r0 = r3
        L4a:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L26
        L4f:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L61
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L26
        L61:
            r0 = r3
            goto L26
        L63:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L7d
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L7d
        L7b:
            r3 = r0
            goto L2a
        L7d:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L9b
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L95
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L96
        L95:
            r0 = r3
        L96:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L2a
        L9b:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L7b
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.opt.ab.BusinessSample.LJIIIIZZ():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007e A[PHI: r0
      0x007e: PHI (r0v15 java.lang.Object) = (r0v8 java.lang.Object), (r0v17 java.lang.Object) binds: [B:46:0x00ae, B:33:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJIILL() {
        /*
            r5 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r3 = 1
            java.lang.String r2 = "order_list_cache_android"
            if (r0 == 0) goto L66
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L34
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L34
        L26:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
        L2a:
            java.lang.Number r4 = (java.lang.Number) r4
            int r0 = r4.intValue()
            if (r0 != r3) goto L33
            r5 = 1
        L33:
            return r5
        L34:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L52
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L4d
        L4c:
            r0 = r4
        L4d:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L26
        L52:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L64
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L26
        L64:
            r0 = r4
            goto L26
        L66:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L80
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L80
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L80
        L7e:
            r4 = r0
            goto L2a
        L80:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L9e
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L98
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L99
        L98:
            r0 = r4
        L99:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L2a
        L9e:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L7e
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.opt.ab.BusinessSample.LJIILL():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007e A[PHI: r0
      0x007e: PHI (r0v15 java.lang.Object) = (r0v8 java.lang.Object), (r0v17 java.lang.Object) binds: [B:46:0x00ae, B:33:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJIILLIIL() {
        /*
            r5 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r3 = 1
            java.lang.String r2 = "order_list_stream_request_android"
            if (r0 == 0) goto L66
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L34
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L34
        L26:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
        L2a:
            java.lang.Number r4 = (java.lang.Number) r4
            int r0 = r4.intValue()
            if (r0 != r3) goto L33
            r5 = 1
        L33:
            return r5
        L34:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L52
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L4d
        L4c:
            r0 = r4
        L4d:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L26
        L52:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L64
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L26
        L64:
            r0 = r4
            goto L26
        L66:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L80
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L80
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L80
        L7e:
            r4 = r0
            goto L2a
        L80:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L9e
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L98
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L99
        L98:
            r0 = r4
        L99:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L2a
        L9e:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L7e
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.opt.ab.BusinessSample.LJIILLIIL():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007e A[PHI: r0
      0x007e: PHI (r0v15 java.lang.Object) = (r0v8 java.lang.Object), (r0v17 java.lang.Object) binds: [B:46:0x00ae, B:33:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJIIZILJ() {
        /*
            r5 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r3 = 1
            java.lang.String r2 = "order_list_stream_request_android_v2"
            if (r0 == 0) goto L66
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L34
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L34
        L26:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
        L2a:
            java.lang.Number r4 = (java.lang.Number) r4
            int r0 = r4.intValue()
            if (r0 != r3) goto L33
            r5 = 1
        L33:
            return r5
        L34:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L52
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L4d
        L4c:
            r0 = r4
        L4d:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L26
        L52:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L64
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L26
        L64:
            r0 = r4
            goto L26
        L66:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L80
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L80
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L80
        L7e:
            r4 = r0
            goto L2a
        L80:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L9e
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L98
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L99
        L98:
            r0 = r4
        L99:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L2a
        L9e:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L7e
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.opt.ab.BusinessSample.LJIIZILJ():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007e A[PHI: r0
      0x007e: PHI (r0v15 java.lang.Object) = (r0v8 java.lang.Object), (r0v17 java.lang.Object) binds: [B:46:0x00ae, B:33:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJJIII() {
        /*
            r5 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r3 = 1
            java.lang.String r2 = "ec_video_play_logic"
            if (r0 == 0) goto L66
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L34
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L34
        L26:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
        L2a:
            java.lang.Number r4 = (java.lang.Number) r4
            int r0 = r4.intValue()
            if (r0 != r3) goto L33
            r5 = 1
        L33:
            return r5
        L34:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L52
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L4d
        L4c:
            r0 = r4
        L4d:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L26
        L52:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L64
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L26
        L64:
            r0 = r4
            goto L26
        L66:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L80
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L80
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L80
        L7e:
            r4 = r0
            goto L2a
        L80:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L9e
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L98
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L99
        L98:
            r0 = r4
        L99:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L2a
        L9e:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L7e
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.opt.ab.BusinessSample.LJJIII():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007e A[PHI: r0
      0x007e: PHI (r0v15 java.lang.Object) = (r0v8 java.lang.Object), (r0v17 java.lang.Object) binds: [B:46:0x00ae, B:33:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJJIJ() {
        /*
            r5 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r3 = 1
            java.lang.String r2 = "gyl_subsidence"
            if (r0 == 0) goto L66
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L34
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L34
        L26:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
        L2a:
            java.lang.Number r4 = (java.lang.Number) r4
            int r0 = r4.intValue()
            if (r0 != r3) goto L33
            r5 = 1
        L33:
            return r5
        L34:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L52
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L4d
        L4c:
            r0 = r4
        L4d:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L26
        L52:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L64
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L26
        L64:
            r0 = r4
            goto L26
        L66:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L80
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L80
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L80
        L7e:
            r4 = r0
            goto L2a
        L80:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L9e
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L98
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L99
        L98:
            r0 = r4
        L99:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L2a
        L9e:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L7e
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.opt.ab.BusinessSample.LJJIJ():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007e A[PHI: r0
      0x007e: PHI (r0v15 java.lang.Object) = (r0v8 java.lang.Object), (r0v17 java.lang.Object) binds: [B:46:0x00ae, B:33:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean getAB_OPTIMIZE_ANCHOR_V4_DISPLAY() {
        /*
            r5 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r3 = 1
            java.lang.String r2 = "fix_android_anchorv4_pdp_resume_flickering_ab"
            if (r0 == 0) goto L66
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L34
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L34
        L26:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
        L2a:
            java.lang.Number r4 = (java.lang.Number) r4
            int r0 = r4.intValue()
            if (r0 != r3) goto L33
            r5 = 1
        L33:
            return r5
        L34:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L52
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L4d
        L4c:
            r0 = r4
        L4d:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L26
        L52:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L64
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L26
        L64:
            r0 = r4
            goto L26
        L66:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L80
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L80
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L80
        L7e:
            r4 = r0
            goto L2a
        L80:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L9e
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L98
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L99
        L98:
            r0 = r4
        L99:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L2a
        L9e:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L7e
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.opt.ab.BusinessSample.getAB_OPTIMIZE_ANCHOR_V4_DISPLAY():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007e A[PHI: r0
      0x007e: PHI (r0v15 java.lang.Object) = (r0v8 java.lang.Object), (r0v17 java.lang.Object) binds: [B:46:0x00ae, B:33:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean getIESEC_HEAD_COMPONENT_OPT() {
        /*
            r5 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r3 = 1
            java.lang.String r2 = "iesec_head_component_opt"
            if (r0 == 0) goto L66
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L34
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L34
        L26:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
        L2a:
            java.lang.Number r4 = (java.lang.Number) r4
            int r0 = r4.intValue()
            if (r0 != r3) goto L33
            r5 = 1
        L33:
            return r5
        L34:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L52
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L4d
        L4c:
            r0 = r4
        L4d:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L26
        L52:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L64
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L26
        L64:
            r0 = r4
            goto L26
        L66:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L80
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L80
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L80
        L7e:
            r4 = r0
            goto L2a
        L80:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L9e
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L98
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L99
        L98:
            r0 = r4
        L99:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L2a
        L9e:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L7e
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.opt.ab.BusinessSample.getIESEC_HEAD_COMPONENT_OPT():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007e A[PHI: r0
      0x007e: PHI (r0v15 java.lang.Object) = (r0v8 java.lang.Object), (r0v17 java.lang.Object) binds: [B:46:0x00ae, B:33:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean getIESEC_PDP_SCREENSHOT_SHARE_OPT() {
        /*
            r5 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r3 = 1
            java.lang.String r2 = "iesec_pdp_screenshot_share_opt"
            if (r0 == 0) goto L66
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L34
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L34
        L26:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
        L2a:
            java.lang.Number r4 = (java.lang.Number) r4
            int r0 = r4.intValue()
            if (r0 != r3) goto L33
            r5 = 1
        L33:
            return r5
        L34:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L52
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L4d
        L4c:
            r0 = r4
        L4d:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L26
        L52:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L64
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L26
        L64:
            r0 = r4
            goto L26
        L66:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L80
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L80
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L80
        L7e:
            r4 = r0
            goto L2a
        L80:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L9e
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L98
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L99
        L98:
            r0 = r4
        L99:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L2a
        L9e:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L7e
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.opt.ab.BusinessSample.getIESEC_PDP_SCREENSHOT_SHARE_OPT():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007b A[PHI: r0
      0x007b: PHI (r0v16 java.lang.Object) = (r0v9 java.lang.Object), (r0v18 java.lang.Object) binds: [B:44:0x00ab, B:31:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int getLIVE_PROMOTION_ITEM_ASYNC_EVENT() {
        /*
            r0 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r4 = 1
            java.lang.String r2 = "ec_live_promotion_item_async_event"
            if (r0 == 0) goto L63
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L31
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L31
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L31
        L26:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
        L2a:
            java.lang.Number r3 = (java.lang.Number) r3
            int r0 = r3.intValue()
            return r0
        L31:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L4f
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L49
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L4a
        L49:
            r0 = r3
        L4a:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L26
        L4f:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L61
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L26
        L61:
            r0 = r3
            goto L26
        L63:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L7d
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L7d
        L7b:
            r3 = r0
            goto L2a
        L7d:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L9b
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L95
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L96
        L95:
            r0 = r3
        L96:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L2a
        L9b:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L7b
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.opt.ab.BusinessSample.getLIVE_PROMOTION_ITEM_ASYNC_EVENT():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007b A[PHI: r0
      0x007b: PHI (r0v16 java.lang.Object) = (r0v9 java.lang.Object), (r0v18 java.lang.Object) binds: [B:44:0x00ab, B:31:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int getPRODUCT_DETAIL_FOLD_OPT() {
        /*
            r0 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r4 = 1
            java.lang.String r2 = "product_detail_fold_opt"
            if (r0 == 0) goto L63
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L31
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L31
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L31
        L26:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
        L2a:
            java.lang.Number r3 = (java.lang.Number) r3
            int r0 = r3.intValue()
            return r0
        L31:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L4f
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L49
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L4a
        L49:
            r0 = r3
        L4a:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L26
        L4f:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L61
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L26
        L61:
            r0 = r3
            goto L26
        L63:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L7d
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L7d
        L7b:
            r3 = r0
            goto L2a
        L7d:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L9b
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L95
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L96
        L95:
            r0 = r3
        L96:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L2a
        L9b:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L7b
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.opt.ab.BusinessSample.getPRODUCT_DETAIL_FOLD_OPT():int");
    }
}
