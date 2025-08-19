package com.bytedance.android.ec.store.setting;

import X.C602130Ncm;
import X.C602190Ncs;
import X.C605720NiZ;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.hybrid.data.gecko.HybridForestLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECStoreSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(118));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(117));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(116));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(119));

    public static final C605720NiZ LIZ() {
        Object shopSetting = null;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                shopSetting = OptSettingManager.getShopSetting("ec_shop_dynamic_card_control", ExperimentEntityUtiilKt.setting("ec_shop_dynamic_card_control", C605720NiZ.class, null, Setting.INSTANCE.isSticky()));
            } else {
                shopSetting = ExperimentEntityUtiilKt.setting("ec_shop_dynamic_card_control", C605720NiZ.class, null, Setting.INSTANCE.isSticky());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.ecs1", "get92car4con29", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (C605720NiZ) shopSetting;
    }

    public static final JsonElement LIZJ() {
        Object shopSetting = null;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                shopSetting = OptSettingManager.getShopSetting("ec_shop_res_preload_config", ExperimentEntityUtiilKt.setting("ec_shop_res_preload_config", JsonElement.class, null, Setting.INSTANCE.isSticky()));
            } else {
                shopSetting = ExperimentEntityUtiilKt.setting("ec_shop_res_preload_config", JsonElement.class, null, Setting.INSTANCE.isSticky());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.ecs1", "getsho3res41pre5con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (JsonElement) shopSetting;
    }

    public static final C602190Ncs LJFF() {
        Object shopSetting = null;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                shopSetting = OptSettingManager.getShopSetting("shop_collapse_animation_config", ExperimentEntityUtiilKt.setting("shop_collapse_animation_config", C602190Ncs.class, null, Setting.INSTANCE.isSticky()));
            } else {
                shopSetting = ExperimentEntityUtiilKt.setting("shop_collapse_animation_config", C602190Ncs.class, null, Setting.INSTANCE.isSticky());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.ecs1", "get5col7ani6con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (C602190Ncs) shopSetting;
    }

    public static final int LIZIZ() {
        Object shopSetting = 0;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_shop_disable_fps_monitor", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_shop_disable_fps_monitor", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_shop_disable_fps_monitor", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.ecs1", "getsho3fpsmon", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    public static final String LIZLLL() {
        Object shopSetting = "{\n  \"product_total_num\": 20,\n  \"product_show_num\" :12\n}";
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("shop_slide_hint_config", String.class, "{\n  \"product_total_num\": 20,\n  \"product_show_num\" :12\n}", Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("shop_slide_hint_config", obj, "{\n  \"product_total_num\": 20,\n  \"product_show_num\" :12\n}");
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("shop_slide_hint_config", String.class, "{\n  \"product_total_num\": 20,\n  \"product_show_num\" :12\n}", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.ecs1", "getsho3sli3hin1con7", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (String) shopSetting;
    }

    public static final boolean LJ() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_store_over_scroll_opt", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_store_over_scroll_opt", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_store_over_scroll_opt", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.ecs1", "getsto5ove7scr9opt1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }

    public static final C602130Ncm LJI() {
        Object c602130Ncm = new C602130Ncm("上滑查看更多直播", "#E6FFFFFF", 5000L, 3);
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("shop_live_tab_slide_tips_configs", C602130Ncm.class, c602130Ncm, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                c602130Ncm = OptSettingManager.getShopSetting("shop_live_tab_slide_tips_configs", obj, c602130Ncm);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("shop_live_tab_slide_tips_configs", C602130Ncm.class, c602130Ncm, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                c602130Ncm = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.ecs1", "get5liv1tab2sli3tip2con56", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (C602130Ncm) c602130Ncm;
    }

    public static String LJII() {
        Object shopSetting;
        Object objCreateFailure;
        long jLongValue;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = null;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                shopSetting = OptSettingManager.getShopSetting("ec_shop_decoration_channels", ExperimentEntityUtiilKt.setting("ec_shop_decoration_channels", List.class, null, Setting.INSTANCE.isSticky()));
            } else {
                shopSetting = ExperimentEntityUtiilKt.setting("ec_shop_decoration_channels", List.class, null, Setting.INSTANCE.isSticky());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.ecs1", "getsho3dec20cha12", "java/lang/Throwable", ProfileManager.VERSION);
            shopSetting = null;
        }
        List<String> list = (List) shopSetting;
        if (list != null) {
            for (String str : list) {
                Long lChannelVersion = HybridForestLoader.INSTANCE.channelVersion(str);
                if (lChannelVersion != null) {
                    jLongValue = lChannelVersion.longValue();
                } else {
                    jLongValue = -1;
                }
                linkedHashMap.put(str, Long.valueOf(jLongValue));
            }
        }
        try {
            objCreateFailure = GsonHelper.get().toJson(linkedHashMap);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.e.sto.set.ecs1", "qdec4cha10", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }
}
