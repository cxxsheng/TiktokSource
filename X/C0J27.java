package X;

import Y.ARunnableS148S0000000_11;
import Y.ARunnableS150S0200000_11;
import Y.ARunnableS347S0100000_11;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.announcement.AnnouncementService;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.ScreenOrientationService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.MiniGameCloudSettings;
import com.minigame.merge.miniapp.cloudminigame.base.IBatManManger;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.util.BlankScreenUtil;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.util.TimeMeter;
import kotlin.Lazy;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0J27, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J27 extends C0J2B {
    public TMGRuntime a;
    public boolean b;
    public Bitmap c;
    public final Object d;
    public final boolean e;
    public final C484670Iso f;
    public final FragmentActivity g;
    public final Runnable h;
    public final Runnable i;
    public final Runnable j;
    public final Boolean k;
    public MiniAppFileDao l;

    @Override // X.C0J2B, com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
    public final int getRole() {
        return 0;
    }

    @Override // X.C0J2B, com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
    public final boolean isValid() {
        return true;
    }

    @Override // X.C0J2B, X.InterfaceC482120Ioh
    public final void onDOMReady() {
    }

    @Override // X.C0J2B, X.InterfaceC482120Ioh
    public final void onEnvironmentReady() {
    }

    @Override // X.C0J2B, X.InterfaceC482120Ioh
    public final void onFirstContentfulPaint(long j) {
    }

    @Override // X.C0J2B, X.InterfaceC482120Ioh
    public final void onFirstScreenPaint(long j) {
    }

    @Override // X.C0J2B, X.InterfaceC482120Ioh
    public final void onProgressChanged(int i) {
    }

    @Override // X.C0J2B, X.InterfaceC482120Ioh
    public final void onStartLaunch(boolean z) {
    }

    @Override // X.C0J2B, X.InterfaceC482120Ioh
    public final void onUpdateMiniAppLaunchConfig() {
    }

    @Override // X.C0J2B, X.InterfaceC489530J1o
    public final void onUserInteraction() {
    }

    @Override // X.C0J2B, X.InterfaceC482120Ioh
    public final void postError(String str) {
    }

    @Override // X.C0J2B, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public final C0J50 getMiniAppContainerView() {
        return this.mRootLayout;
    }

    @Override // X.C0J2B
    public final void doPause() throws JSONException {
        super.doPause();
        C489900J2z.LIZ().onPause();
    }

    @Override // X.C0J2B
    public final void doResume() {
        super.doResume();
        C489900J2z.LIZ().doResume();
    }

    @Override // X.C0J2B, X.InterfaceC489530J1o
    public final void onAttachedToWindow() {
        BdpLogger.i("MiniGameCloudAbility", "mgl--- onAttachedToWindow");
    }

    @Override // X.C0J2B, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public final void onDestroy() {
        super.onDestroy();
        C489900J2z.LIZ().onDestroy();
    }

    @Override // X.C0J2B, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public final void onPause() throws JSONException {
        super.onPause();
        C489900J2z.LIZ().onPause();
        doPause();
    }

    @Override // X.C0J2B, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public final void onResume() throws JSONException {
        super.onResume();
        C489900J2z.LIZ().onResume();
        doResume();
    }

    @Override // X.C0J2B, X.InterfaceC482120Ioh
    public final void miniAppInstallSuccess() {
        super.miniAppInstallSuccess();
        if (this.e) {
            BdpPool.runOnMain(new ARunnableS347S0100000_11(this, 37));
        }
    }

    public final void LJIL() {
        BdpLogger.i("MiniGameCloudAbility", "initCloudGame...");
        IBatManManger iBatManMangerLIZ = C489900J2z.LIZ();
        iBatManMangerLIZ.LJIJJ(this.f, this.l, this.mRootLayout, 1, new C0J28(this, iBatManMangerLIZ));
    }

    @Override // X.C0J2B, com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
    public final void onContinue(int i) {
        super.onContinue(i);
        doResume();
    }

    @Override // X.C0J2B, com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
    public final void onInterrupt(int i) throws JSONException {
        super.onInterrupt(i);
        doPause();
    }

    @Override // X.C0J2B, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        C489540J1p.LIZ(this.g, getAppContext());
    }

    @Override // X.C0J2B, X.InterfaceC489530J1o
    public final void onConfigurationChanged(Configuration configuration) {
        MiniGameLaunchViewService miniGameLaunchViewService = this.mMiniGameLaunchViewService;
        if (miniGameLaunchViewService != null) {
            miniGameLaunchViewService.onConfigurationChanged(configuration);
        }
        ((ScreenOrientationService) getAppContext().getService(ScreenOrientationService.class)).onScreenOrientationChanged();
    }

    @Override // X.C0J2B
    public final void onJsCoreLoadSuccess(TimeMeter timeMeter) {
        super.onJsCoreLoadSuccess(timeMeter);
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).postOnJsc("begin fps monitor task", new C0J2Q(this));
    }

    @Override // X.C0J2B, X.InterfaceC473960IbX
    public final Bitmap getSnapshot(boolean z) {
        TMGRuntime tMGRuntime = this.a;
        if (tMGRuntime == null) {
            return null;
        }
        IMglGameEngineAbility iMglGameEngineAbility = tMGRuntime.LJFF;
        synchronized (this.d) {
            Bitmap bitmap = this.c;
            if (bitmap != null && z) {
                return bitmap.copy(bitmap.getConfig(), true);
            }
            if (!this.b) {
                this.b = true;
                iMglGameEngineAbility.post(new ARunnableS150S0200000_11(this, iMglGameEngineAbility, 1));
            }
            try {
                this.d.wait();
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.MiniGameCloudAbility", "gsn", "java/lang/InterruptedException", ProfileManager.VERSION);
                BdpLogger.e("MiniGameCloudAbility", "getSnapshot", e);
            }
            Bitmap bitmap2 = this.c;
            if (bitmap2 == null) {
                return null;
            }
            return bitmap2.copy(bitmap2.getConfig(), true);
        }
    }

    @Override // X.C0J2B, X.C0J3W
    public final void onWindowSizeChange(int i, int i2) {
        ((JscCoreService) getMiniAppContext().getService(JscCoreService.class)).sendOnWindowResize();
    }

    @Override // X.C0J2B, X.AbstractC484000Irj, X.InterfaceC482120Ioh
    public final void requestAppInfoFail(ErrorCode errorCode, String str) {
        super.requestAppInfoFail(errorCode, str);
        ((AnnouncementService) getAppContext().getService(AnnouncementService.class)).loadAncInfo();
    }

    @Override // X.C0J2B, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public final void onCreate(SchemaInfo schemaInfo, LaunchData launchData) throws InterruptedException {
        super.onCreate(schemaInfo, launchData);
        BdpLogger.d("MiniGameCloudAbility", "onCreate");
        try {
            this.a = (TMGRuntime) ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().getOrThrow();
            BdpPool.runOnMain(new ARunnableS347S0100000_11(this, 1));
            ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).setMiniAppContainerView(this.mRootLayout);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.MiniGameCloudAbility", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("MiniGameCloudAbility", "loadJsRuntime error", th);
            this.g.finish();
        }
    }

    @Override // X.C0J2B
    public final void realFinishApp(int i, int i2) {
        try {
            TMGRuntime tMGRuntime = this.a;
            if (tMGRuntime != null) {
                tMGRuntime.LJFF.pause();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.MiniGameCloudAbility", "rea1fin1app", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("MiniGameCloudAbility", th);
        }
        super.realFinishApp(i, i2);
        if ((!C0J1Y.LJFF(i2) && !C0JTV.LIZIZ()) || !BlankScreenUtil.LIZLLL()) {
            return;
        }
        BdpPool.execute(BdpTask.TaskType.IO, new ARunnableS150S0200000_11(this, Long.valueOf(SystemClock.elapsedRealtime()), 0));
    }

    public C0J27(C484670Iso c484670Iso, FragmentActivity fragmentActivity, ARunnableS148S0000000_11 aRunnableS148S0000000_11, ARunnableS347S0100000_11 aRunnableS347S0100000_11, ARunnableS347S0100000_11 aRunnableS347S0100000_112) {
        super(c484670Iso, fragmentActivity);
        this.d = new Object();
        this.k = Boolean.TRUE;
        BdpLogger.d("MiniGameCloudAbility", "MiniGameCloudAbility() ");
        this.f = c484670Iso;
        this.g = fragmentActivity;
        this.h = aRunnableS148S0000000_11;
        this.i = aRunnableS347S0100000_11;
        this.j = aRunnableS347S0100000_112;
        Lazy<JSONObject> lazy = MiniGameCloudSettings.LIZ;
        C481170InA.LIZ(getMiniAppContext().e.getAppId());
        this.e = TextUtils.equals(HostAppInfoUtil.getInstance().getChannel(), "feature_beta_tmg_cp");
        int i = C482310Ip0.LIZIZ;
        C473260IaP c473260IaP = new C473260IaP("mp_cloud_minigame", c484670Iso, null, null);
        c473260IaP.LIZ.kv("minigame_type", 1);
        c473260IaP.LIZ();
    }
}
