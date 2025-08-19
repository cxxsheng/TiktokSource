package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.framework.storage.util.SceneType;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder;
import com.ss.android.ugc.aweme.storage.model.FetchFrontierStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.115K, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C115K implements WsDataReceiveListener {
    public static final C115K a = new C115K();

    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
    public final void onReceiveMsg(WsDataHolder it) {
        Intrinsics.checkNotNullParameter(it, "it");
        byte[] payload = it.getWsChannelMsg().getPayload();
        if (payload != null && payload.length != 0) {
            FetchFrontierStruct fetchFrontierStruct = (FetchFrontierStruct) GsonProtectorUtils.fromJson(new Gson(), new String(payload, Charsets.UTF_8), FetchFrontierStruct.class);
            if (fetchFrontierStruct.getSceneType() == 0) {
                return;
            }
            C115M c115m = SceneType.Companion;
            int sceneType = fetchFrontierStruct.getSceneType();
            c115m.getClass();
            SceneType sceneTypeLIZ = C115M.LIZ(sceneType);
            if (sceneTypeLIZ != null) {
                C115H.LIZ(sceneTypeLIZ, 2);
            }
        }
    }
}
