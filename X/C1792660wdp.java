package X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.hardware.Camera;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.location.LocationListener;
import android.location.LocationManager;
import android.media.AudioRecord;
import android.media.MediaRecorder;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.webkit.CookieManager;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.audio.IPrivacyAudio;
import com.byted.mgl.merge.service.api.privacy.camera.IPrivacyCamera;
import com.byted.mgl.merge.service.api.privacy.clipboard.IPrivacyClipboard;
import com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo;
import com.byted.mgl.merge.service.api.privacy.installer.IPrivacyInstaller;
import com.byted.mgl.merge.service.api.privacy.location.IPrivacyLocation;
import com.byted.mgl.merge.service.api.privacy.media.IPrivacyMedia;
import com.byted.mgl.merge.service.api.privacy.permission.IPrivacyPermission;
import com.byted.mgl.merge.service.api.privacy.security.ISecurityBridgeControl;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.MiniGameAppInfoUtil;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.audiorecord.AudioRecordEntry;
import com.bytedance.bpea.entry.api.camera.Camera1Entry;
import com.bytedance.bpea.entry.api.camera.Camera2Entry;
import com.bytedance.bpea.entry.api.device.info.CookiesManagerEntry;
import com.bytedance.bpea.entry.api.device.info.NetworkInfoEntry;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.bpea.entry.api.device.info.WifiInfoEntry;
import com.bytedance.bpea.entry.api.device.info.WifiManagerEntry;
import com.bytedance.bpea.entry.api.location.LocationEntry;
import com.bytedance.bpea.entry.api.mediarecorder.MediaRecorderEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.bridge_checker.BridgeChecker;
import com.bytedance.ruler.bridge_checker.model.BridgeCallContext;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import com.ss.android.socialbase.appdownloader.AppTaskBuilder;
import com.ss.android.ugc.aweme.minigame.merge.privacy.permission.AwemePrivacyPermissionImpl;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.NetworkService_extension;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wdp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1792660wdp implements IMglPrivacyService {
    @Override // com.byted.mgl.merge.service.api.privacy.IMglPrivacyService
    public final IPrivacyAudio getAudioDelegate() {
        return new IPrivacyAudio() { // from class: X.0QHr
            @Override // com.byted.mgl.merge.service.api.privacy.audio.IPrivacyAudio
            public final void release(AudioRecord audioRecord, String token) throws IllegalAccessException {
                Intrinsics.checkNotNullParameter(token, "token");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release() called with token = ");
                sb.append(token);
                BdpLogger.d("privacy.aweme.audio", StringBuilderCache.release(sb));
                if (audioRecord != null) {
                    try {
                        AudioRecordEntry.Companion.release(audioRecord, TokenCert.Companion.with(token));
                    } catch (BPEAException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.pri.au.awe46", "rel", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                        IllegalAccessException illegalAccessExceptionLIZ = C1769580w2b.LIZ(e);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("release() failed: ");
                        sb2.append(illegalAccessExceptionLIZ.getMessage());
                        BdpLogger.e("privacy.aweme.audio", StringBuilderCache.release(sb2));
                        throw illegalAccessExceptionLIZ;
                    }
                }
            }

            @Override // com.byted.mgl.merge.service.api.privacy.audio.IPrivacyAudio
            public final void startRecording(AudioRecord audioRecord, String token) throws IllegalAccessException {
                Intrinsics.checkNotNullParameter(token, "token");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startRecording() called with token = ");
                sb.append(token);
                BdpLogger.d("privacy.aweme.audio", StringBuilderCache.release(sb));
                if (audioRecord != null) {
                    try {
                        AudioRecordEntry.Companion.startRecording(audioRecord, TokenCert.Companion.with(token));
                    } catch (BPEAException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.pri.au.awe46", "strec17", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                        IllegalAccessException illegalAccessExceptionLIZ = C1769580w2b.LIZ(e);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("startRecording() failed: ");
                        sb2.append(illegalAccessExceptionLIZ.getMessage());
                        BdpLogger.e("privacy.aweme.audio", StringBuilderCache.release(sb2));
                        throw illegalAccessExceptionLIZ;
                    }
                }
            }

            @Override // com.byted.mgl.merge.service.api.privacy.audio.IPrivacyAudio
            public final void stop(AudioRecord audioRecord, String token) throws IllegalAccessException {
                Intrinsics.checkNotNullParameter(token, "token");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stop() called with token = ");
                sb.append(token);
                BdpLogger.d("privacy.aweme.audio", StringBuilderCache.release(sb));
                if (audioRecord != null) {
                    try {
                        AudioRecordEntry.Companion.stop(audioRecord, TokenCert.Companion.with(token));
                    } catch (BPEAException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.pri.au.awe46", "sto", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                        IllegalAccessException illegalAccessExceptionLIZ = C1769580w2b.LIZ(e);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("stop() failed: ");
                        sb2.append(illegalAccessExceptionLIZ.getMessage());
                        BdpLogger.e("privacy.aweme.audio", StringBuilderCache.release(sb2));
                        throw illegalAccessExceptionLIZ;
                    }
                }
            }
        };
    }

    @Override // com.byted.mgl.merge.service.api.privacy.IMglPrivacyService
    public final ISecurityBridgeControl getBridgeControlDelegate() {
        return new ISecurityBridgeControl() { // from class: X.0iWU
            public static List<String> LIZIZ;
            public static List<String> LIZJ;

            @Override // com.byted.mgl.merge.service.api.privacy.security.ISecurityBridgeControl
            public final List<String> getFreeBridgeList() {
                String string;
                if (LIZJ == null) {
                    LIZJ = BridgeChecker.getFreeBridgeList(BridgeCallContext.ContainerType.MiniGame);
                    Object[] objArr = new Object[1];
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get free bridge list: ");
                    List<String> list = LIZJ;
                    if (list != null) {
                        string = list.toString();
                    } else {
                        string = null;
                    }
                    sb.append(string);
                    objArr[0] = StringBuilderCache.release(sb);
                    BdpLogger.d("privacy.aweme.security.bridge", objArr);
                }
                return LIZJ;
            }

            @Override // com.byted.mgl.merge.service.api.privacy.security.ISecurityBridgeControl
            public final List<String> getValidateBridgeList() {
                String string;
                if (LIZIZ == null) {
                    LIZIZ = BridgeChecker.getValidateBridgeList(BridgeCallContext.ContainerType.MiniGame);
                    Object[] objArr = new Object[1];
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get validate bridge list: ");
                    List<String> list = LIZIZ;
                    if (list != null) {
                        string = list.toString();
                    } else {
                        string = null;
                    }
                    sb.append(string);
                    objArr[0] = StringBuilderCache.release(sb);
                    BdpLogger.d("privacy.aweme.security.bridge", objArr);
                }
                return LIZIZ;
            }

            @Override // com.byted.mgl.merge.service.api.privacy.security.ISecurityBridgeControl
            public final void preMatchByAppId(String appId, String str) {
                Intrinsics.checkNotNullParameter(appId, "appId");
                if (str == null) {
                    str = "";
                }
                BridgeChecker.preMatchByAppId(appId, str, BridgeCallContext.ContainerType.MiniGame);
                BdpLogger.d("privacy.aweme.security.bridge", "called by minigame launch");
            }

            @Override // com.byted.mgl.merge.service.api.privacy.security.ISecurityBridgeControl
            public final boolean controlBridgeInvoke(String appId, String bridgeName, String str) {
                Intrinsics.checkNotNullParameter(appId, "appId");
                Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
                BridgeCallContext bridgeCallContext = new BridgeCallContext(bridgeName, BridgeCallContext.ContainerType.MiniGame, null, null, null, appId, str);
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean zCheckBridgeCallable = BridgeChecker.checkBridgeCallable(bridgeCallContext);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call BridgeChecker.check ");
                sb.append(bridgeName);
                sb.append(" cost time: ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append("ms, callable = ");
                sb.append(zCheckBridgeCallable);
                BdpLogger.i("privacy.aweme.security.bridge", StringBuilderCache.release(sb));
                return !zCheckBridgeCallable;
            }
        };
    }

    @Override // com.byted.mgl.merge.service.api.privacy.IMglPrivacyService
    public final IPrivacyCamera getCameraDelegate() {
        return new IPrivacyCamera() { // from class: X.0w2Y
            @Override // com.byted.mgl.merge.service.api.privacy.camera.IPrivacyCamera
            public final void close(CameraDevice cameraDevice, String token) throws IllegalAccessException {
                Intrinsics.checkNotNullParameter(token, "token");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("close() called with token = ");
                sb.append(token);
                BdpLogger.d("privacy.aweme.camera", StringBuilderCache.release(sb));
                if (cameraDevice != null) {
                    try {
                        Camera2Entry.Companion.close(cameraDevice, TokenCert.Companion.with(token));
                    } catch (BPEAException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.pri.cam1.awe33", "clo", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                        IllegalAccessException illegalAccessExceptionLIZ = C1769580w2b.LIZ(e);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("openCamera() failed: ");
                        sb2.append(illegalAccessExceptionLIZ.getMessage());
                        BdpLogger.e("privacy.aweme.camera", StringBuilderCache.release(sb2));
                        throw illegalAccessExceptionLIZ;
                    }
                }
            }

            @Override // com.byted.mgl.merge.service.api.privacy.camera.IPrivacyCamera
            public final Camera open(int i, String token) throws IllegalAccessException {
                Intrinsics.checkNotNullParameter(token, "token");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("open() called with cameraId=");
                sb.append(i);
                sb.append(", token = ");
                sb.append(token);
                BdpLogger.d("privacy.aweme.camera", StringBuilderCache.release(sb));
                try {
                    return Camera1Entry.Companion.open(i, TokenCert.Companion.with(token));
                } catch (BPEAException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.pri.cam1.awe33", "op", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                    IllegalAccessException illegalAccessExceptionLIZ = C1769580w2b.LIZ(e);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("open() failed: ");
                    sb2.append(illegalAccessExceptionLIZ.getMessage());
                    BdpLogger.e("privacy.aweme.camera", StringBuilderCache.release(sb2));
                    throw illegalAccessExceptionLIZ;
                }
            }

            @Override // com.byted.mgl.merge.service.api.privacy.camera.IPrivacyCamera
            public final void release(Camera camera, String token) throws IllegalAccessException {
                Intrinsics.checkNotNullParameter(token, "token");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release() called with token = ");
                sb.append(token);
                BdpLogger.d("privacy.aweme.camera", StringBuilderCache.release(sb));
                if (camera != null) {
                    try {
                        Camera1Entry.Companion.release(camera, TokenCert.Companion.with(token));
                    } catch (BPEAException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.pri.cam1.awe33", "rel", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                        IllegalAccessException illegalAccessExceptionLIZ = C1769580w2b.LIZ(e);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("release() failed: ");
                        sb2.append(illegalAccessExceptionLIZ.getMessage());
                        BdpLogger.e("privacy.aweme.camera", StringBuilderCache.release(sb2));
                        throw illegalAccessExceptionLIZ;
                    }
                }
            }

            @Override // com.byted.mgl.merge.service.api.privacy.camera.IPrivacyCamera
            public final void openCamera(CameraManager cameraManager, String cameraId, CameraDevice.StateCallback callback, Handler handler, String token) throws IllegalAccessException {
                Intrinsics.checkNotNullParameter(cameraId, "cameraId");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(token, "token");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("openCamera() called with cameraId=");
                sb.append(cameraId);
                sb.append(", token = ");
                sb.append(token);
                BdpLogger.d("privacy.aweme.camera", StringBuilderCache.release(sb));
                if (cameraManager != null) {
                    try {
                        Camera2Entry.Companion.openCamera(cameraManager, cameraId, callback, handler, TokenCert.Companion.with(token));
                    } catch (BPEAException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.pri.cam1.awe33", "opcam", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                        IllegalAccessException illegalAccessExceptionLIZ = C1769580w2b.LIZ(e);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("openCamera() failed: ");
                        sb2.append(illegalAccessExceptionLIZ.getMessage());
                        BdpLogger.e("privacy.aweme.camera", StringBuilderCache.release(sb2));
                        throw illegalAccessExceptionLIZ;
                    }
                }
            }
        };
    }

    @Override // com.byted.mgl.merge.service.api.privacy.IMglPrivacyService
    public final IPrivacyClipboard getClipboardDelegate() {
        return new IPrivacyClipboard() { // from class: X.0WNv
            @Override // com.byted.mgl.merge.service.api.privacy.clipboard.IPrivacyClipboard
            public final ClipData getPrimaryClip(ClipboardManager clipboardManager, String token) throws IllegalAccessException {
                Intrinsics.checkNotNullParameter(token, "token");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getPrimaryClip() called with token = ");
                sb.append(token);
                BdpLogger.d("privacy.aweme.clipboard", StringBuilderCache.release(sb));
                try {
                    return TMClipboardSuiteAbWrapper.getPrimaryClip(clipboardManager, TokenCert.Companion.with(token));
                } catch (BPEAException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.pri.cli7.awe53", "gpri5cli1", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                    IllegalAccessException illegalAccessExceptionLIZ = C1769580w2b.LIZ(e);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getPrimaryClip() failed: ");
                    sb2.append(illegalAccessExceptionLIZ.getMessage());
                    BdpLogger.e("privacy.aweme.clipboard", StringBuilderCache.release(sb2));
                    throw illegalAccessExceptionLIZ;
                }
            }

            @Override // com.byted.mgl.merge.service.api.privacy.clipboard.IPrivacyClipboard
            public final void setPrimaryClip(ClipboardManager clipboardManager, ClipData data, String token) throws IllegalAccessException {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(token, "token");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setPrimaryClip() called with token = ");
                sb.append(token);
                BdpLogger.d("privacy.aweme.clipboard", StringBuilderCache.release(sb));
                try {
                    TMClipboardSuiteAbWrapper.setPrimaryClip(clipboardManager, TokenCert.Companion.with(token), data);
                } catch (BPEAException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.pri.cli7.awe53", "sepri5cli1", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                    IllegalAccessException illegalAccessExceptionLIZ = C1769580w2b.LIZ(e);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setPrimaryClip() failed: ");
                    sb2.append(illegalAccessExceptionLIZ.getMessage());
                    BdpLogger.e("privacy.aweme.clipboard", StringBuilderCache.release(sb2));
                    throw illegalAccessExceptionLIZ;
                }
            }
        };
    }

    @Override // com.byted.mgl.merge.service.api.privacy.IMglPrivacyService
    public final IPrivacyDeviceInfo getDeviceInfoDelegate() {
        return new IPrivacyDeviceInfo() { // from class: X.0Hk0
            @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
            public final String getBSSID(WifiInfo wifiInfo, String token) {
                String bssid;
                Intrinsics.checkNotNullParameter(token, "token");
                if (wifiInfo == null || (bssid = WifiInfoEntry.Companion.getBSSID(wifiInfo, TokenCert.Companion.with(token))) == null) {
                    return "";
                }
                return bssid;
            }

            @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
            public final List<WifiConfiguration> getConfiguredNetworks(WifiManager wifiManager, String token) {
                Intrinsics.checkNotNullParameter(token, "token");
                if (wifiManager != null) {
                    return WifiManagerEntry.Companion.getConfiguredNetworks(wifiManager, TokenCert.Companion.with(token));
                }
                return null;
            }

            @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
            public final WifiInfo getConnectionInfo(WifiManager wifiManager, String token) {
                Intrinsics.checkNotNullParameter(token, "token");
                if (wifiManager != null) {
                    return WifiManagerEntry.Companion.getConnectionInfo(wifiManager, TokenCert.Companion.with(token));
                }
                return null;
            }

            @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
            public final String getExtraInfo(NetworkInfo networkInfo, String token) {
                String extraInfo;
                Intrinsics.checkNotNullParameter(token, "token");
                if (networkInfo == null || (extraInfo = NetworkInfoEntry.Companion.getExtraInfo(networkInfo, TokenCert.Companion.with(token))) == null) {
                    return "";
                }
                return extraInfo;
            }

            @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
            public final String getNetworkOperator(TelephonyManager telephonyManager, String token) {
                String networkOperator;
                Intrinsics.checkNotNullParameter(token, "token");
                if (telephonyManager == null || (networkOperator = TelephonyManagerEntry.Companion.getNetworkOperator(telephonyManager, TokenCert.Companion.with(token))) == null) {
                    return "";
                }
                return networkOperator;
            }

            @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
            public final String getNetworkOperatorName(TelephonyManager telephonyManager, String token) {
                String networkOperatorName;
                Intrinsics.checkNotNullParameter(token, "token");
                if (telephonyManager == null || (networkOperatorName = TelephonyManagerEntry.Companion.getNetworkOperatorName(telephonyManager, TokenCert.Companion.with(token))) == null) {
                    return "";
                }
                return networkOperatorName;
            }

            @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
            public final int getNetworkType(TelephonyManager telephonyManager, String token) {
                Integer networkType;
                Intrinsics.checkNotNullParameter(token, "token");
                if (telephonyManager != null && (networkType = TelephonyManagerEntry.Companion.getNetworkType(telephonyManager, TokenCert.Companion.with(token))) != null) {
                    return networkType.intValue();
                }
                return -1;
            }

            @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
            public final String getSSID(WifiInfo wifiInfo, String token) {
                String ssid;
                Intrinsics.checkNotNullParameter(token, "token");
                if (wifiInfo == null || (ssid = WifiInfoEntry.Companion.getSSID(wifiInfo, TokenCert.Companion.with(token))) == null) {
                    return "";
                }
                return ssid;
            }

            @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
            public final List<ScanResult> getScanResults(WifiManager wifiManager, String token) {
                Intrinsics.checkNotNullParameter(token, "token");
                if (wifiManager != null) {
                    return WifiManagerEntry.Companion.getScanResults(wifiManager, TokenCert.Companion.with(token));
                }
                return null;
            }

            @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
            public final boolean startScan(WifiManager wifiManager, String token) {
                Boolean boolStartScan;
                Intrinsics.checkNotNullParameter(token, "token");
                if (wifiManager != null && (boolStartScan = WifiManagerEntry.Companion.startScan(wifiManager, TokenCert.Companion.with(token))) != null) {
                    return boolStartScan.booleanValue();
                }
                return false;
            }

            @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
            public final Sensor getDefaultSensor(SensorManager sensorManager, int i, String token) {
                Intrinsics.checkNotNullParameter(token, "token");
                if (sensorManager != null) {
                    return SensorEntry.Companion.getDefaultSensor(sensorManager, i, TokenCert.Companion.with(token));
                }
                return null;
            }

            @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
            public final String getCookie(CookieManager cookieManager, String url, String token) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(token, "token");
                OfgAppIdToken ofgAppIdToken = new OfgAppIdToken(ClientKey.MicroGame, MiniGameAppInfoUtil.getInstance().getAppId());
                if (cookieManager != null) {
                    try {
                        String cookieUnsafe = NetworkService_extension.getCookieUnsafe(cookieManager, url, TokenCert.Companion.with(token), ofgAppIdToken);
                        if (cookieUnsafe != null) {
                            return cookieUnsafe;
                        }
                    } catch (OfgException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.pri.dev.awe85", "gcoo", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getCookieUnsafe error appid:");
                        sb.append(e.getMessage());
                        BdpLogger.e("AwemePrivacyDeviceInfoImpl", StringBuilderCache.release(sb));
                        return "";
                    }
                }
                return "";
            }

            @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
            public final void setCookie(CookieManager cookieManager, String url, String str, String token) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(token, "token");
                if (cookieManager != null) {
                    CookiesManagerEntry.Companion.setCookie(cookieManager, url, str, TokenCert.Companion.with(token));
                }
            }
        };
    }

    @Override // com.byted.mgl.merge.service.api.privacy.IMglPrivacyService
    public final IPrivacyInstaller getInstallerDelegate() {
        return new IPrivacyInstaller() { // from class: X.0wdq
            @Override // com.byted.mgl.merge.service.api.privacy.installer.IPrivacyInstaller
            public final Object createTaskBuilder(Context context, String str, String token) {
                Intrinsics.checkNotNullParameter(token, "token");
                if (context != null && str != null) {
                    AppTaskBuilder appTaskBuilder = new AppTaskBuilder(context, str, TokenCert.Companion.with(token));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("createTaskBuilder() called with token = ");
                    sb.append(token);
                    sb.append(", return = ");
                    sb.append(appTaskBuilder);
                    BdpLogger.d("privacy.aweme.installer", StringBuilderCache.release(sb));
                    return appTaskBuilder;
                }
                return null;
            }
        };
    }

    @Override // com.byted.mgl.merge.service.api.privacy.IMglPrivacyService
    public final IPrivacyLocation getLocationDelegate() {
        return new IPrivacyLocation() { // from class: X.0WNu
            @Override // com.byted.mgl.merge.service.api.privacy.location.IPrivacyLocation
            public final void requestLocationUpdates(LocationManager locationManager, String provider, long j, float f, LocationListener listener, Looper looper, String token) throws IllegalAccessException {
                Intrinsics.checkNotNullParameter(provider, "provider");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(token, "token");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestLocationUpdates() called with token = ");
                sb.append(token);
                BdpLogger.d("privacy.aweme.location", StringBuilderCache.release(sb));
                if (locationManager != null) {
                    try {
                        LocationEntry.Companion.requestLocationUpdates(locationManager, provider, j, f, listener, looper, TokenCert.Companion.with(token));
                    } catch (BPEAException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.pri.loc2.awe111", "reloc1upd7", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                        IllegalAccessException illegalAccessExceptionLIZ = C1769580w2b.LIZ(e);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("requestLocationUpdates() failed: ");
                        sb2.append(illegalAccessExceptionLIZ.getMessage());
                        BdpLogger.e("privacy.aweme.location", StringBuilderCache.release(sb2));
                        throw illegalAccessExceptionLIZ;
                    }
                }
            }
        };
    }

    @Override // com.byted.mgl.merge.service.api.privacy.IMglPrivacyService
    public final IPrivacyMedia getMediaDelegate() {
        return new IPrivacyMedia() { // from class: X.0QHs
            @Override // com.byted.mgl.merge.service.api.privacy.media.IPrivacyMedia
            public final void release(MediaRecorder mediaRecorder, String token) throws IllegalAccessException {
                Intrinsics.checkNotNullParameter(token, "token");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release() called with token = ");
                sb.append(token);
                BdpLogger.d("privacy.aweme.media", StringBuilderCache.release(sb));
                if (mediaRecorder != null) {
                    try {
                        MediaRecorderEntry.Companion.release(mediaRecorder, TokenCert.Companion.with(token));
                    } catch (BPEAException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.pri.med.awe36", "rel", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                        IllegalAccessException illegalAccessExceptionLIZ = C1769580w2b.LIZ(e);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("release() failed: ");
                        sb2.append(illegalAccessExceptionLIZ.getMessage());
                        BdpLogger.e("privacy.aweme.media", StringBuilderCache.release(sb2));
                        throw illegalAccessExceptionLIZ;
                    }
                }
            }

            @Override // com.byted.mgl.merge.service.api.privacy.media.IPrivacyMedia
            public final void start(MediaRecorder mediaRecorder, String token) throws IllegalAccessException {
                Intrinsics.checkNotNullParameter(token, "token");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start() called with token = ");
                sb.append(token);
                BdpLogger.d("privacy.aweme.media", StringBuilderCache.release(sb));
                if (mediaRecorder != null) {
                    try {
                        MediaRecorderEntry.Companion.start(mediaRecorder, TokenCert.Companion.with(token));
                    } catch (BPEAException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.pri.med.awe36", "st", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                        IllegalAccessException illegalAccessExceptionLIZ = C1769580w2b.LIZ(e);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("start() failed: ");
                        sb2.append(illegalAccessExceptionLIZ.getMessage());
                        BdpLogger.e("privacy.aweme.media", StringBuilderCache.release(sb2));
                        throw illegalAccessExceptionLIZ;
                    }
                }
            }

            @Override // com.byted.mgl.merge.service.api.privacy.media.IPrivacyMedia
            public final void stop(MediaRecorder mediaRecorder, String token) throws IllegalAccessException {
                Intrinsics.checkNotNullParameter(token, "token");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stop() called with token = ");
                sb.append(token);
                BdpLogger.d("privacy.aweme.media", StringBuilderCache.release(sb));
                if (mediaRecorder != null) {
                    try {
                        MediaRecorderEntry.Companion.stop(mediaRecorder, TokenCert.Companion.with(token));
                    } catch (BPEAException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.pri.med.awe36", "sto", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                        IllegalAccessException illegalAccessExceptionLIZ = C1769580w2b.LIZ(e);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("stop() failed: ");
                        sb2.append(illegalAccessExceptionLIZ.getMessage());
                        BdpLogger.e("privacy.aweme.media", StringBuilderCache.release(sb2));
                        throw illegalAccessExceptionLIZ;
                    }
                }
            }
        };
    }

    @Override // com.byted.mgl.merge.service.api.privacy.IMglPrivacyService
    public final IPrivacyPermission getPermissionDelegate() {
        return AwemePrivacyPermissionImpl.LIZ;
    }
}
