package com.bytedance.android.livesdk.chatroom.vs.cache;

import X.C1718006hL;
import X.C2308711FIk;
import X.C289910BHu;
import X.C442650HHg;
import X.InterfaceC1162204Zt;
import android.content.SharedPreferences;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.vs.cache.historyprogress.ProgressApi;
import com.bytedance.android.livesdk.chatroom.vs.cache.historyprogress.VSVideoProgressUtil;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.model.FirstShowLocalProgress;
import com.bytedance.android.livesdk.model.LocalProgress;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.service.vs.IVSHistoryProgressService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import io.reactivex.Observable;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes34.dex */
public final class VSHistoryProgressServiceImp implements IVSHistoryProgressService {
    @Override // com.bytedance.android.livesdkapi.service.vs.IVSHistoryProgressService
    public Observable<Long> getServerPlayProgress(long j) {
        return VSVideoProgressUtil.LIZ(j);
    }

    @Override // com.bytedance.android.livesdkapi.service.vs.IVSHistoryProgressService
    public Long getFirstShowTime(Object any) {
        IVSPlayerService iVSPlayerService;
        DataCenter dataCenter;
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        C1718006hL c1718006hLProvideContext;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
        Intrinsics.checkNotNullParameter(any, "any");
        if (!(any instanceof DataCenter) || (iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)) == null || (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService((dataCenter = (DataCenter) any))) == null || (c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(dataCenter)) == null || (interfaceC1162204ZtBl1 = c1718006hLProvideContext.bl1()) == null) {
            return null;
        }
        return interfaceC1162204ZtBl1.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.service.vs.IVSHistoryProgressService
    public long getLocalPlayProgress(long j) {
        LocalProgress localProgress;
        try {
            localProgress = (LocalProgress) new Gson().fromJson(KevaSpAopHook.getSharedPreferences(C442650HHg.LIZ(), "live_vs_sp_play_progress_cache", 0).getString(String.valueOf(j), ""), LocalProgress.class);
            if (localProgress == null) {
                localProgress = new LocalProgress(0L, 0L);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs.ca.his.vsv", "glocpro2wts", "java/lang/Exception", ProfileManager.VERSION);
            localProgress = new LocalProgress(0L, 0L);
        }
        return localProgress.getDuration();
    }

    @Override // com.bytedance.android.livesdkapi.service.vs.IVSHistoryProgressService
    public void leave(long j, long j2) {
        VSVideoProgressUtil.LIZIZ(j, j2);
    }

    @Override // com.bytedance.android.livesdkapi.service.vs.IVSHistoryProgressService
    public void saveProgressToServer(long j, long j2) {
        VSVideoProgressUtil.LIZJ(j, j2);
    }

    @Override // com.bytedance.android.livesdkapi.service.vs.IVSHistoryProgressService
    public void saveProgressToLocal(long j, long j2) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C442650HHg.LIZ(), "live_vs_sp_play_progress_cache", 0).edit();
        try {
            editorEdit.putString(String.valueOf(j), GsonProtectorUtils.toJson(new Gson(), new LocalProgress(j2, System.currentTimeMillis())));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs.ca.his.vsv", "sapro2tloc", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("save local progress failed ");
            sb.append(e);
            ALogger.e("VSVideoProgressUtil", StringBuilderCache.release(sb));
        }
        editorEdit.apply();
    }

    @Override // com.bytedance.android.livesdkapi.service.vs.IVSHistoryProgressService
    public Observable<Object> synPlayHistory(long j, long j2, int i) {
        if (C2308711FIk.LIZ) {
            return ((ProgressApi) LiveClient.get().getService(ProgressApi.class)).synPlayHistory(String.valueOf(j), String.valueOf(j2), i);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.vs.IVSHistoryProgressService
    public void saveFirstShowProgressToLocal(long j, long j2, boolean z) {
        FirstShowLocalProgress firstShowLocalProgress;
        FirstShowLocalProgress firstShowLocalProgress2;
        Map<String, String> mapLIZ = LivePluginProperties.LIVE_VS_FIRST_SHOW_HISTORY_CACHE.LIZ();
        try {
            firstShowLocalProgress = (FirstShowLocalProgress) new Gson().fromJson(mapLIZ.get(String.valueOf(j)), FirstShowLocalProgress.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs.ca.vsh", "safirspro2tloc", "java/lang/Exception", ProfileManager.VERSION);
            firstShowLocalProgress = new FirstShowLocalProgress(0L, false, 0L);
        }
        if (firstShowLocalProgress != null) {
            if (j2 < 0) {
                Intrinsics.checkNotNull(mapLIZ);
                mapLIZ.put(String.valueOf(j), GsonProtectorUtils.toJson(new Gson(), new FirstShowLocalProgress(firstShowLocalProgress.getDuration(), z, firstShowLocalProgress.getTs())));
            } else {
                Intrinsics.checkNotNull(mapLIZ);
                mapLIZ.put(String.valueOf(j), GsonProtectorUtils.toJson(new Gson(), new FirstShowLocalProgress(j2, firstShowLocalProgress.getClickLatest(), System.currentTimeMillis())));
            }
        } else {
            Intrinsics.checkNotNull(mapLIZ);
            mapLIZ.put(String.valueOf(j), GsonProtectorUtils.toJson(new Gson(), new FirstShowLocalProgress(j2, z, System.currentTimeMillis())));
        }
        Iterator<Map.Entry<String, String>> it = mapLIZ.entrySet().iterator();
        while (it.hasNext()) {
            try {
                firstShowLocalProgress2 = (FirstShowLocalProgress) new Gson().fromJson(it.next().getValue(), FirstShowLocalProgress.class);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.vs.ca.vsh", "safirspro2tloc", "java/lang/Exception", ProfileManager.VERSION);
                firstShowLocalProgress2 = new FirstShowLocalProgress(0L, false, 0L);
            }
            if (System.currentTimeMillis() - firstShowLocalProgress2.getTs() > LivePluginProperties.LIVE_FIRST_SHOW_HISTORY_CACHE_TIME.LIZ().longValue()) {
                it.remove();
            }
        }
        PluginProperty<Map<String, String>> pluginProperty = LivePluginProperties.LIVE_VS_FIRST_SHOW_HISTORY_CACHE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, mapLIZ);
    }
}
