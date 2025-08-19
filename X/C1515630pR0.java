package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rifle.bridge.params.PlatformDataTransformerFactory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.addownload.manager.DownloadInstallHelper;
import com.ss.android.downloadlib.addownload.model.DownloadInstallInfo;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pR0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1515630pR0 extends AbstractC1513890pOC {
    public final String b = "get_install_status";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) throws JSONException {
        C11WY c11wy = (C11WY) provideContext(C11WY.class);
        if (c11wy == null) {
            XCoreBridgeMethod.onFailure$default(this, callback, 0, "download mgr missing", null, 8, null);
            return;
        }
        PlatformDataTransformerFactory.LIZLLL.getClass();
        JSONObject jSONObject = PlatformDataTransformerFactory.LIZ(xBridgePlatformType).readableMap2Json(xReadableMap);
        C1515360pQZ.LIZ.getClass();
        JSONObject jSONObjectLIZ = C1515360pQZ.LIZ(jSONObject);
        if (jSONObjectLIZ != null && jSONObjectLIZ.length() != 0) {
            final JSONArray jSONArrayOptJSONArray = jSONObjectLIZ.optJSONArray("task_list");
            C11UU c11uu = c11wy.LIZ;
            c11uu.getClass();
            if (jSONArrayOptJSONArray != null) {
                Context context = c11uu.LJ;
                final C1515640pR1 c1515640pR1 = new C1515640pR1(c11uu, jSONArrayOptJSONArray);
                try {
                    final ArrayList arrayList = new ArrayList();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                        DownloadInstallInfo downloadInstallInfo = new DownloadInstallInfo();
                        downloadInstallInfo.setAppPackageName(jSONObject2.optString("pkg_name"));
                        downloadInstallInfo.setVersionName(jSONObject2.optString("version_name"));
                        arrayList.add(downloadInstallInfo);
                    }
                    TTDownloader.inst(context).getDownloadInstallStatus(arrayList, new DownloadInstallHelper.DownloadInstallCallback() { // from class: X.0pR5
                        @Override // com.ss.android.downloadlib.addownload.manager.DownloadInstallHelper.DownloadInstallCallback
                        public final void onInstallQueryComplete(List<? extends DownloadInstallInfo> list) throws JSONException {
                            if (!list.isEmpty() && list.size() == arrayList.size()) {
                                try {
                                    int length2 = jSONArrayOptJSONArray.length();
                                    for (int i2 = 0; i2 < length2; i2++) {
                                        JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i2);
                                        int installStatus = list.get(i2).getInstallStatus();
                                        String str = "";
                                        if (installStatus == DownloadInstallInfo.DOWNLOAD_INSTALL_DEFAULT) {
                                            str = "default";
                                        } else if (installStatus == DownloadInstallInfo.DOWNLOAD_INSTALL_NORMAL) {
                                            str = LiveAudienceAvatarConfig.DEFAULT;
                                        } else if (installStatus == DownloadInstallInfo.DOWNLOAD_INSTALL_UPGRADE) {
                                            str = "upgrade";
                                        }
                                        jSONObject3.put("install_status", str);
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.ad.rif.do.RifleAppDownloadBridgeUtils$getInstallStatus$1", "onInstallQueryComplete", "java/lang/Exception", ProfileManager.VERSION);
                                    e.getStackTrace();
                                }
                                C1515640pR1 c1515640pR12 = (C1515640pR1) c1515640pR1;
                                C11UU c11uu2 = c1515640pR12.LIZ;
                                JSONArray jSONArray = c1515640pR12.LIZIZ;
                                if (c11uu2.LIZ != null) {
                                    try {
                                        JSONObject jSONObject4 = new JSONObject();
                                        jSONObject4.put("task_list", jSONArray);
                                        JSONObject jSONObject5 = new JSONObject();
                                        jSONObject5.put("message", "success");
                                        jSONObject5.put("method", "get_install_status");
                                        jSONObject5.put("data", jSONObject4);
                                        c11uu2.LIZ.LIZ(jSONObject5);
                                    } catch (JSONException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.a.ad.rif.do.add3", "lam2dowins2sta16", "org/json/JSONException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                    }
                                }
                            }
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ad.rif.do.RifleAppDownloadBridgeUtils", "gins2sta", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
    }
}
