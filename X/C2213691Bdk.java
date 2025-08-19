package X;

import android.app.Application;
import android.content.Intent;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.cast.plugin.dy.plugin.IPluginInstallCallback;
import com.ss.cast.plugin.dy.source.ISourceController;
import com.ss.cast.source.MirrorController;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bdk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2213691Bdk {
    public ISourceController LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public MediaProjection LJIILIIL;
    public Intent LJIILJJIL;
    public long LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public Disposable LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public boolean LJJIIJ;
    public WeakReference<InterfaceC2213791Bdu> LIZ = new WeakReference<>(null);
    public final HashMap<String, Object> LJJI = new HashMap<>();
    public String LJJIFFI = "";
    public final ArrayList<String> LJJII = new ArrayList<>();
    public final ArrayList<HashMap<String, Object>> LJJIII = new ArrayList<>();

    public static MediaProjection LIZ(MediaProjectionManager mediaProjectionManager, Intent intent) {
        if (HeliosOptimize.shouldSkip(102101, mediaProjectionManager)) {
            return mediaProjectionManager.getMediaProjection(-1, intent);
        }
        Object[] objArr = {-1, intent};
        if (HeliosOptimize.shouldSkip(102101, mediaProjectionManager, objArr)) {
            return mediaProjectionManager.getMediaProjection(-1, intent);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(ILandroid/content/Intent;)Landroid/media/projection/MediaProjection;");
        extraInfo.setHashTokenValue(-343877200);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102101, "android/media/projection/MediaProjectionManager", "getMediaProjection", mediaProjectionManager, objArr, "android.media.projection.MediaProjection", extraInfo);
        return resultPreInvoke.isIntercept() ? (MediaProjection) resultPreInvoke.getReturnValue() : mediaProjectionManager.getMediaProjection(-1, intent);
    }

    public static MediaProjection LIZIZ(MediaProjectionManager mediaProjectionManager, Intent intent) {
        if (HeliosOptimize.shouldSkip(102101, mediaProjectionManager)) {
            return mediaProjectionManager.getMediaProjection(-1, intent);
        }
        Object[] objArr = {-1, intent};
        if (HeliosOptimize.shouldSkip(102101, mediaProjectionManager, objArr)) {
            return mediaProjectionManager.getMediaProjection(-1, intent);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(ILandroid/content/Intent;)Landroid/media/projection/MediaProjection;");
        extraInfo.setHashTokenValue(-946688658);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102101, "android/media/projection/MediaProjectionManager", "getMediaProjection", mediaProjectionManager, objArr, "android.media.projection.MediaProjection", extraInfo);
        return resultPreInvoke.isIntercept() ? (MediaProjection) resultPreInvoke.getReturnValue() : mediaProjectionManager.getMediaProjection(-1, intent);
    }

    public final InterfaceC2213791Bdu LIZJ() {
        InterfaceC2213791Bdu interfaceC2213791Bdu = this.LIZ.get();
        if (interfaceC2213791Bdu == null || !interfaceC2213791Bdu.LIZLLL()) {
            return null;
        }
        return interfaceC2213791Bdu;
    }

    public final void LJ(ISourceController iSourceController) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload usb:[");
        sb.append(this.LJIILJJIL);
        sb.append("] proxy:[");
        if (LIZJ() != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(']');
        ALogger.i("BroadcastWiredCast", StringBuilderCache.release(sb));
        LIZLLL(iSourceController, true, null);
    }

    public final void LJFF(int i) {
        InterfaceC2213791Bdu interfaceC2213791BduLIZJ = LIZJ();
        if (interfaceC2213791BduLIZJ != null && !interfaceC2213791BduLIZJ.LJII()) {
            InterfaceC2213791Bdu interfaceC2213791BduLIZJ2 = LIZJ();
            if (interfaceC2213791BduLIZJ2 != null) {
                interfaceC2213791BduLIZJ2.LIZIZ();
                return;
            }
            return;
        }
        InterfaceC2213791Bdu interfaceC2213791BduLIZJ3 = LIZJ();
        if (interfaceC2213791BduLIZJ3 != null) {
            interfaceC2213791BduLIZJ3.LIZ(i, "com.bytedance.android.livesdk.bytecast.WireCastService");
        }
    }

    public final void LJI(Intent data) {
        Application applicationLIZ;
        MirrorController mirrorController;
        MirrorController mirrorController2;
        Intrinsics.checkNotNullParameter(data, "data");
        ALogger.i("BroadcastWirelessCast", "start to cast");
        ALogger.i("BroadcastWirelessCast", "isInstalled:" + this.LIZJ + ", isWirelessSdkInit:" + this.LJ);
        if (!this.LIZJ || !this.LJ || (applicationLIZ = C442650HHg.LIZ()) == null) {
            return;
        }
        try {
            ALogger.i("BroadcastWirelessCast", "start setMediaProjection");
            Object systemService = applicationLIZ.getSystemService("media_projection");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
            MediaProjection mediaProjectionLIZIZ = LIZIZ((MediaProjectionManager) systemService, data);
            this.LJIILIIL = mediaProjectionLIZIZ;
            if (mediaProjectionLIZIZ != null) {
                mediaProjectionLIZIZ.registerCallback(new MediaProjection.Callback() { // from class: X.1Be1
                    @Override // android.media.projection.MediaProjection.Callback
                    public final void onStop() {
                        super.onStop();
                    }
                }, null);
            }
            ALogger.i("BroadcastWirelessCast", "start setMediaProjection:" + this.LJIILIIL);
            ISourceController iSourceController = this.LIZIZ;
            if (iSourceController != null && (mirrorController2 = iSourceController.getMirrorController()) != null) {
                mirrorController2.setMediaProjection(this.LJIILIIL);
            }
            ISourceController iSourceController2 = this.LIZIZ;
            if (iSourceController2 != null && (mirrorController = iSourceController2.getMirrorController()) != null) {
                mirrorController.startMirror("ByteLink");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.byt1.bro5", "rea1tcaswir", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = new StringBuilder("setMediaProjection catch message:");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            sb.append(Unit.INSTANCE);
            ALogger.i("BroadcastWirelessCast", sb.toString());
        }
    }

    public final void LIZLLL(ISourceController iSourceController, boolean z, final IPluginInstallCallback iPluginInstallCallback) {
        if (this.LIZJ) {
            ALogger.i("BroadcastWiredCast", "init ByteCast plugin success, quick install");
            if (iPluginInstallCallback != null) {
                iPluginInstallCallback.onSuccess(null, z);
                return;
            }
            return;
        }
        InterfaceC2213791Bdu interfaceC2213791BduLIZJ = LIZJ();
        if (interfaceC2213791BduLIZJ != null && Intrinsics.areEqual(interfaceC2213791BduLIZJ.LJFF(), Boolean.FALSE)) {
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        iSourceController.installAndLoaded(z, new IPluginInstallCallback() { // from class: X.1Bdt
            @Override // com.ss.cast.plugin.dy.plugin.IPluginInstallCallback
            public final void onSuccess(String str, boolean z2) {
                String str2;
                this.LIZ.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init ByteCast plugin success, ");
                if (z2) {
                    str2 = "just preload";
                } else {
                    str2 = "start initSdk";
                }
                sb.append(str2);
                ALogger.i("BroadcastWiredCast", StringBuilderCache.release(sb));
                this.LIZ.LIZJ = true;
                IPluginInstallCallback iPluginInstallCallback2 = iPluginInstallCallback;
                if (iPluginInstallCallback2 != null) {
                    iPluginInstallCallback2.onSuccess(str, z2);
                }
                String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                this.LIZ.getClass();
                C2213691Bdk.LJII("plugin", "plugin_install", "success", strValueOf);
            }

            @Override // com.ss.cast.plugin.dy.plugin.IPluginInstallCallback
            public final void onFailed(String str, boolean z2, int i) {
                String str2;
                this.LIZ.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init ByteCast plugin fail[");
                sb.append(i);
                sb.append("], ");
                if (z2) {
                    str2 = "just preload";
                } else {
                    str2 = "start initSdk";
                }
                sb.append(str2);
                ALogger.i("BroadcastWiredCast", StringBuilderCache.release(sb));
                this.LIZ.LIZJ = false;
                IPluginInstallCallback iPluginInstallCallback2 = iPluginInstallCallback;
                if (iPluginInstallCallback2 != null) {
                    iPluginInstallCallback2.onFailed(str, z2, i);
                }
                String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                this.LIZ.getClass();
                C2213691Bdk.LJII("plugin", "plugin_install", "fail", strValueOf);
            }
        });
    }

    public static void LJII(String str, String str2, String str3, String str4) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", str);
        linkedHashMap.put("action_name", str2);
        linkedHashMap.put("result", str3);
        linkedHashMap.put("time_stamp", String.valueOf(SystemClock.elapsedRealtime()));
        if ("wireless".equals(str)) {
            linkedHashMap.put("version", "new");
        }
        linkedHashMap.put("duration", str4);
        C2359291HGy.LIZLLL().sendLog("livesdk_cast_screen", linkedHashMap, new Object[0]);
    }
}
