package X;

import android.content.Intent;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.SystemClock;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.cast.plugin.dy.plugin.IPluginInstallCallback;
import com.ss.cast.plugin.dy.source.ISourceController;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bdn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2213721Bdn {
    public WeakReference<InterfaceC2213791Bdu> LIZ = new WeakReference<>(null);
    public ISourceController LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public MediaProjection LJII;
    public Intent LJIIIIZZ;
    public long LJIIIZ;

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
        extraInfo.setHashTokenValue(-828206496);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102101, "android/media/projection/MediaProjectionManager", "getMediaProjection", mediaProjectionManager, objArr, "android.media.projection.MediaProjection", extraInfo);
        return resultPreInvoke.isIntercept() ? (MediaProjection) resultPreInvoke.getReturnValue() : mediaProjectionManager.getMediaProjection(-1, intent);
    }

    public final InterfaceC2213791Bdu LIZIZ() {
        InterfaceC2213791Bdu interfaceC2213791Bdu = this.LIZ.get();
        if (interfaceC2213791Bdu == null || !interfaceC2213791Bdu.LIZLLL()) {
            return null;
        }
        return interfaceC2213791Bdu;
    }

    public final void LIZLLL() {
        if (C21287218Cd.LIZ.getValue().booleanValue()) {
            InterfaceC2213791Bdu interfaceC2213791BduLIZIZ = LIZIZ();
            if (interfaceC2213791BduLIZIZ != null) {
                interfaceC2213791BduLIZIZ.LIZJ(10011);
                return;
            }
            return;
        }
        InterfaceC2213791Bdu interfaceC2213791BduLIZIZ2 = LIZIZ();
        if (interfaceC2213791BduLIZIZ2 != null && !interfaceC2213791BduLIZIZ2.LJII()) {
            InterfaceC2213791Bdu interfaceC2213791BduLIZIZ3 = LIZIZ();
            if (interfaceC2213791BduLIZIZ3 != null) {
                interfaceC2213791BduLIZIZ3.LIZIZ();
                return;
            }
            return;
        }
        InterfaceC2213791Bdu interfaceC2213791BduLIZIZ4 = LIZIZ();
        if (interfaceC2213791BduLIZIZ4 == null) {
            return;
        }
        interfaceC2213791BduLIZIZ4.LIZ(10011, "com.bytedance.android.livesdk.bytecast.WireCastService");
    }

    public final void LIZJ(ISourceController iSourceController, boolean z, final IPluginInstallCallback iPluginInstallCallback) {
        if (LivePluginProperties.LJJIJIIJIL.LIZ().booleanValue()) {
            ALogger.i("BroadcastWiredCast", "init ByteCast plugin success, quick install");
            this.LIZJ = true;
            if (iPluginInstallCallback != null) {
                iPluginInstallCallback.onSuccess(null, z);
                return;
            }
            return;
        }
        InterfaceC2213791Bdu interfaceC2213791BduLIZIZ = LIZIZ();
        if (interfaceC2213791BduLIZIZ != null && Intrinsics.areEqual(interfaceC2213791BduLIZIZ.LJFF(), Boolean.FALSE)) {
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        iSourceController.installAndLoaded(z, new IPluginInstallCallback() { // from class: X.1Bdp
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
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LJJIJIIJIL;
                Boolean bool = Boolean.TRUE;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, bool);
                IPluginInstallCallback iPluginInstallCallback2 = iPluginInstallCallback;
                if (iPluginInstallCallback2 != null) {
                    iPluginInstallCallback2.onSuccess(str, z2);
                }
                String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                this.LIZ.getClass();
                C2213721Bdn.LJ("plugin", "plugin_install", "success", strValueOf);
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
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LJJIJIIJIL;
                Boolean bool = Boolean.FALSE;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, bool);
                IPluginInstallCallback iPluginInstallCallback2 = iPluginInstallCallback;
                if (iPluginInstallCallback2 != null) {
                    iPluginInstallCallback2.onFailed(str, z2, i);
                }
                String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                this.LIZ.getClass();
                C2213721Bdn.LJ("plugin", "plugin_install", "fail", strValueOf);
            }
        });
    }

    public static void LJ(String str, String str2, String str3, String str4) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", str);
        linkedHashMap.put("action_name", str2);
        linkedHashMap.put("result", str3);
        linkedHashMap.put("time_stamp", String.valueOf(SystemClock.elapsedRealtime()));
        linkedHashMap.put("duration", str4);
        C2359291HGy.LIZLLL().sendLog("livesdk_cast_screen", linkedHashMap, new Object[0]);
    }
}
