package X;

import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.ad.preload.PreloadAdWebHelper;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.crossplatform.monitor.HybridChannelMonitor;
import com.ss.android.ugc.aweme.crossplatform.monitor.MonitorSessionManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qM5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1551020qM5 extends GeckoUpdateListener {
    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onLocalNewestVersion(LocalPackageModel localPackageModel) {
        super.onLocalNewestVersion(localPackageModel);
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onActivateSuccess(UpdatePackage updatePackage) throws JSONException {
        super.onActivateSuccess(updatePackage);
        TerminalMonitor.monitorStatusRate("aweme_service_gecko_activate_rate", 0, LJIIIZ(updatePackage.getVersion(), null));
        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
        if (iAdLandPagePreloadServiceLJIILL != null) {
            iAdLandPagePreloadServiceLJIILL.LIZLLL();
            PreloadAdWebHelper preloadAdWebHelper = PreloadAdWebHelper.LIZ;
            updatePackage.getVersion();
            preloadAdWebHelper.LIZLLL(updatePackage.getChannel());
        }
        HybridChannelMonitor value = HybridChannelMonitor.LIZLLL.getValue();
        updatePackage.getVersion();
        String channel = updatePackage.getChannel();
        value.getClass();
        Intrinsics.checkNotNullParameter(channel, "channel");
        value.LIZJ(channel, null, true);
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onDownloadSuccess(UpdatePackage updatePackage) throws JSONException {
        super.onDownloadSuccess(updatePackage);
        TerminalMonitor.monitorStatusRate("aweme_service_gecko_download_rate", 0, LJIIIZ(updatePackage.getVersion(), null));
        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
        if (iAdLandPagePreloadServiceLJIILL == null) {
            HybridChannelMonitor value = HybridChannelMonitor.LIZLLL.getValue();
            updatePackage.getVersion();
            String channel = updatePackage.getChannel();
            value.getClass();
            Intrinsics.checkNotNullParameter(channel, "channel");
            value.LIZLLL(channel, null, true);
            return;
        }
        iAdLandPagePreloadServiceLJIILL.LIZLLL();
        updatePackage.getVersion();
        updatePackage.getChannel();
        updatePackage.getFullPackage();
        throw null;
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onUpdateStart(UpdatePackage updatePackage) throws JSONException {
        super.onUpdateStart(updatePackage);
        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
        if (iAdLandPagePreloadServiceLJIILL != null) {
            iAdLandPagePreloadServiceLJIILL.LIZLLL();
            PreloadAdWebHelper.LIZ.LJI(updatePackage.getChannel(), updatePackage.isPatchUpdate());
        }
        HybridChannelMonitor value = HybridChannelMonitor.LIZLLL.getValue();
        String channel = updatePackage.getChannel();
        boolean zIsPatchUpdate = updatePackage.isPatchUpdate();
        value.getClass();
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (value.LIZIZ(channel)) {
            value.LIZ(channel).LIZ = System.currentTimeMillis();
            Lazy<MonitorSessionManager> lazy = MonitorSessionManager.LJII;
            MonitorSessionManager monitorSessionManagerLIZ = C1512960pMh.LIZ();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("gecko_channel", channel);
            jSONObject.put("is_patch", String.valueOf(zIsPatchUpdate));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cold_start_to_download_start_interval", System.currentTimeMillis() - ((Number) value.LIZ.getValue()).longValue());
            MonitorSessionManager.LJ(monitorSessionManagerLIZ, "on_start_download", jSONObject, jSONObject2);
        }
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
        super.onUpdateSuccess(updatePackage, j);
    }

    public static JSONObject LJIIIZ(long j, Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (j != -1) {
            try {
                jSONObject.put("gecko_id", String.valueOf(j));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.gec19", "cexp", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (th != null) {
            jSONObject.put("errorDesc", th.toString());
            return jSONObject;
        }
        return jSONObject;
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onActivateFail(UpdatePackage updatePackage, Throwable e) throws JSONException {
        super.onActivateFail(updatePackage, e);
        TerminalMonitor.monitorStatusRate("aweme_service_gecko_activate_rate", 1, LJIIIZ(updatePackage.getVersion(), e));
        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
        if (iAdLandPagePreloadServiceLJIILL != null) {
            iAdLandPagePreloadServiceLJIILL.LIZLLL();
            PreloadAdWebHelper preloadAdWebHelper = PreloadAdWebHelper.LIZ;
            updatePackage.getVersion();
            preloadAdWebHelper.LIZJ(updatePackage.getChannel(), e);
        }
        HybridChannelMonitor value = HybridChannelMonitor.LIZLLL.getValue();
        updatePackage.getVersion();
        String channel = updatePackage.getChannel();
        value.getClass();
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(e, "e");
        value.LIZJ(channel, e, false);
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map, Throwable th) {
        super.onCheckServerVersionFail(map, th);
        TerminalMonitor.monitorStatusRate("aweme_service_gecko_check_update_rate", 1, LJIIIZ(-1L, th));
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, List<Pair<String, Long>>> entry : map.entrySet()) {
                IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
                if (iAdLandPagePreloadServiceLJIILL != null) {
                    iAdLandPagePreloadServiceLJIILL.LIZLLL();
                    PreloadAdWebHelper.LIZ.LJ(entry.getValue(), false);
                }
            }
        }
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> map, Map<String, List<UpdatePackage>> map2) {
        super.onCheckServerVersionSuccess(map, map2);
        TerminalMonitor.monitorStatusRate("aweme_service_gecko_check_update_rate", 0, LJIIIZ(-1L, null));
        if (map2 != null && !map2.isEmpty()) {
            Iterator<Map.Entry<String, List<UpdatePackage>>> it = map2.entrySet().iterator();
            while (it.hasNext()) {
                List<UpdatePackage> value = it.next().getValue();
                if (!C619602Nb.LIZ(value)) {
                    ArrayList arrayList = new ArrayList();
                    for (UpdatePackage updatePackage : value) {
                        arrayList.add(new Pair(updatePackage.getChannel(), Long.valueOf(updatePackage.getVersion())));
                    }
                    IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
                    if (iAdLandPagePreloadServiceLJIILL != null) {
                        iAdLandPagePreloadServiceLJIILL.LIZLLL();
                        PreloadAdWebHelper.LIZ.LJ(arrayList, true);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public final void onDownloadFail(UpdatePackage updatePackage, Throwable e) throws JSONException {
        super.onDownloadFail(updatePackage, e);
        TerminalMonitor.monitorStatusRate("aweme_service_gecko_download_rate", 1, LJIIIZ(updatePackage.getVersion(), e));
        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
        if (iAdLandPagePreloadServiceLJIILL == null) {
            HybridChannelMonitor value = HybridChannelMonitor.LIZLLL.getValue();
            updatePackage.getVersion();
            String channel = updatePackage.getChannel();
            value.getClass();
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(e, "e");
            value.LIZLLL(channel, e, false);
            return;
        }
        iAdLandPagePreloadServiceLJIILL.LIZLLL();
        updatePackage.getVersion();
        updatePackage.getChannel();
        updatePackage.getFullPackage();
        throw null;
    }
}
