package X;

import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameBizEvent;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* renamed from: X.12CE, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12CE implements BusinessListener {
    public final /* synthetic */ IXPlayApiForLive.BusinessListener LIZ;

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
    public final void cloudFileTransfer(String str, String[] strArr, String str2, Function2<? super Boolean, ? super String, Unit> function2) {
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
    public final void onReceivePodInfo(JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
    public final void showShareImageDialog(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
    public final void onReceiveAuthRequest() {
        this.LIZ.onReceiveAuthRequest();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
    public final void onReceiveExitGameRequest() {
        this.LIZ.onReceiveExitGameRequest();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
    public final void onReceiveRealNameAuthRequest() {
        this.LIZ.onReceiveRealNameAuthRequest();
    }

    public C12CE(IXPlayApiForLive.BusinessListener businessListener) {
        this.LIZ = businessListener;
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
    public final void onCommonNotify(Map<String, Object> map) {
        this.LIZ.onCommonNotify(map);
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
    public final void onReceiveCustomMsg(String str) {
        this.LIZ.onReceiveCustomMsg(str);
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
    public final void onReceiveMiddlewareCustomMsg(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.LIZ.onReceiveMiddlewareCustomMsg(jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
    public void onCommonBizEvent(CloudGameBizEvent cloudGameBizEvent) {
        this.LIZ.onCommonBizEvent(new IXPlayApiForLive.CloudGameBizEvent(cloudGameBizEvent.getCode(), cloudGameBizEvent.getData()));
    }
}
