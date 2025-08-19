package com.bytedance.android.live.broadcastgame.opengame.auth;

import X.C1462550o3O;
import X.C1465560o8F;
import X.C1466600o9v;
import X.C1468320oCh;
import X.C1473830oLa;
import X.C1475170oNk;
import com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.bdp.live.livecontainer.sonicgame.AuthCallback;
import com.bytedance.bdp.live.livecontainer.sonicgame.AuthResult;
import com.bytedance.bdp.live.livecontainer.sonicgame.SettingCallback;
import com.bytedance.bdp.live.livecontainer.sonicgame.SonicMethodManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class OpenSonicAuthService extends OpenBaseAuthService {
    public final PluginContext a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenSonicAuthService(PluginContext pluginContext) {
        super(pluginContext);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.a = pluginContext;
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.auth.OpenBaseAuthService
    public final void LIZ(String appId, C1468320oCh callback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        SonicMethodManager.INSTANCE.getAuthSetting(appId, callback);
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.auth.OpenBaseAuthService
    public final void LIZIZ(String appId, final SettingCallback callback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        SonicMethodManager.INSTANCE.openAuthSetting(appId, new SettingCallback() { // from class: X.0o6h
            @Override // com.bytedance.bdp.live.livecontainer.sonicgame.SettingCallback
            public final void onFail(String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                callback.onFail(errMsg);
            }

            @Override // com.bytedance.bdp.live.livecontainer.sonicgame.SettingCallback
            public final void onSuccess(JSONObject result) {
                Intrinsics.checkNotNullParameter(result, "result");
                callback.onSuccess(result);
            }

            @Override // com.bytedance.bdp.live.livecontainer.sonicgame.SettingCallback
            public final void onStatus(String status, JSONObject data) {
                String str;
                Intrinsics.checkNotNullParameter(status, "status");
                Intrinsics.checkNotNullParameter(data, "data");
                if (Intrinsics.areEqual(status, "onSettingClick")) {
                    long j = this.a.getPluginInfo().LIZ;
                    String gameName = this.a.getPluginInfo().LIZIZ(this.a.isAnchor());
                    String gameCategory = ((BootInfoService) this.a.getService(BootInfoService.class)).LJ();
                    String strOptString = data.optString("status");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String strOptString2 = data.optString("authScope");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    Intrinsics.checkNotNullParameter(gameName, "gameName");
                    Intrinsics.checkNotNullParameter(gameCategory, "gameCategory");
                    ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                    Pair[] pairArr = new Pair[7];
                    pairArr[0] = TuplesKt.to("game_id", String.valueOf(j));
                    pairArr[1] = TuplesKt.to("game_name", gameName);
                    pairArr[2] = TuplesKt.to("game_category", gameCategory);
                    pairArr[3] = TuplesKt.to("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
                    if (Intrinsics.areEqual(strOptString2, "scope.userInfo")) {
                        str = "user_info";
                    } else {
                        str = strOptString2;
                    }
                    pairArr[4] = TuplesKt.to("certification_mode", str);
                    if (Intrinsics.areEqual(strOptString2, "scope.userInfo")) {
                        strOptString2 = "user_info";
                    }
                    pairArr[5] = TuplesKt.to("button_clicked", strOptString2);
                    pairArr[6] = TuplesKt.to("status", strOptString);
                    iLiveLoggerLIZLLL.sendLog("livesdk_little_game_authority_setting", MapsKt__MapsKt.mapOf(pairArr), Room.class);
                }
                callback.onStatus(status, data);
            }
        });
    }

    public final void LIZLLL(List result, JSONObject extraStrictPermission) {
        boolean z;
        Intrinsics.checkNotNullParameter(extraStrictPermission, "extraStrictPermission");
        Intrinsics.checkNotNullParameter(result, "result");
        Iterator it = result.iterator();
        while (it.hasNext()) {
            AuthResult authResult = (AuthResult) it.next();
            boolean zOptBoolean = extraStrictPermission.optBoolean(authResult.getAuthScope());
            long j = this.a.getPluginInfo().LIZ;
            String strLIZIZ = this.a.getPluginInfo().LIZIZ(this.a.isAnchor());
            String strLJ = ((BootInfoService) this.a.getService(BootInfoService.class)).LJ();
            if (!authResult.isFirstGrant() && !zOptBoolean) {
                z = false;
            } else {
                z = true;
            }
            C1462550o3O.LIZJ(j, strLIZIZ, strLJ, authResult.getAuthResult(), authResult.getAuthScope(), z);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.auth.OpenBaseAuthService
    public final void LIZJ(String appId, List requestList, JSONObject extra, final C1473830oLa callback) throws JSONException {
        C1466600o9v c1466600o9v;
        List<C1475170oNk> list;
        Map<String, Long> map;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(requestList, "requestList");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final JSONObject jSONObject = new JSONObject();
        List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) requestList);
        Iterator it = requestList.iterator();
        while (it.hasNext()) {
            String authScope = (String) it.next();
            BootInfoService bootInfoService = (BootInfoService) this.a.getService(BootInfoService.class);
            bootInfoService.getClass();
            Intrinsics.checkNotNullParameter(authScope, "authScope");
            C1465560o8F c1465560o8FLIZJ = bootInfoService.LIZJ();
            if (c1465560o8FLIZJ != null && (c1466600o9v = c1465560o8FLIZJ.LIZIZ) != null && (list = c1466600o9v.LIZ) != null) {
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    C1475170oNk c1475170oNk = (C1475170oNk) it2.next();
                    if (Intrinsics.areEqual("getUserInfoV2", c1475170oNk.LIZ) && (map = c1475170oNk.LIZLLL) != null) {
                        Long l = map.get(authScope);
                        if (l != null) {
                            long jLongValue = l.longValue();
                            if (jLongValue == 2) {
                                jSONObject.put(authScope, true);
                            } else if (jLongValue == 0) {
                            }
                        }
                    }
                }
            }
            mutableList.remove(authScope);
        }
        extra.put("strictPermission", jSONObject);
        if (mutableList.isEmpty()) {
            Iterator it3 = requestList.iterator();
            while (it3.hasNext()) {
                C1462550o3O.LIZJ(this.a.getPluginInfo().LIZ, this.a.getPluginInfo().LIZIZ(this.a.isAnchor()), ((BootInfoService) this.a.getService(BootInfoService.class)).LJ(), "not_authorized", (String) it3.next(), false);
            }
            callback.onSuccess(new ArrayList());
            return;
        }
        SonicMethodManager.INSTANCE.startAuthorize(appId, mutableList, extra, new AuthCallback() { // from class: X.0oCf
            @Override // com.bytedance.bdp.live.livecontainer.sonicgame.AuthCallback
            public final void onFail(String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                callback.onFail(errMsg);
            }

            @Override // com.bytedance.bdp.live.livecontainer.sonicgame.AuthCallback
            public final void onDeny(List<AuthResult> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                callback.onDeny(result);
                this.LIZLLL(result, jSONObject);
            }

            @Override // com.bytedance.bdp.live.livecontainer.sonicgame.AuthCallback
            public final void onSuccess(List<AuthResult> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                callback.onSuccess(result);
                this.LIZLLL(result, jSONObject);
            }
        });
    }
}
