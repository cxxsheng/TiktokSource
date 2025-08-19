package X;

import androidx.collection.RenamedArrayMap;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.ProfileBetaComponent;
import com.ss.android.ugc.aweme.sidebar.component.ProfileCinemaComponent;
import com.ss.android.ugc.aweme.sidebar.component.ProfileDouPlusComponent;
import com.ss.android.ugc.aweme.sidebar.component.ProfileHelpDeskComponent;
import com.ss.android.ugc.aweme.sidebar.component.ProfileInviteCodeComponent;
import com.ss.android.ugc.aweme.sidebar.component.ProfileSettingComponent;
import com.ss.android.ugc.aweme.sidebar.component.base.ProfileMoreComponent;

/* renamed from: X.0XSJ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XSJ {
    public static final RenamedArrayMap<String, Class<? extends BaseSideBarCellComponent>> LIZ;

    static {
        RenamedArrayMap<String, Class<? extends BaseSideBarCellComponent>> renamedArrayMap = new RenamedArrayMap<>();
        LIZ = renamedArrayMap;
        renamedArrayMap.put("profile_notification_component", C0XFT.class);
        Class<? extends BaseSideBarCellComponent> profileSideBarComponent = C1027220cjF.LIZIZ().getProfileSideBarComponent();
        if (profileSideBarComponent != null) {
            renamedArrayMap.put("profile_order_component", profileSideBarComponent);
        }
        renamedArrayMap.put("profile_wallet_component", C854050XVo.class);
        renamedArrayMap.put("invite_code_component", ProfileInviteCodeComponent.class);
        renamedArrayMap.put("qr_code_component", AnonymousClass1152.class);
        renamedArrayMap.put("profile_watch_history_component", C115C.class);
        renamedArrayMap.put("profile_dynamic_album_component", C0GBU.class);
        renamedArrayMap.put("anti_addiction_time_manager_component", C0XV6.class);
        renamedArrayMap.put("profile_watch_later_component", C0XOH.class);
        renamedArrayMap.put("profile_offline_mode_component", C20199213tz.class);
        renamedArrayMap.put("enterprise_component", C194850114z.class);
        renamedArrayMap.put("profile_creator_center_component", C0GBS.class);
        renamedArrayMap.put("profile_musician_center_component", C0GBR.class);
        renamedArrayMap.put("profile_open_service_component", C0XOI.class);
        renamedArrayMap.put("profile_public_benefit_component", C0GBQ.class);
        renamedArrayMap.put("dou_plus_component", ProfileDouPlusComponent.class);
        renamedArrayMap.put("profile_teenager_protection_component", C0XTG.class);
        renamedArrayMap.put("help_desk_component", ProfileHelpDeskComponent.class);
        renamedArrayMap.put("profile_setting_page_component", ProfileSettingComponent.class);
        renamedArrayMap.put("debug_test_component", C0GBM.class);
        renamedArrayMap.put("personal_info_collection_component", C852140XOf.class);
        renamedArrayMap.put("profile_partner_list_component", C852730XQm.class);
        renamedArrayMap.put("more_item_component", ProfileMoreComponent.class);
        renamedArrayMap.put("profile_coupon_page_component", C852130XOe.class);
        renamedArrayMap.put("free_traffic_component", AnonymousClass1163.class);
        renamedArrayMap.put("ringtone_center_component", C115D.class);
        renamedArrayMap.put("guarantee_component", C838820Wof.class);
        renamedArrayMap.put("profile_listen_video_page_component", C0GJS.class);
        renamedArrayMap.put("cache_component", C20222513xk.class);
        renamedArrayMap.put("beta_component", ProfileBetaComponent.class);
        renamedArrayMap.put("dou_lab_component", C853890XUy.class);
        renamedArrayMap.put("self_help_ad_component", AnonymousClass1151.class);
        renamedArrayMap.put("micro_app_list_component", C0GBX.class);
        renamedArrayMap.put("dou_shop_recommend_component", C0XSM.class);
        renamedArrayMap.put("local_promotion_component", C853260XSn.class);
        renamedArrayMap.put("treasure_school_component", C433900Gt7.class);
        renamedArrayMap.put("community_build_component", C0GBO.class);
        renamedArrayMap.put("profile_cinema_component", ProfileCinemaComponent.class);
        renamedArrayMap.put("paid_content_component", C0GBP.class);
        renamedArrayMap.put("open_platform_develop_mode_component", C0XSL.class);
        renamedArrayMap.put("my_veryhot_component", C0GBN.class);
        renamedArrayMap.put("profile_privacy_policy_component", C2209821BUb.class);
    }
}
