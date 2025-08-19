package com.bytedance.android.gamecp.hybrid_impl.jsb;

import X.AbstractC1412210mkC;
import X.AnonymousClass1208;
import X.C19720111yu;
import X.C19720211yv;
import X.C646030PFm;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.live.browser.jsbridge.base.GameGetUserProfileResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameGetUserProfileMethod extends AbstractC1412210mkC<C19720111yu, GameGetUserProfileResultModel> {
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onDestroy() {
        super.onDestroy();
        this.a.dispose();
    }

    public final void LJIIIIZZ(String str) throws JSONException {
        Disposable disposableI;
        if (str == null || str.length() == 0) {
            GameGetUserProfileResultModel gameGetUserProfileResultModel = new GameGetUserProfileResultModel();
            gameGetUserProfileResultModel.LIZ(GameGetUserProfileResultModel.Code.Failed);
            gameGetUserProfileResultModel.LIZJ("gameId is null or empty");
            finishWithResult(gameGetUserProfileResultModel);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("game_id", str);
        jSONObject.put("user_id", HostProxy.getHostService().getUserService().getCurUserId());
        try {
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null && (disposableI = iGameCPService.i(jSONObject, new ALambdaS923S0100000_39(this, 339), new ALambdaS976S0100000_39(this, 26))) != null) {
                AnonymousClass1208.LIZ(disposableI, this.a);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.hyb.js.GameGetUserProfileMethod", "fetuspor", "org/json/JSONException", ProfileManager.VERSION);
            GameGetUserProfileResultModel gameGetUserProfileResultModel2 = new GameGetUserProfileResultModel();
            gameGetUserProfileResultModel2.LIZ(GameGetUserProfileResultModel.Code.Failed);
            gameGetUserProfileResultModel2.LIZJ(e.getMessage());
            gameGetUserProfileResultModel2.LIZIZ(new C19720211yv());
            finishWithResult(gameGetUserProfileResultModel2);
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) throws JSONException {
        C19720111yu params = (C19720111yu) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean boolLIZIZ = params.LIZIZ();
        String strLIZ = params.LIZ();
        if (Intrinsics.areEqual(boolLIZIZ, Boolean.TRUE)) {
            if (HostProxy.getHostService().getHostBusiness().isEnablePersonalRecommend()) {
                LJIIIIZZ(strLIZ);
                return;
            }
            GameGetUserProfileResultModel gameGetUserProfileResultModel = new GameGetUserProfileResultModel();
            gameGetUserProfileResultModel.LIZ(GameGetUserProfileResultModel.Code.Success);
            gameGetUserProfileResultModel.LIZIZ(new C19720211yv());
            finishWithResult(gameGetUserProfileResultModel);
            return;
        }
        LJIIIIZZ(strLIZ);
    }
}
