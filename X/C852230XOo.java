package X;

import androidx.collection.RenamedArrayMap;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppPlatformServiceImpl;
import com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension;
import com.ss.android.ugc.aweme.sidebar.business.activity.ActivitySideBarEntryComponent;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;
import com.ss.android.ugc.aweme.sidebar.component.DefaultDiffViewCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.DefaultSideBarEntryComponent;
import com.ss.android.ugc.aweme.sidebar.component.SettingCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.assetinfo.AssetInfoComponent;
import com.ss.android.ugc.aweme.sidebar.component.collect.MyCollectComponent;
import com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.playlet.SideBarPlayletComponent;
import com.ss.android.ugc.aweme.sidebar.component.playlet.SideBarPlayletEntranceComponent;
import com.ss.android.ugc.aweme.sidebar.component.recentgame.RecommendGameComponent;
import com.ss.android.ugc.aweme.sidebar.component.recentgame.RecommendGameEntranceComponent;
import com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.RecentlyHistoryComponent;
import com.ss.android.ugc.aweme.sidebar.component.recentlyuser.RecentlyUsersComponent;
import com.ss.android.ugc.aweme.sidebar.component.wallet.WalletAssetInfoComponent;
import com.ss.android.ugc.aweme.sidebar.component.watchlater.WatchLaterComponent;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarComponentRegistryOpt;
import com.ss.android.ugc.campaign.coin.service.SideBarCoinServiceDefaultImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XOo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C852230XOo {
    public static final RenamedArrayMap<String, Class<? extends BaseSideBarEntranceComponent>> LIZ;
    public static final RenamedArrayMap<String, Class<? extends BaseSideBarCellComponent>> LIZIZ;
    public static final RenamedArrayMap<String, Integer> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v52, types: [T, kotlin.Unit] */
    static {
        RenamedArrayMap<String, Class<? extends BaseSideBarEntranceComponent>> renamedArrayMap = new RenamedArrayMap<>();
        LIZ = renamedArrayMap;
        RenamedArrayMap<String, Class<? extends BaseSideBarCellComponent>> renamedArrayMap2 = new RenamedArrayMap<>();
        LIZIZ = renamedArrayMap2;
        RenamedArrayMap<String, Integer> renamedArrayMap3 = new RenamedArrayMap<>();
        LIZJ = renamedArrayMap3;
        renamedArrayMap.put("recommend_games_component", RecommendGameEntranceComponent.class);
        renamedArrayMap.put("small_game_component", RecommendGameEntranceComponent.class);
        renamedArrayMap.put("activity_component", ActivitySideBarEntryComponent.class);
        renamedArrayMap.put("order_component", CommerceService.createICommerceServicebyMonsterPlugin(false).getSideBarEntranceClazz());
        renamedArrayMap.put("vertical_list_cell", DefaultSideBarEntryComponent.class);
        C852220XOn c852220XOn = C852220XOn.LIZIZ;
        Class<?> clsLIZIZ = c852220XOn.LIZIZ();
        if (clsLIZIZ != null) {
            renamedArrayMap.put("pad_fix_pos_component", clsLIZIZ);
            renamedArrayMap.put("pad_game_component", clsLIZIZ);
        }
        if (!SideBarComponentRegistryOpt.LIZ()) {
            Class<?> sideBarEntranceClazz = MiniAppPlatformServiceImpl.LIZ().getSideBarEntranceClazz();
            if (sideBarEntranceClazz != null) {
                renamedArrayMap.put("recently_apps_component", sideBarEntranceClazz);
            }
            Class<?> clsLJIIJ = IMProxy.get().getMiscService().LJIIJ();
            if (clsLJIIJ != null) {
                renamedArrayMap.put("notification_module_component", clsLJIIJ);
            }
            Class<?> clsLJII = IMProxy.get().getMiscService().LJII();
            if (clsLJII != null) {
                renamedArrayMap2.put("customer_service_component", clsLJII);
            }
            Class<?> clsLJIIIIZZ = IMProxy.get().getMiscService().LJIIIIZZ();
            if (clsLJIIIIZZ != null) {
                renamedArrayMap2.put("notification_module_component", clsLJIIIIZZ);
            }
        }
        renamedArrayMap.put("coin_red_packet_component", SideBarCoinServiceDefaultImpl.LJ().LIZLLL());
        renamedArrayMap.put("playlet_component", SideBarPlayletEntranceComponent.class);
        renamedArrayMap.put("blessings_red_packet_component", SideBarCoinServiceDefaultImpl.LJ().LIZ());
        renamedArrayMap2.put("vertical_list_cell", C0GBW.class);
        renamedArrayMap2.put("profile_list_cell", C0GBW.class);
        renamedArrayMap2.put("top_area_vertical_cell", DefaultDiffViewCellComponent.class);
        renamedArrayMap2.put("top_area_create_group", C827080WPv.class);
        renamedArrayMap2.put("more_function_page_component", CombineCellComponent.class);
        renamedArrayMap2.put("weather_time_tip_component", C829030WXi.class);
        renamedArrayMap2.put("small_game_component", C0GBW.class);
        renamedArrayMap2.put("recommend_games_component", RecommendGameComponent.class);
        renamedArrayMap2.put("activity_component", C838790Woc.class);
        renamedArrayMap2.put("wallet_component", C827110WPy.class);
        renamedArrayMap2.put("order_component", CommerceService.createICommerceServicebyMonsterPlugin(false).getSideBarCellClazz());
        renamedArrayMap2.put("draft_component", C2187481AcZ.class);
        renamedArrayMap2.put("common_lynx", C0XSQ.class);
        renamedArrayMap2.put("recently_users_component", RecentlyUsersComponent.class);
        renamedArrayMap2.put("day_time_tip_component", C849910XFq.class);
        renamedArrayMap2.put("coin_red_packet_component", SideBarCoinServiceDefaultImpl.LJ().LIZIZ());
        renamedArrayMap2.put("blessings_red_packet_component", SideBarCoinServiceDefaultImpl.LJ().LIZJ());
        Class<?> clsLJ = c852220XOn.LJ();
        if (clsLJ != null) {
            renamedArrayMap2.put("pad_fix_pos_component", clsLJ);
        }
        Class<?> clsLIZLLL = c852220XOn.LIZLLL();
        if (clsLIZLLL != null) {
            renamedArrayMap2.put("pad_game_component", clsLIZLLL);
        }
        renamedArrayMap2.put("recently_watch_history_component", RecentlyHistoryComponent.class);
        renamedArrayMap2.put("collection_list_component", MyCollectComponent.class);
        renamedArrayMap2.put("watch_later_component", WatchLaterComponent.class);
        renamedArrayMap2.put("asset_info_component", AssetInfoComponent.class);
        renamedArrayMap2.put("wallet_module_component", WalletAssetInfoComponent.class);
        renamedArrayMap2.put("playlet_component", SideBarPlayletComponent.class);
        renamedArrayMap2.put("setting_page_component", SettingCellComponent.class);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        renamedArrayMap3.put("ug_coin", 100);
        renamedArrayMap3.put("coin_fission", 99);
        renamedArrayMap3.put("homepage_sidebar", Integer.valueOf(BuildConfig.VERSION_CODE));
        renamedArrayMap3.put("recommend_games", 210);
    }

    public static Class LIZ(String businessType) {
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        Class<? extends BaseSideBarCellComponent> cls = LIZIZ.get(businessType);
        if (cls == null) {
            cls = C852290XOu.LIZIZ.LIZ().get(businessType);
        }
        if (SideBarComponentRegistryOpt.LIZ() && cls == null) {
            ISideBarComponentConfigExtension iSideBarComponentConfigExtension = (ISideBarComponentConfigExtension) ServiceManager.get().getService(ISideBarComponentConfigExtension.class, businessType);
            if (iSideBarComponentConfigExtension != null) {
                return iSideBarComponentConfigExtension.LIZIZ();
            }
            return null;
        }
        return cls;
    }

    public static boolean LIZIZ(String businessType) {
        ISideBarComponentConfigExtension iSideBarComponentConfigExtension;
        String[] strArrLIZJ;
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        if (LIZIZ.containsKey(businessType) || C852290XOu.LIZIZ.LIZ().containsKey(businessType) || (SideBarComponentRegistryOpt.LIZ() && (iSideBarComponentConfigExtension = (ISideBarComponentConfigExtension) ServiceManager.get().getService(ISideBarComponentConfigExtension.class, businessType)) != null && (strArrLIZJ = iSideBarComponentConfigExtension.LIZJ()) != null && ArraysKt___ArraysKt.contains(strArrLIZJ, businessType))) {
            return true;
        }
        return false;
    }
}
