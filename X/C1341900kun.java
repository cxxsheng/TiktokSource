package X;

import Y.ADListenerS712S0100000_28;
import android.app.Dialog;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kun, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1341900kun extends AbstractC19823812aX<Dialog> {
    public final C1341910kuo b = new C1341910kuo();

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(final C112J context) {
        WindowManager.LayoutParams attributes;
        Intrinsics.checkNotNullParameter(context, "context");
        final Dialog dialog = new Dialog(C808500Vgr.LIZ(context));
        dialog.setContentView(R.layout.__res_0x7f0d1559);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialog, new ADListenerS712S0100000_28(this, 17));
        Window window = dialog.getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.gravity = 80;
            attributes.flags &= -3;
            attributes.y = context.LIZ.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f07070d);
        }
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawableResource(android.R.color.transparent);
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.gui1.ope163", "spop1v", "java/lang/Exception", ProfileManager.VERSION);
            String log = e.toString();
            Intrinsics.checkNotNullParameter(log, "log");
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OpenAlbumUserGuideTask_showPopView");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0VhL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C808500Vgr.LIZ(context).isFinishing()) {
                    return;
                }
                C0X1W.LIZ(dialog);
            }
        }, 5000L);
        return dialog;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ba, code lost:
    
        if (r2.Td() == false) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1022400cbT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean canShowBySync(X.C112J r8) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.local_test.LocalTestApi r1 = com.ss.android.ugc.aweme.local_test.LocalTest.get()
            android.content.Context r0 = r8.LIZLLL()
            boolean r0 = r1.isOscarRun(r0)
            r6 = 0
            if (r0 == 0) goto L15
            return r6
        L15:
            com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility r0 = com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageDiffAbilityDefaultImpl.LJJIJIIJIL()
            r0.LJJIFFI()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            if (r0 != 0) goto L27
            return r6
        L27:
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            boolean r0 = r0.isTeenModeON()
            if (r0 == 0) goto L32
            return r6
        L32:
            java.lang.String r1 = "android.permission.CAMERA"
            java.lang.String r0 = "android.permission.RECORD_AUDIO"
            java.lang.String[] r0 = new java.lang.String[]{r1, r0}
            java.util.ArrayList r0 = kotlin.collections.CollectionsKt.arrayListOf(r0)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r0.iterator()
        L47:
            boolean r0 = r4.hasNext()
            r3 = 1
            if (r0 == 0) goto L63
            java.lang.Object r2 = r4.next()
            r1 = r2
            java.lang.String r1 = (java.lang.String) r1
            android.content.Context r0 = r8.LIZLLL()
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r0, r1)
            if (r0 != 0) goto L47
            r5.add(r2)
            goto L47
        L63:
            int r1 = r5.size()
            r0 = 2
            if (r1 >= r0) goto L6b
            return r6
        L6b:
            android.content.Context r1 = r8.LIZLLL()
            boolean r0 = com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt.needAdaptToTarget33()
            if (r0 == 0) goto Lbd
            java.lang.String r0 = "android.permission.READ_MEDIA_IMAGES"
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r1, r0)
            if (r0 == 0) goto L85
            java.lang.String r0 = "android.permission.READ_MEDIA_VIDEO"
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r1, r0)
            if (r0 != 0) goto Lbd
        L85:
            X.0ksf r1 = X.C2209831BUc.LIZ
            boolean r0 = r1.Pd()
            if (r0 != 0) goto Le0
            boolean r0 = r1.getSpecialPlusPopIsShowing()
            if (r0 != 0) goto Le0
            java.lang.String r0 = "PUBLISH"
            android.view.View r2 = X.C2209831BUc.LJIIJ(r0)
            if (r2 == 0) goto Ld5
            int r0 = r2.getVisibility()
            if (r0 != 0) goto Lbc
            float r1 = r2.getAlpha()
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lbc
            boolean r0 = r2 instanceof X.InterfaceC2248301CsT
            if (r0 == 0) goto Ld5
            X.1CsT r2 = (X.InterfaceC2248301CsT) r2
            boolean r0 = r2.LJIIJ()
            if (r0 != 0) goto Lbc
            boolean r0 = r2.Td()
            if (r0 == 0) goto Ld5
        Lbc:
            return r6
        Lbd:
            boolean r0 = com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt.needAdaptToTarget34()
            if (r0 == 0) goto Lcc
            java.lang.String r0 = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r1, r0)
            if (r0 != 0) goto Lcc
            goto L85
        Lcc:
            java.lang.String r0 = "android.permission.READ_EXTERNAL_STORAGE"
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r1, r0)
            if (r0 == 0) goto L85
            return r6
        Ld5:
            X.0kuo r0 = r7.b
            com.bytedance.keva.Keva r1 = r0.LIZ
            java.lang.String r0 = "should_show"
            boolean r0 = r1.getBoolean(r0, r3)
            return r0
        Le0:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1341900kun.canShowBySync(X.112J):boolean");
    }
}
