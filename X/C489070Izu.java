package X;

import android.content.Context;
import android.text.TextUtils;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.ss.android.ugc.aweme.minigame_api.merge.MiniGameUtils;
import com.tt.miniapphost.entity.DisableStateEntity;

/* renamed from: X.0Izu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C489070Izu {
    public static boolean LIZ(Context context, String str) {
        if (!MiniGameUtils.isAppBrandSchema(str)) {
            return false;
        }
        if (C483280IqZ.LIZ == null) {
            C483280IqZ.LIZ = new C489060Izt();
        }
        C483280IqZ.LIZ.getClass();
        DisableStateEntity disableStateEntityLIZ = C489060Izt.LIZ(0);
        if (disableStateEntityLIZ == null) {
            return true;
        }
        if (context == null || TextUtils.isEmpty(str) || !((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).handleAppDisablePage(context, str)) {
            ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).jumpToWebView(context, disableStateEntityLIZ.getHintUrl(), "", true);
        }
        return false;
    }
}
