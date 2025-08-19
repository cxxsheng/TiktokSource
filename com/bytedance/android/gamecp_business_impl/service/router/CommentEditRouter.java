package com.bytedance.android.gamecp_business_impl.service.router;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.router.route.IRouteAction;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CommentEditRouter implements IRouteAction {
    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String url, Bundle extra) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(extra, "extra");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.y(context, extra);
        }
        return Boolean.TRUE;
    }
}
