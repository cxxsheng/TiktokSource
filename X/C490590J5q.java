package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppModuleService;
import com.bytedance.bdp.app.miniapp.se.contextservice.pay.PayService;
import com.bytedance.bdp.app.miniapp.se.debug.ProjectSettingsActivity;
import com.bytedance.bdp.app.miniapp.se.facialverify.FacialVerifyProtocolActivity;
import com.bytedance.bdp.app.miniapp.se.module.MiniAppSeModule;
import com.bytedance.bdp.app.miniapp.se.schema.SchemaCheckerRequester;
import com.bytedance.bdp.appbase.base.thread.ThreadPools;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapphost.util.UIUtils;

/* renamed from: X.0J5q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C490590J5q implements BdpMiniAppModuleService {
    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppModuleService
    public final AppBaseModule getMiniAppExtensionModule() {
        return new MiniAppSeModule();
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppModuleService
    public final void onWebViewActCommonSchemaFinish(final BdpAppContext bdpAppContext, String str) {
        if (str.startsWith("weixin://wap/pay")) {
            ThreadUtil.runOnWorkThread(new Runnable() { // from class: X.0J5r
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((PayService) bdpAppContext.getService(PayService.class)).reportPayInformation();
                }
            }, ThreadPools.longIO());
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppModuleService
    public final void startFacialVerifyProtocolActivity(Context context, BdpAppContext bdpAppContext) {
        String uniqueId = bdpAppContext.getUniqueId();
        Intent intent = new Intent(context, (Class<?>) FacialVerifyProtocolActivity.class);
        intent.putExtra("key_unique_id", uniqueId);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppModuleService
    public final void startProjectModeSettingsActivity(Activity activity, BdpAppContext bdpAppContext) {
        String uniqueId = bdpAppContext.getUniqueId();
        Intent intent = new Intent(activity, (Class<?>) ProjectSettingsActivity.class);
        intent.putExtra("key_unique_id", uniqueId);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, new Intent(intent));
        activity.overridePendingTransition(UIUtils.getSlideInAnimation(), R.anim.microapp_i_stay_out);
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppModuleService
    public final void checkSchema(Context context, String str, String str2) throws NumberFormatException {
        new SchemaCheckerRequester().LIZIZ(context, str, str2);
    }
}
