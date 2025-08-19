package X;

import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameBizEvent;
import com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameBizInterface;
import com.ss.android.ugc.aweme.plugin.xground.player.api.DependCallBack;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* renamed from: X.12CB, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12CB implements BusinessListener {
    public final /* synthetic */ IXPlayApiForLive.PlayerListener LIZ;
    public final /* synthetic */ C19759612Cp LIZIZ;

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
    public final void cloudFileTransfer(String str, String[] strArr, String str2, Function2<? super Boolean, ? super String, Unit> function2) {
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
    public final void onReceiveExitGameRequest() {
        C1EWE.LIZIZ(4, "XplayApiImpl", "onReceiveExitGameRequest");
        this.LIZ.onReceiveExitGameRequest();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
    public final void onReceiveRealNameAuthRequest() {
        C1EWE.LIZIZ(6, "XplayApiImpl", "onReceiveRealNameAuthRequest!");
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
    public final void onReceiveAuthRequest() {
        CloudGameBizInterface cloudGameBizInterface = this.LIZIZ.LIZIZ;
        final IXPlayApiForLive.PlayerListener playerListener = this.LIZ;
        cloudGameBizInterface.auth(new DependCallBack() { // from class: X.12CC
            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.DependCallBack
            public final void onResult(int i, String str, Map map) {
                C12CB c12cb = this.LIZ;
                IXPlayApiForLive.PlayerListener playerListener2 = playerListener;
                c12cb.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceiveAuthRequest code == ");
                sb.append(i);
                sb.append(" msg = ");
                sb.append(str);
                C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb));
                playerListener2.onReceiveLoginResult(i, str);
            }
        });
        C19759612Cp c19759612Cp = this.LIZIZ;
        if (c19759612Cp.LJII != null) {
            ThreadUtils.LIZ(c19759612Cp.LJII);
        }
        c19759612Cp.LJII = null;
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
    public final void onCommonNotify(Map<String, Object> map) {
        this.LIZ.onCommonNotify(map);
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
    public final void onReceivePodInfo(JSONObject jSONObject) {
        IXPlayApiForLive.PlayerListener playerListener = this.LIZ;
        if (playerListener != null) {
            playerListener.onReceivePodInfo(jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
    public void onCommonBizEvent(CloudGameBizEvent cloudGameBizEvent) {
        this.LIZ.onCommonBizEvent(cloudGameBizEvent.getCode(), cloudGameBizEvent.getData());
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
    public final void onReceiveCustomMsg(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveCustomMsg msg = ");
        sb.append(str);
        C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb));
        this.LIZ.onReceiveCustomMsg(str);
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
    public final void onReceiveMiddlewareCustomMsg(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.LIZ.LJJIFFI(jSONObject.optString("action"), jSONObject.optJSONObject("data"));
        }
    }

    public C12CB(C19759612Cp c19759612Cp, IXPlayApiForLive.PlayerListener playerListener) {
        this.LIZIZ = c19759612Cp;
        this.LIZ = playerListener;
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
    public final void showShareImageDialog(String str, boolean z) {
        this.LIZ.showShareImageDialog(str, z);
    }
}
