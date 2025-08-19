package X;

import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.media.projection.MediaProjection;
import android.os.SystemClock;
import com.byted.cast.common.api.IConnectListener;
import com.byted.cast.common.api.MirrorInfo;
import com.byted.cast.common.api.inner.ConnectCode;
import com.byted.cast.common.source.IMirrorListener;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.source.Statistics;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.cast.plugin.dy.source.ISourceController;
import com.ss.cast.source.MirrorController;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1Bdg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2213651Bdg implements IMirrorListener {
    public final /* synthetic */ C2213691Bdk LIZ;
    public final /* synthetic */ ISourceController LIZIZ;

    public static void LIZ(MediaProjection mediaProjection) {
        if (HeliosOptimize.shouldSkip(102102, mediaProjection)) {
            mediaProjection.stop();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102102, mediaProjection, objArr)) {
            mediaProjection.stop();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-1120578113);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102102, "android/media/projection/MediaProjection", "stop", mediaProjection, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        mediaProjection.stop();
    }

    @Override // com.byted.cast.common.api.IConnectListener
    public final /* synthetic */ void onConnectFailed(ServiceInfo serviceInfo, int i, String str) {
        IConnectListener.CC.$default$onConnectFailed(this, serviceInfo, i, str);
    }

    @Override // com.byted.cast.common.api.IConnectListener
    public final /* synthetic */ void onConnected(ServiceInfo serviceInfo) {
        IConnectListener.CC.$default$onConnected(this, serviceInfo);
    }

    @Override // com.byted.cast.common.api.IConnectListener
    public final /* synthetic */ void onConnecting(ServiceInfo serviceInfo) {
        IConnectListener.CC.$default$onConnecting(this, serviceInfo);
    }

    @Override // com.byted.cast.common.api.IConnectListener
    public final /* synthetic */ void onDisconnected(ServiceInfo serviceInfo, int i, String str) {
        IConnectListener.CC.$default$onDisconnected(this, serviceInfo, i, str);
    }

    @Override // com.byted.cast.common.api.IConnectListener
    public final /* synthetic */ void onDisconnecting(ServiceInfo serviceInfo) {
        IConnectListener.CC.$default$onDisconnecting(this, serviceInfo);
    }

    @Override // com.byted.cast.common.source.IMirrorListener
    public final void onInfo(int i, int i2, int i3, String str) {
    }

    @Override // com.byted.cast.common.api.IConnectListener
    public final /* synthetic */ void onInfo(ServiceInfo serviceInfo, int i, String str) {
        IConnectListener.CC.$default$onInfo(this, serviceInfo, i, str);
    }

    @Override // com.byted.cast.common.source.IMirrorListener
    public final boolean onInvite(String str, int i) {
        return false;
    }

    @Override // com.byted.cast.common.source.IMirrorListener
    public final /* synthetic */ boolean onInvite(String str, int i, String str2) {
        return IMirrorListener.CC.$default$onInvite(this, str, i, str2);
    }

    @Override // com.byted.cast.common.source.IMirrorListener
    public final void onMirrorModeChange(int i) {
    }

    @Override // com.byted.cast.common.source.IMirrorListener
    public final void onStart(int i) {
    }

    @Override // com.byted.cast.common.source.IMirrorListener
    public final boolean onStartMirrorAuthorization() {
        return false;
    }

    @Override // com.byted.cast.common.source.IMirrorListener
    public final void onStatistics(Statistics stat) {
        Intrinsics.checkNotNullParameter(stat, "stat");
    }

    @Override // com.byted.cast.common.source.IMirrorListener
    public final void onStop(int i) {
    }

    public C2213651Bdg(C2213691Bdk c2213691Bdk, ISourceController iSourceController) {
        this.LIZ = c2213691Bdk;
        this.LIZIZ = iSourceController;
    }

    @Override // com.byted.cast.common.api.IConnectListener
    public final void onConnect(ServiceInfo serviceInfo, int i) {
        Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
        String str = serviceInfo.protocols;
        if (str == "UsbSource") {
            this.LIZ.LJFF = true;
            ALogger.i("BroadcastWiredCast", "IMirrorListener onConnect");
            ToastUtil.showDebugToast("Android有线已连接");
            MirrorInfo mirrorInfo = new MirrorInfo();
            mirrorInfo.setVirtualDisplayWidth(serviceInfo.width);
            mirrorInfo.setVirtualDisplayHeight(serviceInfo.height);
            mirrorInfo.setVideoSrc(0);
            ServiceInfo serviceInfo2 = new ServiceInfo();
            serviceInfo2.portMirror = 3342;
            mirrorInfo.setServiceInfo(serviceInfo2);
            MirrorController mirrorController = this.LIZIZ.getMirrorController();
            if (mirrorController != null) {
                mirrorController.setMirrorInfo(mirrorInfo);
            }
            C2213691Bdk c2213691Bdk = this.LIZ;
            c2213691Bdk.LJIIIIZZ = true;
            if (c2213691Bdk.LJIIJ) {
                ToastUtil.centerToast("请先取消无线投屏，再进行有线投屏");
                return;
            }
            c2213691Bdk.LJFF(10011);
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.LIZ.LJIILLIIL);
            this.LIZ.getClass();
            C2213691Bdk.LJII("wired", "wired_usb_drive_onconnect", "", strValueOf);
            return;
        }
        if (str == "ByteLink") {
            C2213691Bdk c2213691Bdk2 = this.LIZ;
            c2213691Bdk2.LJI = true;
            c2213691Bdk2.LJIIJ = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onConnect: serviceInfo:");
            sb.append(serviceInfo);
            sb.append(", extra:");
            sb.append(i);
            ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb));
            ToastUtil.showDebugToast("Android无线已连接");
            InterfaceC2213791Bdu interfaceC2213791BduLIZJ = this.LIZ.LIZJ();
            if (interfaceC2213791BduLIZJ != null) {
                interfaceC2213791BduLIZJ.LJ("connected");
            }
            C2213691Bdk c2213691Bdk3 = this.LIZ;
            if (!c2213691Bdk3.LJIL) {
                String strValueOf2 = String.valueOf(SystemClock.elapsedRealtime() - this.LIZ.LJIILL);
                this.LIZ.getClass();
                C2213691Bdk.LJII("wireless", "wireless_onconnect", "", strValueOf2);
                this.LIZ.LJIIIZ = true;
                return;
            }
            String str2 = serviceInfo.name;
            if (str2 != null) {
                c2213691Bdk3.LJJIFFI = str2;
            }
            String strValueOf3 = String.valueOf(SystemClock.elapsedRealtime() - this.LIZ.LJIJ);
            this.LIZ.getClass();
            C2213691Bdk.LJII("browse", "browse_onconnect", "", strValueOf3);
            this.LIZ.LJJ = true;
        }
    }

    @Override // com.byted.cast.common.source.IMirrorListener, com.byted.cast.common.api.IConnectListener
    public final void onError(ServiceInfo serviceInfo, int i, String str) {
        String str2;
        String strValueOf;
        IMirrorListener.CC.$default$onError(this, serviceInfo, i, str);
        String str3 = null;
        if (serviceInfo != null) {
            str2 = serviceInfo.protocols;
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, "UsbSource")) {
            String strValueOf2 = String.valueOf(SystemClock.elapsedRealtime() - this.LIZ.LJIILLIIL);
            C2213691Bdk c2213691Bdk = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            c2213691Bdk.getClass();
            C2213691Bdk.LJII("wired", "wired_onerror", strRelease, strValueOf2);
            return;
        }
        if (serviceInfo != null) {
            str3 = serviceInfo.protocols;
        }
        if (!Intrinsics.areEqual(str3, "ByteLink")) {
            return;
        }
        if (!this.LIZ.LJIL) {
            strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.LIZ.LJIILL);
        } else {
            strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.LIZ.LJIJ);
        }
        if (!this.LIZ.LJIL) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(i);
            C2213691Bdk.LJII("wireless", "wireless_onerror", StringBuilderCache.release(sb2), strValueOf);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("");
        sb3.append(i);
        C2213691Bdk.LJII("browse", "browse_onerror", StringBuilderCache.release(sb3), strValueOf);
    }

    @Override // com.byted.cast.common.api.IConnectListener
    public final void onDisconnect(ServiceInfo serviceInfo, int i, int i2) throws JSONException {
        String strValueOf;
        Application applicationLIZ;
        Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
        String str = serviceInfo.protocols;
        if (str == "UsbSource") {
            this.LIZ.LJFF = false;
            ALogger.i("BroadcastWiredCast", "IMirrorListener onDisconnect");
            String strRelease = "断开连接";
            if (i == ConnectCode.CONNECT_ERROR_KICK_OUT) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("断开连接");
                sb.append("：sink端退出");
                strRelease = StringBuilderCache.release(sb);
            } else if (i == ConnectCode.CONNECT_ERROR_IO) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("断开连接");
                sb2.append("：有线拔出");
                strRelease = StringBuilderCache.release(sb2);
            }
            ToastUtil.showDebugToast(strRelease);
            MirrorController mirrorController = this.LIZIZ.getMirrorController();
            if (mirrorController != null) {
                mirrorController.stopMirror("UsbSource");
            }
            MediaProjection mediaProjection = this.LIZ.LJIILIIL;
            if (mediaProjection != null) {
                LIZ(mediaProjection);
            }
            C2213691Bdk c2213691Bdk = this.LIZ;
            Application applicationLIZ2 = C442650HHg.LIZ();
            if (applicationLIZ2 != null) {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(applicationLIZ2, "com.bytedance.android.livesdk.bytecast.WireCastService"));
                try {
                    applicationLIZ2.stopService(intent);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.byt1.bro5", "relser", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (c2213691Bdk.LIZJ() == null) {
                    ALogger.i("BroadcastWiredCast", "stop the cast service");
                    ISourceController iSourceController = c2213691Bdk.LIZIZ;
                    if (iSourceController != null) {
                        iSourceController.deInit();
                    }
                    c2213691Bdk.LIZLLL = false;
                    c2213691Bdk.LJIILJJIL = null;
                }
            }
            C2213691Bdk c2213691Bdk2 = this.LIZ;
            c2213691Bdk2.LJIIIIZZ = false;
            c2213691Bdk2.LJII = false;
            String strValueOf2 = String.valueOf(SystemClock.elapsedRealtime() - this.LIZ.LJIILLIIL);
            C2213691Bdk c2213691Bdk3 = this.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("");
            sb3.append(i2);
            String strRelease2 = StringBuilderCache.release(sb3);
            c2213691Bdk3.getClass();
            C2213691Bdk.LJII("wired", "wired_ondisconnect", strRelease2, strValueOf2);
            return;
        }
        if (str == "ByteLink") {
            C2213691Bdk c2213691Bdk4 = this.LIZ;
            c2213691Bdk4.LJI = false;
            c2213691Bdk4.LJIIJ = false;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("onDisconnect: serviceInfo:");
            sb4.append(serviceInfo);
            sb4.append(", what:");
            sb4.append(i);
            sb4.append(", extra:");
            sb4.append(i2);
            ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb4));
            if (i == 211005) {
                ToastUtil.showDebugToast("断开连接：sink端退出");
            }
            if (!this.LIZ.LJIL) {
                strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.LIZ.LJIILL);
            } else {
                strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.LIZ.LJIJ);
            }
            if (i2 != 10022007) {
                Application applicationLIZ3 = C442650HHg.LIZ();
                C2213691Bdk c2213691Bdk5 = this.LIZ;
                if (c2213691Bdk5.LJIL) {
                    c2213691Bdk5.LJJIFFI = "";
                    ISourceController iSourceController2 = c2213691Bdk5.LIZIZ;
                    if (iSourceController2 != null) {
                        iSourceController2.stopBrowse();
                    }
                }
                if (applicationLIZ3 != null && !NetworkUtils.LJFF(applicationLIZ3)) {
                    InterfaceC2213791Bdu interfaceC2213791BduLIZJ = this.LIZ.LIZJ();
                    if (interfaceC2213791BduLIZJ != null) {
                        interfaceC2213791BduLIZJ.LJ("error");
                    }
                    this.LIZ.getClass();
                    C2213691Bdk.LJII("wireless", "wireless_ondisconnect", "passive_disconnect_not_wifi", strValueOf);
                } else {
                    C2213691Bdk c2213691Bdk6 = this.LIZ;
                    boolean z = c2213691Bdk6.LJIL;
                    if (!z && !c2213691Bdk6.LJIIJJI) {
                        InterfaceC2213791Bdu interfaceC2213791BduLIZJ2 = c2213691Bdk6.LIZJ();
                        if (interfaceC2213791BduLIZJ2 != null) {
                            interfaceC2213791BduLIZJ2.LJ("error_different_network");
                        }
                        if (!this.LIZ.LJIL) {
                            C2213691Bdk.LJII("wireless", "wireless_ondisconnect", "passive_disconnect_different_wifi", strValueOf);
                        } else {
                            C2213691Bdk.LJII("browse", "browse_ondisconnect", "passive_disconnect_different_wifi", strValueOf);
                        }
                    } else if (!z) {
                        InterfaceC2213791Bdu interfaceC2213791BduLIZJ3 = c2213691Bdk6.LIZJ();
                        if (interfaceC2213791BduLIZJ3 != null) {
                            interfaceC2213791BduLIZJ3.LJ("error");
                        }
                        C2213691Bdk c2213691Bdk7 = this.LIZ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("passive_disconnect_");
                        sb5.append(i2);
                        String strRelease3 = StringBuilderCache.release(sb5);
                        c2213691Bdk7.getClass();
                        C2213691Bdk.LJII("wireless", "wireless_ondisconnect", strRelease3, strValueOf);
                    } else {
                        InterfaceC2213791Bdu interfaceC2213791BduLIZJ4 = c2213691Bdk6.LIZJ();
                        if (interfaceC2213791BduLIZJ4 != null) {
                            interfaceC2213791BduLIZJ4.LJ("error_browse");
                        }
                        C2213691Bdk c2213691Bdk8 = this.LIZ;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("passive_disconnect_");
                        sb6.append(i2);
                        String strRelease4 = StringBuilderCache.release(sb6);
                        c2213691Bdk8.getClass();
                        C2213691Bdk.LJII("browse", "browse_ondisconnect", strRelease4, strValueOf);
                    }
                }
            } else if (!this.LIZ.LJIL) {
                C2213691Bdk.LJII("wireless", "wireless_ondisconnect", "self_stop", strValueOf);
            } else {
                C2213691Bdk.LJII("browse", "browse_ondisconnect", "self_stop", strValueOf);
            }
            MediaProjection mediaProjection2 = this.LIZ.LJIILIIL;
            if (mediaProjection2 != null) {
                LIZ(mediaProjection2);
            }
            C2213691Bdk c2213691Bdk9 = this.LIZ;
            if (c2213691Bdk9.LJIL) {
                ISourceController iSourceController3 = c2213691Bdk9.LIZIZ;
                if (iSourceController3 != null) {
                    iSourceController3.stopBrowse();
                }
                C2213691Bdk c2213691Bdk10 = this.LIZ;
                c2213691Bdk10.LJIL = false;
                c2213691Bdk10.LJJ = false;
                c2213691Bdk10.LJJIIJ = false;
            } else {
                c2213691Bdk9.LJIIIZ = false;
            }
            C2213691Bdk c2213691Bdk11 = this.LIZ;
            if (!c2213691Bdk11.LJI && !c2213691Bdk11.LJIIIZ && !c2213691Bdk11.LJIIJ && !c2213691Bdk11.LJIL && !c2213691Bdk11.LJJ && (applicationLIZ = C442650HHg.LIZ()) != null) {
                Intent intent2 = new Intent();
                intent2.setComponent(new ComponentName(applicationLIZ, "com.bytedance.android.livesdk.bytecast.WireCastService"));
                try {
                    applicationLIZ.stopService(intent2);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.byt1.bro5", "relwir", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (c2213691Bdk11.LIZJ() == null) {
                    ALogger.i("BroadcastWirelessCast", "stop the cast service");
                    ISourceController iSourceController4 = c2213691Bdk11.LIZIZ;
                    if (iSourceController4 != null) {
                        iSourceController4.deInit();
                    }
                    c2213691Bdk11.LJ = false;
                }
            }
        }
    }

    @Override // com.byted.cast.common.source.IMirrorListener
    public final void onError(int i, int i2, int i3, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMirrorListener onError: id:");
        sb.append(i);
        sb.append(", what:");
        sb.append(i2);
        sb.append(", extra:");
        sb.append(i3);
        sb.append(", msg:");
        sb.append(msg);
        ALogger.i("BroadcastWiredCast", StringBuilderCache.release(sb));
    }
}
