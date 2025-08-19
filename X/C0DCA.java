package X;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.dataplatform.config.SettingPanel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DCA, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DCA {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LJJ() {
        if (LIZIZ() == 2) {
            return true;
        }
        return false;
    }

    @SettingPanel("内流列表形态commit崩溃修复开关")
    public static final int LIZJ() {
        Object value;
        Object value2;
        Object hostSettings = 2;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_card_inflow_commit_crash_fix", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_card_inflow_commit_crash_fix", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_card_inflow_commit_crash_fix", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    @SettingPanel("底部原商品界面UI根据导航栏变化fix")
    public static final boolean LJFF() {
        Object value;
        Object value2;
        Object hostSettings = Boolean.TRUE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_inflow_bottom_product_navigationbar_fix", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_inflow_bottom_product_navigationbar_fix", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_inflow_bottom_product_navigationbar_fix", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Boolean) hostSettings).booleanValue();
    }

    @SettingPanel("内页图搜首图样式双色球动画优化fix")
    public static final boolean LJIIIZ() {
        Object value;
        Object value2;
        Object hostSettings = Boolean.TRUE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_inflow_photo_search_animation_double_ball_fix", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_inflow_photo_search_animation_double_ball_fix", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_inflow_photo_search_animation_double_ball_fix", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Boolean) hostSettings).booleanValue();
    }

    @SettingPanel("内流页图搜承接上滑tip")
    public static final boolean LJIIJ() {
        Object value;
        Object value2;
        Object hostSettings = Boolean.FALSE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("inner_search_new_nav_tips", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("inner_search_new_nav_tips", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("inner_search_new_nav_tips", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Boolean) hostSettings).booleanValue();
    }

    @SettingPanel("内流图搜是否展示底部商品卡片")
    public static final boolean LJIIJJI() {
        Object value;
        Object value2;
        Object hostSettings = Boolean.FALSE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("inner_search_show_bottom_nav", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("inner_search_show_bottom_nav", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("inner_search_show_bottom_nav", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Boolean) hostSettings).booleanValue();
    }

    @SettingPanel("内流页图搜首图样式")
    public static final int LJIIL() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("inner_search_top_goods_card_type", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("inner_search_top_goods_card_type", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("inner_search_top_goods_card_type", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    @SettingPanel("内流替换价格字体")
    public static final boolean LJIILIIL() {
        Object value;
        Object value2;
        Object hostSettings = Boolean.TRUE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_inflow_typeface_new", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_inflow_typeface_new", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_inflow_typeface_new", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Boolean) hostSettings).booleanValue();
    }

    @SettingPanel("fix：首卡接口下发inner_flow_page_style为null时，内流页不可交互")
    public static final boolean LJIILJJIL() {
        Object value;
        Object value2;
        Object hostSettings = Boolean.TRUE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_inflow_untouchable_without_page_style_fix", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_inflow_untouchable_without_page_style_fix", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_inflow_untouchable_without_page_style_fix", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Boolean) hostSettings).booleanValue();
    }

    @SettingPanel("沉浸式内流二期优化客户端兜底（按钮区域&腰封&跑马灯）")
    public static final boolean LJIILL() {
        Object value;
        Object value2;
        Object hostSettings = Boolean.TRUE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_inner_flow_button_opt", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_inner_flow_button_opt", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_inner_flow_button_opt", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Boolean) hostSettings).booleanValue();
    }

    @SettingPanel("会员购立即入会问题修复")
    public static final boolean LJIILLIIL() {
        Object value;
        Object value2;
        Object hostSettings = Boolean.TRUE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_inner_flow_member_ship_enter_meeting", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_inner_flow_member_ship_enter_meeting", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_inner_flow_member_ship_enter_meeting", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Boolean) hostSettings).booleanValue();
    }

    @SettingPanel("内流页价格区域UI升级，客户端兜底开关")
    public static final boolean LJIIZILJ() {
        Object value;
        Object value2;
        Object hostSettings = Boolean.TRUE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_inflow_price_update_new", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_inflow_price_update_new", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_inflow_price_update_new", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Boolean) hostSettings).booleanValue();
    }

    @SettingPanel("新大字内流页")
    public static final boolean LJIJ() {
        Object value;
        Object value2;
        Object hostSettings = Boolean.FALSE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_goods_feed_big_font", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_goods_feed_big_font", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_goods_feed_big_font", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Boolean) hostSettings).booleanValue();
    }

    @SettingPanel("短视频内流跳券页面兜底开关")
    public static final boolean LJIJI() {
        Object value;
        Object value2;
        Object hostSettings = Boolean.TRUE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_inflow_benefit_jump_coupon_page", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_inflow_benefit_jump_coupon_page", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_inflow_benefit_jump_coupon_page", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Boolean) hostSettings).booleanValue();
    }

    @SettingPanel("沉浸式内流埋点工具兜底开关")
    public static final boolean LJIJJ() {
        Object value;
        Object value2;
        Object hostSettings = Boolean.TRUE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("iesec_video_tracker", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("iesec_video_tracker", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("iesec_video_tracker", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Boolean) hostSettings).booleanValue();
    }

    public static boolean LIZ() {
        Object value;
        Object value2;
        if (LJIIL() > 0) {
            Object hostSettings = Boolean.TRUE;
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_inflow_photo_search_animation_opt", hostSettings, true)) == null) {
                    value2 = hostSettings;
                }
                hostSettings = OptSettingManager.getHostSettings("ec_inflow_photo_search_animation_opt", value2, hostSettings);
            } else {
                IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_inflow_photo_search_animation_opt", hostSettings, true)) != null) {
                    hostSettings = value;
                }
            }
            if (((Boolean) hostSettings).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @SettingPanel("内流页右上角搜索按钮")
    public static final int LIZIZ() {
        Object shopSetting = 2;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("commerce_video_product_inner_feed_search_type", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("commerce_video_product_inner_feed_search_type", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("commerce_video_product_inner_feed_search_type", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ab.inf25", "get28vidpro9inn1fee1sea1typ5", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("内流页右上角购物车按钮")
    public static final int LJIIIIZZ() {
        Object shopSetting = 1;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_inflow_half_screen_cart", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_inflow_half_screen_cart", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_inflow_half_screen_cart", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ab.inf25", "getinf8hal1scr6car2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007b A[PHI: r0
      0x007b: PHI (r0v16 java.lang.Object) = (r0v9 java.lang.Object), (r0v18 java.lang.Object) binds: [B:44:0x00ab, B:31:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LIZLLL() {
        /*
            r0 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r4 = 1
            java.lang.String r2 = "ec_inflow_add_cart_fly_animate"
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
        throw new UnsupportedOperationException("Method not decompiled: X.C0DCA.LIZLLL():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007b A[PHI: r0
      0x007b: PHI (r0v16 java.lang.Object) = (r0v9 java.lang.Object), (r0v18 java.lang.Object) binds: [B:44:0x00ab, B:31:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LJ() {
        /*
            r0 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r4 = 1
            java.lang.String r2 = "ecom_video_add_feedback_panel"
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
        throw new UnsupportedOperationException("Method not decompiled: X.C0DCA.LJ():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007d A[PHI: r0
      0x007d: PHI (r0v16 java.lang.Object) = (r0v9 java.lang.Object), (r0v18 java.lang.Object) binds: [B:44:0x00ad, B:31:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LJI() {
        /*
            r0 = 600000(0x927c0, float:8.40779E-40)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r4 = 1
            java.lang.String r2 = "ec_inflow_cache_expire_time"
            if (r0 == 0) goto L65
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L33
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L33
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L33
        L28:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
        L2c:
            java.lang.Number r3 = (java.lang.Number) r3
            int r0 = r3.intValue()
            return r0
        L33:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L51
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L4c
        L4b:
            r0 = r3
        L4c:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L28
        L51:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L63
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L28
        L63:
            r0 = r3
            goto L28
        L65:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L7f
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L7f
        L7d:
            r3 = r0
            goto L2c
        L7f:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L9d
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L97
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L98
        L97:
            r0 = r3
        L98:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L2c
        L9d:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L7d
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0DCA.LJI():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0076 A[PHI: r0
      0x0076: PHI (r0v15 java.lang.Object) = (r0v8 java.lang.Object), (r0v17 java.lang.Object) binds: [B:44:0x00a6, B:31:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<java.lang.String> LJII() {
        /*
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r4 = 1
            java.lang.String r2 = "ec_goods_feed_host_list"
            if (r0 == 0) goto L5e
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L2c
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L2c
        L25:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
        L29:
            java.util.List r3 = (java.util.List) r3
            return r3
        L2c:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L4a
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L44
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L45
        L44:
            r0 = r3
        L45:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L25
        L4a:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L25
        L5c:
            r0 = r3
            goto L25
        L5e:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L78
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L78
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L78
        L76:
            r3 = r0
            goto L29
        L78:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L96
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L90
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L91
        L90:
            r0 = r3
        L91:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L29
        L96:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L29
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L76
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0DCA.LJII():java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007b A[PHI: r0
      0x007b: PHI (r0v16 java.lang.Object) = (r0v9 java.lang.Object), (r0v18 java.lang.Object) binds: [B:44:0x00ab, B:31:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LJIJJLI() {
        /*
            r0 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r4 = 1
            java.lang.String r2 = "inflow_feed_framework_opt"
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
        throw new UnsupportedOperationException("Method not decompiled: X.C0DCA.LJIJJLI():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007b A[PHI: r0
      0x007b: PHI (r0v16 java.lang.Object) = (r0v9 java.lang.Object), (r0v18 java.lang.Object) binds: [B:44:0x00ab, B:31:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LJIL() {
        /*
            r0 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r4 = 1
            java.lang.String r2 = "ec_internal_feed_lightning"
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
        throw new UnsupportedOperationException("Method not decompiled: X.C0DCA.LJIL():int");
    }
}
