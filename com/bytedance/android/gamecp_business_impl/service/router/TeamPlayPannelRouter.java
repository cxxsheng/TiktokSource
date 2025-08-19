package com.bytedance.android.gamecp_business_impl.service.router;

import X.C1EWE;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.IGameCpInstantPlayService;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.router.route.IRouteAction;

/* loaded from: classes35.dex */
public final class TeamPlayPannelRouter implements IRouteAction {
    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        IGameCpInstantPlayService instantPlayService;
        C1EWE.LIZIZ(4, "TeamPlayRouter", "open()");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null && (instantPlayService = gameCPService.getInstantPlayService()) != null) {
            instantPlayService.openTeamPlayPanel(context, str, bundle);
            return null;
        }
        return null;
    }
}
