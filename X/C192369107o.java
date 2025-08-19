package X;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.ProfileCoverPreviewActivity;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditActivity;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.107o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192369107o {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null) {
            return;
        }
        String headImageSetting = null;
        UrlModel urlModel = null;
        if (!C192374107t.LIZ(curUser, "HeadImage")) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity == null) {
                return;
            }
            List<UrlModel> listLIZIZ = C19297110Us.LIZIZ(curUser);
            if (listLIZIZ != null) {
                urlModel = listLIZIZ.get(0);
            }
            Intent intent = new Intent(currentActivity, (Class<?>) ProfileCoverPreviewActivity.class);
            intent.putExtra("header_cover_url", (Serializable) urlModel);
            intent.putExtra("is_self", true);
            intent.putExtra("enter_from", "personal_homepage");
            intent.putExtra("disable_edit", false);
            intent.putExtra("from_edit_profile", currentActivity instanceof ProfileEditActivity);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
            return;
        }
        try {
            headImageSetting = C01Z8.LIZIZ.LIZ.getAwemeFeElite().getHeadImageSetting();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.ent13", "ophea1imset", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (TextUtils.isEmpty(headImageSetting)) {
            headImageSetting = "aweme://lynxview/?channel=mp_lynx_business_head_image_setting&bundle=template.js&group=mp_lynx_business_head_image_setting&fallback_url=https%3A%2F%2Fapi.amemv.com%2Finsights%2Flynx%2Fhead_image_setting%26hide_nav_bar%3D1&hide_nav_bar=1";
        }
        C16ZC c16zc = new C16ZC(headImageSetting);
        c16zc.LJ = true;
        c16zc.LIZJ = enterFrom;
        c16zc.LIZLLL = true;
        c16zc.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(com.ss.android.ugc.aweme.profile.model.User r4, java.lang.String r5) {
        /*
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            if (r4 == 0) goto L21
            com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo r0 = r4.getEnterpriseUserInfo()     // Catch: java.lang.Exception -> L12
            if (r0 == 0) goto L21
            java.lang.String r2 = r0.getBlueLabelEditJumpUrl()     // Catch: java.lang.Exception -> L12
            goto L22
        L12:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pr.uti.ent13"
            java.lang.String r2 = "opedcon17lin"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L21:
            r2 = 0
        L22:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L2a
            java.lang.String r2 = "aweme://webview/?url=https%3A%2F%2Fapi.amemv.com%2Finsights%2Flite%2FcontactSetting%3Fhide_nav_bar%3D1%26title%3D%25E8%2581%2594%25E7%25B3%25BB%25E6%2596%25B9%25E5%25BC%258F%26enter_from%3Dcustomized_tab&hide_nav_bar=1&title=%E8%81%94%E7%B3%BB%E6%96%B9%E5%BC%8F&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fchannel_name%3Drn_patch%26bundle_name%3Dbusiness%26module_name%3Dpage_e_lite_contactSetting%26force_h5%3D1%26hide_nav_bar%3D1%26bundle_url%3D%26title%3D%25E8%2581%2594%25E7%25B3%25BB%25E6%2596%25B9%25E5%25BC%258F%26enter_from%3Dcustomized_tab"
        L2a:
            X.16ZC r1 = new X.16ZC
            r1.<init>(r2)
            r0 = 1
            r1.LJ = r0
            r1.LIZJ = r5
            r1.LIZLLL = r0
            r1.LIZ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C192369107o.LIZ(com.ss.android.ugc.aweme.profile.model.User, java.lang.String):void");
    }
}
