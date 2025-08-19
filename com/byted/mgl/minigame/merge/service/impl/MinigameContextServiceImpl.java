package com.byted.mgl.minigame.merge.service.impl;

import X.C0IZ9;
import X.C473260IaP;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppSchemaParseHelper;
import com.bytedance.minigame.merge.appbase.service.protocol.game.AbsMinigameContextService;
import com.minigame.merge.miniapp.activity.OpenSchemaHostStackRelayActivity;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MinigameContextServiceImpl extends AbsMinigameContextService {
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.game.AbsMinigameContextService
    public Class<? extends FragmentActivity> getHostStackOpenSchemaActivity() {
        return OpenSchemaHostStackRelayActivity.class;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.game.AbsMinigameContextService
    public String getLocationFromSchema(SchemaInfo schemaInfo) {
        return MiniAppSchemaParseHelper.INSTANCE.getLocation(schemaInfo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MinigameContextServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.game.AbsMinigameContextService
    public void sendEvent(String event, JSONObject params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ(event, getAppContext(), null, null);
        c473260IaPLIZ.LIZ.addKVJsonObject(params);
        c473260IaPLIZ.LIZ();
    }
}
