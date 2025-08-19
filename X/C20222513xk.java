package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.ui.VSCacheActivity;
import com.ss.android.ugc.aweme.sidebar.experiment.ReplayCacheEntranceFix;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13xk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20222513xk extends C852090XOa {
    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJJ() {
        /*
            r3 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.sidebar.experiment.ReplayCacheEntranceFix.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            if (r0 == 0) goto L3f
            r0.LLIILZL()
            X.1G0p r0 = X.C2329561G0p.LIZ
            boolean r1 = r0.hasPluginInstalled()
            r0 = 1
            if (r1 != r0) goto L3f
            com.ss.android.ugc.aweme.framework.services.ServiceManager r1 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            if (r1 == 0) goto L57
            java.lang.Class<com.ss.android.ugc.aweme.live.ILiveOuterService> r0 = com.ss.android.ugc.aweme.live.ILiveOuterService.class
            java.lang.Object r2 = r1.getService(r0)
            com.ss.android.ugc.aweme.live.ILiveOuterService r2 = (com.ss.android.ugc.aweme.live.ILiveOuterService) r2
            if (r2 == 0) goto L57
            java.lang.String r1 = "replay_enable_video_download_entrance"
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Object r1 = r2.getLiveSettingValue(r1, r0)
        L38:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            return r0
        L3f:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto L38
        L42:
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            if (r0 == 0) goto L57
            com.ss.android.ugc.aweme.live.ILive r0 = r0.getLive()
            if (r0 == 0) goto L57
            boolean r0 = r0.isNeedShowVSCacheEntrance()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            goto L38
        L57:
            r1 = 0
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20222513xk.LJIJJ():boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20222513xk(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        if (((Boolean) ReplayCacheEntranceFix.LIZ.getValue()).booleanValue() && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null) {
            iLiveOuterServiceLLLLLLIL.getLive();
        }
        Intent intent = new Intent(this.a.LIZ.getActivity(), (Class<?>) VSCacheActivity.class);
        FragmentActivity activity = this.a.LIZ.getActivity();
        if (activity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        }
    }
}
