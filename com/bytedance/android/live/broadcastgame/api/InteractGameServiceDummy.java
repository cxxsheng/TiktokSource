package com.bytedance.android.live.broadcastgame.api;

import X.AbstractC1464670o6o;
import X.AbstractC1465680o8R;
import X.C06QI;
import X.C078A;
import X.C078W;
import X.C07BW;
import X.C0CHE;
import X.C12M5;
import X.C1462380o37;
import X.C1462400o39;
import X.C1463530o4y;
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
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class InteractGameServiceDummy implements IInteractGameService {
    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void addItemToDataCacheHelper(String str) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService, com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public void anchorLaunchGame(String str) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService, com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public void audienceLaunchGame() {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void cacheEntranceVisibility(String str, int i) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public void cacheOpenPlatformMessage(String str, IBaseLiveMessage iBaseLiveMessage) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void clearCache() {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void closeOpenPlatformGame(String str) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void confirmGameException(Context context, DataCenter dataCenter, C1463530o4y c1463530o4y, boolean z, Throwable th) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void confirmGameStartFailed(Context context, DataCenter dataCenter, C1463530o4y c1463530o4y, int i, Throwable th, Function0<Unit> function0) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void consumeCacheOpenPlatformMessage(String str, DataCenter dataCenter) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public C078W createOpenGameBehaivor() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public InterfaceC1464990o7K createOpenJsFuncInject(InterfaceC945780abt interfaceC945780abt, DataCenter dataCenter, Context context) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public Object createOpenToolbarEntBehavior() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public String decryptUserInfo(String str) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void deleteData(String str) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void executeEnterRoomTask(boolean z, Room room) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public C0CHE fetchGameIconInfo(String str, boolean z) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public AbstractC1464670o6o getAnchorGameWidget(InterfaceC639450Ovs interfaceC639450Ovs, Room room, Fragment fragment, FragmentManager fragmentManager) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public AbstractC1465680o8R getAudienceGameWidget() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public String getCurrentGameName() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public C1463530o4y getCurrentPlayingGame() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public int getCurrentPlayingGameId() {
        return 0;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public String getCurrentSonicGameAppId() {
        return "";
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public int getEntranceVisibility(String str) {
        return 0;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public String getGameCategory(boolean z) {
        return "";
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public C06QI getGameExitConformDialog(Context context, String str) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public C07BW getGameGuideHelper() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public InterfaceC1464630o6k<C1463530o4y, C1462400o39> getLiveOpenFeatureSceneFilter(DataCenter dataCenter) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public InterfaceC1464910o7C getOpenGameClient() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public C078W getOpenPlatformBehavior(Context context, DataCenter dataCenter, Function2<? super InteractEntranceCell, ? super C1462380o37, ? extends C078W> function2, C078A c078a) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public C078W getOpenPlatformItemBehavior(C1463530o4y c1463530o4y, InterfaceC1462190o2o interfaceC1462190o2o) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService, com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public InterfaceC1465670o8Q getXplayGlobalService() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void handleAnchorPanelJSBInvoke(String str, JsonObject jsonObject, Function1<? super JsonObject, Unit> function1) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void hidePlugin(boolean z) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void initGameContext(Fragment fragment, boolean z) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public boolean isGameCasting() {
        return false;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public boolean isInteractPlayRunning() {
        return false;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public boolean isPlayingGame() {
        return false;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public boolean isPlayingGame(InteractID interactID) {
        return false;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public Observable<C12M5<C2441309ai>> notifyServerGameStart(long j, long j2, String str, long j3) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public Observable<C12M5<C2501709kS>> notifyServerGameStop(long j, long j2, long j3, String str, boolean z, int i, long j4) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService, com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public void notifyStartLinkCastResult(boolean z, Surface surface, int i) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService, com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public void notifyStopLinkCastResult(boolean z) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void onSei(String str) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public boolean openMiniApp(Context context, String str, Map<String, String> map) {
        return false;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void openOpenPlatformGame(String str, Map<String, ?> map) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void preloadOpenPlatformGame(String str) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void sendGameCastStatusSEI(boolean z, JSONObject jSONObject) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void sendGameSeiData(String str, String str2) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void sendServerMergeCastStatusSEI(boolean z, JSONObject jSONObject) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void setAnchorInteractPlayContainer(ViewGroup viewGroup) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void setAudienceMiniAppReady(boolean z) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void setAudienceMiniAppSchema(String str) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void setGameCasting(boolean z) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void setGameGuideHelper(String str) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void showPlugin(boolean z) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void startOpenPlatformSonicPlugin(Context context, String str, InterfaceC1464940o7F interfaceC1464940o7F) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void stopGameCastToAudience() {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void stopRunningPlugin() {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService, com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public void stopRunningPlugin(String str) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void tryGetSwitchGameConfirmDialog(C1463530o4y c1463530o4y, Context context, DataCenter dataCenter, Function0<Unit> function0, Function0<Unit> function02) {
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public Boolean isOpenPlatformGameOpeningLynxPanelInGame() {
        return Boolean.FALSE;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public List<Class<?>> getAllOpenPlatformActivity() {
        return new ArrayList();
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public Map<String, String> getOpenPlatformGameCommonLogMap() {
        return new HashMap();
    }

    public InteractGameServiceDummy() {
        ServiceManager.registerService(IInteractGameService.class, this);
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public Single<Boolean> showOpenGameAuthDialog(Context context, DataCenter dataCenter, C1463530o4y c1463530o4y) {
        return Single.just(Boolean.FALSE);
    }
}
