package X;

import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.minigame.merge.miniapp.business.route.AbsSidebarRevisitService;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.tt.miniapp.settings.util.SettingsUtil;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1CCm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2230731CCm {
    public static boolean LIZ;
    public static final C192199101a LIZIZ;
    public static final C192199101a LIZJ;
    public static final C192199101a LIZLLL;

    public static boolean LIZIZ() {
        if (LIZ && LIZ(AbsSidebarRevisitService.AdType.BANNER).LIZLLL()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (LIZ && LIZ(AbsSidebarRevisitService.AdType.INTERSTITIAL).LIZLLL()) {
            return true;
        }
        return false;
    }

    static {
        C192199101a c192199101a;
        C192199101a c192199101a2;
        C192199101a c192199101a3;
        Gson gson = new Gson();
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).operateScene("checkScene", "sidebar", new JSONObject(), new BdpAwemeService.IOperateSceneListener() { // from class: X.1CCn
            @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.IOperateSceneListener
            public final void onResult(int i, String str) {
                boolean z;
                boolean z2 = C2230731CCm.LIZ;
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                C2230731CCm.LIZ = z;
            }
        });
        JSONObject jsonHostFirst = SettingsUtil.getJsonHostFirst(GameSettings.MGL_BANNER_REVISIT_CONFIG.toString());
        if (jsonHostFirst == null || (c192199101a = (C192199101a) GsonProtectorUtils.fromJson(gson, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonHostFirst), C192199101a.class)) == null) {
            c192199101a = new C192199101a(true, "https://lf6-mg-developer.dailygn.com/obj/minigame-developer-public/static/images/revisit/banner_revisit_with_btn.png", true, null, "aweme://land_tab?tabid=homepage_left_sidebar&enter_from=micro_game&business_id=recently_apps");
        }
        LIZIZ = c192199101a;
        JSONObject jsonHostFirst2 = SettingsUtil.getJsonHostFirst(GameSettings.MGL_INTERSTITIAL_REVISIT_CONFIG.toString());
        if (jsonHostFirst2 == null || (c192199101a2 = (C192199101a) GsonProtectorUtils.fromJson(gson, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonHostFirst2), C192199101a.class)) == null) {
            c192199101a2 = new C192199101a(true, "https://lf6-mg-developer.dailygn.com/obj/minigame-developer-public/static/lottie/revisit/interstitial_revisit_btn_corners.json", true, "一键直达首页入口", "aweme://land_tab?tabid=homepage_left_sidebar&enter_from=micro_game&business_id=recently_apps");
        }
        LIZJ = c192199101a2;
        JSONObject jsonHostFirst3 = SettingsUtil.getJsonHostFirst(GameSettings.MGL_VIDEOAD_REVISIT_CONFIG.toString());
        if (jsonHostFirst3 == null || (c192199101a3 = (C192199101a) GsonProtectorUtils.fromJson(gson, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonHostFirst3), C192199101a.class)) == null) {
            c192199101a3 = new C192199101a(true, "https://lf6-mg-developer.dailygn.com/obj/minigame-developer-public/static/lottie/revisit/video_revisit.json", true, "立即获取奖励", "aweme://land_tab?tabid=homepage_left_sidebar&enter_from=micro_game&business_id=recently_apps");
        }
        LIZLLL = c192199101a3;
        new C192199101a(false, null, false, null, null);
    }

    public static C192199101a LIZ(AbsSidebarRevisitService.AdType adType) {
        Intrinsics.checkNotNullParameter(adType, "adType");
        int i = C2230721CCl.LIZ[adType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return LIZLLL;
                }
                throw new NoWhenBranchMatchedException();
            }
            return LIZJ;
        }
        return LIZIZ;
    }
}
