package com.bytedance.android.live.broadcastgame.api.interactgame;

import X.AbstractC1464670o6o;
import X.AbstractC1465680o8R;
import X.C06QI;
import X.C078A;
import X.C078W;
import X.C07BW;
import X.C12M5;
import X.C1462380o37;
import X.C1462400o39;
import X.C1463530o4y;
import X.C1464960o7H;
import X.C2441309ai;
import X.C2501709kS;
import X.InterfaceC1462190o2o;
import X.InterfaceC1464630o6k;
import X.InterfaceC1464910o7C;
import X.InterfaceC1464940o7F;
import X.InterfaceC1464990o7K;
import X.InterfaceC1465670o8Q;
import X.InterfaceC639450Ovs;
import X.InterfaceC945780abt;
import android.content.Context;
import android.view.Surface;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.live.utility.ServiceDummyLookup;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.live.broadcastgame.InteractGameService")
@ServiceDummyLookup("com.bytedance.android.live.broadcastgame.api.InteractGameServiceDummy")
/* loaded from: classes25.dex */
public interface IInteractGameService extends IMiddlewareInteractGameService, IService {
    public static final C1464960o7H Companion = new Object() { // from class: X.0o7H
    };

    void addItemToDataCacheHelper(String str);

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    void anchorLaunchGame(String str);

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    void audienceLaunchGame();

    void cacheEntranceVisibility(String str, int i);

    void clearCache();

    void closeOpenPlatformGame(String str);

    void confirmGameException(Context context, DataCenter dataCenter, C1463530o4y c1463530o4y, boolean z, Throwable th);

    void confirmGameStartFailed(Context context, DataCenter dataCenter, C1463530o4y c1463530o4y, int i, Throwable th, Function0<Unit> function0);

    void consumeCacheOpenPlatformMessage(String str, DataCenter dataCenter);

    C078W createOpenGameBehaivor();

    InterfaceC1464990o7K createOpenJsFuncInject(InterfaceC945780abt interfaceC945780abt, DataCenter dataCenter, Context context);

    Object createOpenToolbarEntBehavior();

    String decryptUserInfo(String str);

    void deleteData(String str);

    void executeEnterRoomTask(boolean z, Room room);

    List<Class<?>> getAllOpenPlatformActivity();

    AbstractC1464670o6o getAnchorGameWidget(InterfaceC639450Ovs interfaceC639450Ovs, Room room, Fragment fragment, FragmentManager fragmentManager);

    AbstractC1465680o8R getAudienceGameWidget();

    String getCurrentGameName();

    C1463530o4y getCurrentPlayingGame();

    String getCurrentSonicGameAppId();

    String getGameCategory(boolean z);

    C06QI getGameExitConformDialog(Context context, String str);

    C07BW getGameGuideHelper();

    InterfaceC1464630o6k<C1463530o4y, C1462400o39> getLiveOpenFeatureSceneFilter(DataCenter dataCenter);

    InterfaceC1464910o7C getOpenGameClient();

    C078W getOpenPlatformBehavior(Context context, DataCenter dataCenter, Function2<? super InteractEntranceCell, ? super C1462380o37, ? extends C078W> function2, C078A c078a);

    Map<String, String> getOpenPlatformGameCommonLogMap();

    C078W getOpenPlatformItemBehavior(C1463530o4y c1463530o4y, InterfaceC1462190o2o interfaceC1462190o2o);

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    InterfaceC1465670o8Q getXplayGlobalService();

    void handleAnchorPanelJSBInvoke(String str, JsonObject jsonObject, Function1<? super JsonObject, Unit> function1);

    void hidePlugin(boolean z);

    void initGameContext(Fragment fragment, boolean z);

    boolean isGameCasting();

    boolean isInteractPlayRunning();

    Boolean isOpenPlatformGameOpeningLynxPanelInGame();

    Observable<C12M5<C2441309ai>> notifyServerGameStart(long j, long j2, String str, long j3);

    Observable<C12M5<C2501709kS>> notifyServerGameStop(long j, long j2, long j3, String str, boolean z, int i, long j4);

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    void notifyStartLinkCastResult(boolean z, Surface surface, int i);

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    void notifyStopLinkCastResult(boolean z);

    void onSei(String str);

    boolean openMiniApp(Context context, String str, Map<String, String> map);

    void openOpenPlatformGame(String str, Map<String, ? extends Object> map);

    void preloadOpenPlatformGame(String str);

    void sendGameCastStatusSEI(boolean z, JSONObject jSONObject);

    void sendGameSeiData(String str, String str2);

    void sendServerMergeCastStatusSEI(boolean z, JSONObject jSONObject);

    void setAnchorInteractPlayContainer(ViewGroup viewGroup);

    void setAudienceMiniAppReady(boolean z);

    void setAudienceMiniAppSchema(String str);

    void setGameCasting(boolean z);

    void setGameGuideHelper(String str);

    Single<Boolean> showOpenGameAuthDialog(Context context, DataCenter dataCenter, C1463530o4y c1463530o4y);

    void showPlugin(boolean z);

    void startOpenPlatformSonicPlugin(Context context, String str, InterfaceC1464940o7F interfaceC1464940o7F);

    void stopGameCastToAudience();

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "stopRunningPlugin(String)", imports = {}))
    void stopRunningPlugin();

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    void stopRunningPlugin(String str);

    void tryGetSwitchGameConfirmDialog(C1463530o4y c1463530o4y, Context context, DataCenter dataCenter, Function0<Unit> function0, Function0<Unit> function02);
}
