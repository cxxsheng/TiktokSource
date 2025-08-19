package X;

import android.content.Context;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.feed.experiments.LiveSROptSetting;
import com.ss.android.ugc.aweme.live.ILivePluginApi;
import com.ss.android.ugc.aweme.live.experiment.LiveFeedPluginCallOpt;
import com.ss.android.ugc.aweme.live.experiment.LivePluginOpt;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dmj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2270221Dmj implements InterfaceC2329571G0q {
    public static final C2270221Dmj LIZ = new C2270221Dmj();
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static volatile ILivePluginApi LJFF;
    public static volatile boolean LJI;

    @Override // X.InterfaceC2329571G0q
    public final boolean hasPluginLoaded() {
        if (LJFF == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2329571G0q
    public final boolean LIZIZ() {
        Lazy lazy = LiveSROptSetting.LIZ;
        return ((Boolean) LiveSROptSetting.LIZ.getValue()).booleanValue();
    }

    public final ILivePluginApi LJIIIZ() {
        ILivePluginApi iLivePluginApi = LJFF;
        if (iLivePluginApi == null) {
            return LJIIJ();
        }
        return iLivePluginApi;
    }

    @Override // X.InterfaceC2329571G0q
    public final void registerResourceFinder() {
        ILivePluginApi iLivePluginApiLJIIIZ = LJIIIZ();
        if (iLivePluginApiLJIIIZ != null) {
            iLivePluginApiLJIIIZ.registerResourceFinder();
        }
    }

    @Override // X.InterfaceC2329571G0q
    public final void LJI() {
        if (!hasPluginInstalled() || hasPluginLoaded() || LJI) {
            return;
        }
        LJI = true;
        Task.callInBackground(new Callable() { // from class: X.1Dmk
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C2270221Dmj.LIZ.LJIIIZ();
                C2270221Dmj.LJI = false;
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC2329571G0q
    public final boolean LIZJ() {
        if (((Boolean) LivePluginOpt.LIZ.getValue()).booleanValue() && LJ) {
            C1EWD.LIZJ(3, "LivePluginProxy", "checkAndInitPlugin use cache");
            return true;
        }
        if (LJIIJ() != null) {
            LJ = true;
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2329571G0q
    public final boolean LJII() {
        boolean z;
        boolean z2;
        if (((Boolean) LivePluginOpt.LIZ.getValue()).booleanValue() && LIZIZ && LIZJ && LIZLLL) {
            C1EWD.LIZJ(3, "LivePluginProxy", "hasPluginInstalled use cache   V2");
            return true;
        }
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        boolean zCheckPluginInstalledV2 = iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalledV2("m.l.live.plugin");
        boolean zCheckPluginInstalledV22 = iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalledV2("m.l.plugin.veffect_engine");
        boolean zCheckPluginInstalledV23 = iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalledV2("com.ss.android.live.broadcast");
        boolean zCheckPluginInstalledV24 = iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalledV2("m.l.plugin.vebase_plugin");
        if (!zCheckPluginInstalledV2) {
            C1EWD.LIZJ(4, "LivePluginProxy", "live plugin not installed  V2!!");
        }
        if (!zCheckPluginInstalledV22) {
            C1EWD.LIZJ(4, "LivePluginProxy", "veffect plugin not installed  V2!!");
        }
        if (!zCheckPluginInstalledV24) {
            C1EWD.LIZJ(4, "LivePluginProxy", "vebase plugin not installed  V2!!");
        }
        if (C182100gC.LIZ() && !zCheckPluginInstalledV23) {
            C1EWD.LIZJ(4, "LivePluginProxy", "broadcast plugin not installed  V2!!");
        }
        LIZIZ = zCheckPluginInstalledV2;
        LIZJ = zCheckPluginInstalledV22;
        LIZLLL = zCheckPluginInstalledV24;
        if (C182100gC.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("return  ");
            if (zCheckPluginInstalledV2 && zCheckPluginInstalledV22 && zCheckPluginInstalledV24 && zCheckPluginInstalledV23) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb.append(z2);
            sb.append("   V2");
            C1EWD.LIZJ(4, "LivePluginProxy", StringBuilderCache.release(sb));
            if (zCheckPluginInstalledV2 && zCheckPluginInstalledV22 && zCheckPluginInstalledV24 && zCheckPluginInstalledV23) {
                return true;
            }
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("return  ");
        if (zCheckPluginInstalledV2 && zCheckPluginInstalledV22 && zCheckPluginInstalledV24) {
            z = true;
        } else {
            z = false;
        }
        sb2.append(z);
        sb2.append("   V2");
        C1EWD.LIZJ(4, "LivePluginProxy", StringBuilderCache.release(sb2));
        if (zCheckPluginInstalledV2 && zCheckPluginInstalledV22 && zCheckPluginInstalledV24) {
            return true;
        }
        return false;
    }

    public final synchronized ILivePluginApi LJIIJ() {
        if (((Boolean) LiveFeedPluginCallOpt.LIZ.getValue()).booleanValue() && LJFF != null) {
            return LJFF;
        }
        if (!hasPluginInstalled()) {
            C1EWD.LIZJ(4, "LivePluginProxy", "hasPluginInstalled: false");
            return null;
        }
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (!iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginLoaded("m.l.live.plugin")) {
            iPluginServiceCreateIPluginServicebyMonsterPlugin.preload("m.l.live.plugin");
            C1EWD.LIZJ(4, "LivePluginProxy", "liveplugin not loaded, preload");
        }
        if (!iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginLoaded("m.l.plugin.veffect_engine")) {
            iPluginServiceCreateIPluginServicebyMonsterPlugin.preload("m.l.plugin.veffect_engine");
            C1EWD.LIZJ(4, "LivePluginProxy", "veffect not loaded, preload");
        }
        if (!iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginLoaded("m.l.plugin.vebase_plugin")) {
            iPluginServiceCreateIPluginServicebyMonsterPlugin.preload("m.l.plugin.vebase_plugin");
            C1EWD.LIZJ(4, "LivePluginProxy", "vebase not loaded, preload");
        }
        if (C182100gC.LIZ() && !iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginLoaded("com.ss.android.live.broadcast")) {
            iPluginServiceCreateIPluginServicebyMonsterPlugin.preload("com.ss.android.live.broadcast");
            C1EWD.LIZJ(4, "LivePluginProxy", "broadcast not loaded, preload");
        }
        if (!iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginLoaded("m.l.plugin.veffect_engine")) {
            C1EWD.LIZJ(6, "LivePluginProxy", "veffect not loaded, return null!!!");
            return null;
        }
        if (!iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginLoaded("m.l.plugin.vebase_plugin")) {
            C1EWD.LIZJ(6, "LivePluginProxy", "vebase not loaded, return null!!!");
            return null;
        }
        if (C182100gC.LIZ() && !iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginLoaded("com.ss.android.live.broadcast")) {
            C1EWD.LIZJ(6, "LivePluginProxy", "broadcast not loaded, return null!!!");
            return null;
        }
        if (LJFF == null) {
            try {
                Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.live.plugin.LivePluginImpl").newInstance();
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.ss.android.ugc.aweme.live.ILivePluginApi");
                LJFF = (ILivePluginApi) objNewInstance;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.plu.liv427", "grea1livapiimp", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return LJFF;
    }

    @Override // X.InterfaceC2329571G0q
    public final boolean hasPluginInstalled() {
        boolean z;
        boolean z2;
        boolean z3;
        if (((Boolean) LivePluginOpt.LIZ.getValue()).booleanValue() && LIZIZ && LIZJ && LIZLLL) {
            C1EWD.LIZJ(3, "LivePluginProxy", "hasPluginInstalled use cache");
            C1EWD.LIZJ(3, "LivePluginEnterOpt_", "hasPluginInstalled use cache");
            return true;
        }
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        boolean zCheckPluginInstalled = iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("m.l.live.plugin");
        boolean zCheckPluginInstalled2 = iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("m.l.plugin.veffect_engine");
        boolean zCheckPluginInstalled3 = iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("com.ss.android.live.broadcast");
        boolean zCheckPluginInstalled4 = iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("m.l.plugin.vebase_plugin");
        if (!zCheckPluginInstalled) {
            C1EWD.LIZJ(4, "LivePluginProxy", "live plugin not installed!!");
        }
        if (!zCheckPluginInstalled2) {
            C1EWD.LIZJ(4, "LivePluginProxy", "veffect plugin not installed!!");
        }
        if (!zCheckPluginInstalled4) {
            C1EWD.LIZJ(4, "LivePluginProxy", "vebase plugin not installed!!");
        }
        if (C182100gC.LIZ() && !zCheckPluginInstalled3) {
            C1EWD.LIZJ(4, "LivePluginProxy", "broadcast plugin not installed!!");
        }
        LIZIZ = zCheckPluginInstalled;
        LIZJ = zCheckPluginInstalled2;
        LIZLLL = zCheckPluginInstalled4;
        if (C182100gC.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("return  ");
            if (zCheckPluginInstalled && zCheckPluginInstalled2 && zCheckPluginInstalled4 && zCheckPluginInstalled3) {
                z3 = true;
            } else {
                z3 = false;
            }
            sb.append(z3);
            C1EWD.LIZJ(4, "LivePluginProxy", StringBuilderCache.release(sb));
            if (zCheckPluginInstalled && zCheckPluginInstalled2 && zCheckPluginInstalled4 && zCheckPluginInstalled3) {
                return true;
            }
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("return  ");
        if (zCheckPluginInstalled && zCheckPluginInstalled2 && zCheckPluginInstalled4) {
            z = true;
        } else {
            z = false;
        }
        sb2.append(z);
        C1EWD.LIZJ(4, "LivePluginProxy", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("hasPluginInstalled return  ");
        if (zCheckPluginInstalled && zCheckPluginInstalled2 && zCheckPluginInstalled4) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb3.append(z2);
        C1EWD.LIZJ(3, "LivePluginEnterOpt_", StringBuilderCache.release(sb3));
        if (zCheckPluginInstalled && zCheckPluginInstalled2 && zCheckPluginInstalled4) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2329571G0q
    public final void LIZLLL(C1281390jLC snapShot) {
        Intrinsics.checkNotNullParameter(snapShot, "snapShot");
        OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsEnter(new String[]{"m.l.live.plugin"}, snapShot, hasPluginLoaded());
    }

    @Override // X.InterfaceC2329571G0q
    public final boolean LIZ(Context context) {
        Lazy lazy = ServiceCache.LIZ;
        if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService() != null) {
            return true;
        }
        C1EWD.LIZJ(4, "LivePluginProxy", "live plugin unInstalled");
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f115292).show();
        return false;
    }

    @Override // X.InterfaceC2329571G0q
    public final void LJ(InterfaceC2270331Dmu listener, C1281390jLC c1281390jLC) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJIIIIZZ(c1281390jLC, null, listener, 0, new String[0]);
    }

    @Override // X.InterfaceC2329571G0q
    public final void LJFF(InterfaceC2270251Dmm interfaceC2270251Dmm, InterfaceC2270331Dmu pluginListener, int i, String[] depends) {
        Intrinsics.checkNotNullParameter(pluginListener, "pluginListener");
        Intrinsics.checkNotNullParameter(depends, "depends");
        LJIIIIZZ(null, interfaceC2270251Dmm, pluginListener, i, depends);
    }

    public static void LJIIIIZZ(C1281390jLC c1281390jLC, final InterfaceC2270251Dmm interfaceC2270251Dmm, final InterfaceC2270331Dmu interfaceC2270331Dmu, int i, String[] strArr) {
        boolean z = false;
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
        for (String str : strArr) {
            c2219431Bn0.LIZIZ(str);
        }
        if (i == 2) {
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.lit4", "enalitlivpre", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (SettingsManager.getInstance().getBooleanValue("lite_live_plugin_custom_dialog_setting", true)) {
                c2219431Bn0.LJFF = true;
                c2219431Bn0.LJI = true;
            }
        }
        if (C182100gC.LIZ()) {
            c2219431Bn0.LIZIZ("com.ss.android.live.broadcast");
        }
        c2219431Bn0.LIZIZ("m.l.plugin.veffect_engine");
        c2219431Bn0.LIZIZ("m.l.plugin.vebase_plugin");
        c2219431Bn0.LIZIZ = "m.l.live.plugin";
        if (i > 0) {
            z = true;
        }
        c2219431Bn0.LIZJ = z;
        if (c1281390jLC != null) {
            c2219431Bn0.LJ = c1281390jLC;
        }
        c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: X.1Dmt
            @Override // X.InterfaceC789150Uqk
            public final void onFailed(String str2, boolean z2) {
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onFailedInMainThread(String str2, boolean z2, int i2) {
                C789140Uqj.LIZ(this, str2, z2, i2);
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onSuccessInMainThread(String str2, boolean z2) {
                C789140Uqj.LIZIZ(this, str2, z2);
            }

            @Override // X.InterfaceC789150Uqk
            public final void onSuccess(String str2, boolean z2) {
                interfaceC2270331Dmu.onSuccess();
            }

            @Override // X.InterfaceC789150Uqk
            public final void onFailed(String str2, boolean z2, int i2) {
                interfaceC2270331Dmu.onFail(i2);
            }
        };
        c2219431Bn0.LJIIIZ = new InterfaceC1301440jrX() { // from class: X.1Dml
            @Override // X.InterfaceC1301440jrX
            public final void onDownloadProgressUpdate(int i2) {
                InterfaceC2270251Dmm interfaceC2270251Dmm2 = interfaceC2270251Dmm;
                if (interfaceC2270251Dmm2 != null) {
                    interfaceC2270251Dmm2.onDownloadProgressUpdate(i2);
                }
            }
        };
        iPluginServiceCreateIPluginServicebyMonsterPlugin.install(new C2219421Bmz(c2219431Bn0));
    }
}
