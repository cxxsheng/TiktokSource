package com.bytedance.android.livehostapi.business;

import X.C1407140mc1;
import X.C1407150mc2;
import X.C1525260pgX;
import X.C1674900tZt;
import X.InterfaceC1935207bH;
import X.InterfaceC19645311mq;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.livehostapi.business.depend.gamecp.IAirCompressListener;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameAutoDownloadResultCallback;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPFmpMonitorService;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPTrackService;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpGameService;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameJSBCallerListener;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameOrderResultCallback;
import com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame.IGameCPCloudGameService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public interface IHostGameCP extends IMiddlewareHostGameCP {
    void LJJJJJL(Context context, String str, String str2);

    void LJZI(Context context, Room room, String str, String str2);

    void LLD(Context context, Room room, int i, String str);

    int LLIIIZ();

    void LLIILZL(String str, C1407150mc2 c1407150mc2);

    void LLJJ(int i, String str, Map<String, String> map);

    @Deprecated(message = "主播推荐列表已经禁用")
    void LLJLIL(Context context, Room room, Map<String, String> map);

    boolean LLLFF();

    IGameCPTrackService LLLILZ();

    Object LLLL(InterfaceC1935207bH interfaceC1935207bH);

    void LLLLLILLIL(String str, Map<String, String> map);

    void LLLLLLIL(Context context, Map<String, String> map);

    C1674900tZt LLLLLLJ();

    boolean LLLLLLL();

    void LLLLLLLZIL(int i, String str, Map<String, String> map, boolean z);

    void LLLLLZL(Context context, Bundle bundle, Boolean bool);

    void LLLLZLLIL(Context context, JsonObject jsonObject);

    void LLLLZLLLI(long j);

    void LLLZL(Context context, JsonObject jsonObject);

    void LLLZLL(Context context, Bundle bundle, Boolean bool);

    void LLLZZIL(long j, String str, String str2);

    void LLZIL();

    void LLZILL(Context context, long j, String str, String str2);

    void R(Context context, int i, String str, C1407140mc1 c1407140mc1);

    int U(Context context, JsonObject jsonObject, C1525260pgX c1525260pgX);

    void autoDownloadWhenOnline(Context context, JSONObject jSONObject, IGameAutoDownloadResultCallback iGameAutoDownloadResultCallback);

    void bindTencentGameRole(Context context, Map<String, Object> map, IGameJSBCallerListener iGameJSBCallerListener);

    void checkInstallFailPushTips();

    void clearLivePromoteIconShowStatus();

    List<Object> getBehaviorList();

    IGameCPCloudGameService getCloudGameService();

    IGameCPFmpMonitorService getGameCPFmpMonitorService();

    IGameCpGameService getGameService();

    boolean hasInit();

    void inDegradeScene(boolean z);

    void init();

    boolean isRestoreFailed(String str);

    boolean isSupportAirCompress(String str);

    void l(Context context, JsonObject jsonObject);

    void onAnchorRoomContextCreated(Room room);

    void openGameCPPlayerRankInstruction(Context context);

    void orderGame(Context context, String str, String str2, String str3, JSONObject jSONObject, IGameOrderResultCallback iGameOrderResultCallback);

    void registerAirCompressListener(String str, String str2, IAirCompressListener iAirCompressListener);

    void s(Room room);

    void setGamePromoteRankSetting(String str, int i, InterfaceC19645311mq interfaceC19645311mq);

    void showTencentBindPage(Context context, Map<String, Object> map, IGameJSBCallerListener iGameJSBCallerListener);

    void unregisterAirCompressListener(String str);
}
