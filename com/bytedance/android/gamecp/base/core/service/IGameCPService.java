package com.bytedance.android.gamecp.base.core.service;

import X.C0PE2;
import X.C0PEI;
import X.C0WPI;
import X.C11R5;
import X.C120X;
import X.C12EC;
import X.C12ZJ;
import X.C19548611Tl;
import X.C19644811ml;
import X.C646050PFo;
import X.C647000PJf;
import X.C647080PJn;
import X.C647140PJt;
import X.InterfaceC1125360fHX;
import X.InterfaceC1674890tZs;
import X.InterfaceC1935207bH;
import X.InterfaceC19544011Rr;
import X.InterfaceC19548511Tk;
import X.InterfaceC19633611kx;
import X.InterfaceC19692611uT;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.gamecp.base.core.service.depend.GameCPConnectionState;
import com.bytedance.android.gamecp.base.core.service.depend.GameCPWsMessage;
import com.bytedance.android.gamecp.base.core.service.depend.GameRelatePackageSource;
import com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener;
import com.bytedance.android.gamecp.base.core.service.depend.IGameCloudGameStatusListener;
import com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener;
import com.bytedance.android.gamecp.base.core.service.depend.IGameJSBCallerListener;
import com.bytedance.android.gamecp.base.core.service.depend.IGameOrderResultCallback;
import com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg;
import com.bytedance.android.gamecp.business.card.GamePromoteCardV2;
import com.bytedance.android.gamecp.business.downloadview.DownloadUIView;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedChildRecyclerView;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressInterceptCallback;
import com.google.gson.JsonObject;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IGameCPService extends C0PEI {
    void A(GameCPConnectionState gameCPConnectionState);

    void B(Context context, String str, String str2, String str3, JSONObject jSONObject, IGameOrderResultCallback iGameOrderResultCallback);

    JSONObject C();

    void D(Context context, long j, String str, String str2, boolean z);

    int E();

    List<PlatformSupportPkg> F(Context context, List<PlatformSupportPkg> list);

    boolean G(String str);

    void H(Context context, String str, C646050PFo c646050PFo);

    void I(long j, String str, String str2);

    List<PlatformSupportPkg> J(String str);

    String K(String str);

    InterfaceC19692611uT L();

    ITrackService LLLILZ();

    Object LLLL(InterfaceC1935207bH interfaceC1935207bH);

    void LLLLLILLIL(String str, Map<String, String> map);

    void LLLLLLIL(Context context, Map<String, String> map);

    InterfaceC1674890tZs LLLLLLJ();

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

    void LLZL(long j, String str, String str2, JSONObject jSONObject);

    boolean LLZLI();

    void LLZLL();

    InterfaceC1125360fHX LLZLLIL();

    void LLZLLLL(String str, String str2, String str3);

    void LLZZ(String str, String str2);

    int LLZZJLIL(JsonObject jsonObject, C11R5 c11r5);

    void LLZZLLIL();

    void LLZZZIL(Context context, GameRelatePackageSource gameRelatePackageSource, String str, List<String> list, Map<String, String> map);

    void LLZZZZ(String str, C0WPI c0wpi);

    Set<String> M();

    void N();

    void O(Context context, Map map, C12EC c12ec);

    void P(Context context, int i, String str, C19644811ml c19644811ml);

    void Q(Context context, String str, Function0 function0);

    boolean R();

    void S(Context context, List list, C647080PJn c647080PJn);

    boolean T(String str);

    void U(Context context, String str, Map<String, String> map);

    void V(int i, long j, String str, String str2, Map map, boolean z);

    AnnieXLynxView W(Context context, String str, Map map, Function2 function2);

    void X(Context context, JsonObject jsonObject, C647000PJf c647000PJf);

    C19548611Tl Y();

    void Z();

    C120X a(Context context);

    void a0(Context context, JSONObject jSONObject, InterfaceC19548511Tk interfaceC19548511Tk);

    void b(C0PE2 c0pe2);

    String b0();

    void bindTencentGameRole(Context context, Map<String, Object> map, IGameJSBCallerListener iGameJSBCallerListener);

    void bindTencentRoleInTest(Context context, Map<String, Object> map, IGameJSBCallerListener iGameJSBCallerListener);

    void buildExtraEventMap(String str, HashMap<String, String> map);

    void c(Context context, String str, Bundle bundle, IGameCloudGameStatusListener iGameCloudGameStatusListener);

    void c0(Context context, String str, String str2, JSONObject jSONObject, C12ZJ c12zj);

    void checkInstallFailPushTips();

    void clearLivePromoteIconShowStatus();

    void d(Context context, String str, String str2, String str3);

    void d0(JsonObject jsonObject);

    void e(long j);

    void f(Context context);

    DownloadUIView g();

    List<Object> getBehaviorList();

    IGameCpCloudGameService getCloudGameService();

    IGameCPFmpMonitorService getGameCPFmpMonitorService();

    IGameCpLiveOuterService getGameCpLiveService();

    IGameCpVideoOuterService getGameCpVideoService();

    Number getGameReserveStatus(String str);

    IGameCpGameService getGameService();

    IGameCpInstantPlayService getInstantPlayService();

    Map<String, Object> getLiveSettings();

    String getLynxCacheKey(String str);

    String h();

    void handleACRestore(JSONObject jSONObject, String str, String str2, IAirCompressInterceptCallback iAirCompressInterceptCallback);

    void handleSendV3Event(String str, JSONObject jSONObject);

    void handleWsMessage(GameCPWsMessage gameCPWsMessage);

    Disposable i(JSONObject jSONObject, Function1 function1, Function2 function2);

    void inDegradeScene(boolean z);

    boolean isRestoreFailed(String str);

    boolean isSupportAirCompress(String str);

    long j();

    void k(String str, String str2, InterfaceC19633611kx interfaceC19633611kx);

    void l(String str);

    void m(String str, String str2, String str3);

    GamePromoteCardV2 n(Context context, String str, String str2, String str3);

    boolean o(String str, String str2);

    void onAnchorRoomContextCreated(long j, String str);

    void onRoomEnter(Context context, long j, String str, String str2, String str3);

    void onWxMiniProgramResp(int i, String str, String str2);

    void openCloudGameLynxPage(Context context, String str, Bundle bundle);

    void openGameCPPlayerRankInstruction(Context context);

    void openGameCommentEditPage(Context context, Map<String, Object> map);

    void openLiveMiniPlay(Context context, String str, Map<String, ? extends Object> map, Function0<Unit> function0, Function0<Unit> function02);

    IDownloadOuterService p();

    void postEvent(Object obj);

    void preLoadDetailLynxCard(Context context, Map<String, String> map);

    void preLoadGameDetailImage(JSONObject jSONObject, String str);

    void preloadCloudGamePlugin();

    void prepareGameCenterBridge(Context context);

    void q(boolean z);

    void r(Context context, InterfaceC19544011Rr interfaceC19544011Rr, String str);

    void registerAirCompressListener(String str, String str2, IAirCompressListener iAirCompressListener);

    void s(String str, String str2, String str3);

    void setGamePromoteRankSetting(String str, int i, C0WPI c0wpi);

    void setVideoGamePromoteAnchorState(boolean z, String str, String str2);

    void showTencentBindPage(Context context, Map<String, Object> map, IGameJSBCallerListener iGameJSBCallerListener);

    void t(Context context, JSONObject jSONObject, C647140PJt c647140PJt);

    void u();

    void unregisterAirCompressListener(String str);

    void v(Context context, int i, List list, List list2, Function3 function3);

    int w(JsonObject jsonObject, IGameDownloadListener iGameDownloadListener);

    @Deprecated(message = "主播推荐列表已经禁用")
    void x(Context context, Room room, Map<String, String> map);

    void y(Context context, Bundle bundle);

    NestedChildRecyclerView z(Context context);
}
