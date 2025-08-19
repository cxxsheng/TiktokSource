package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.utils.SCXMonitor;
import com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameBizEvent;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XplayViewInterface;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12DT, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12DT {
    public final XplayViewInterface LIZ;
    public final Function1<String, Unit> LIZIZ;
    public final C0JL8 LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0JL8] */
    public C12DT(XplayViewInterface xplayViewInterface, Function1<? super String, Unit> onReceiveUnityMsg) {
        Intrinsics.checkNotNullParameter(xplayViewInterface, "xplayViewInterface");
        Intrinsics.checkNotNullParameter(onReceiveUnityMsg, "onReceiveUnityMsg");
        this.LIZ = xplayViewInterface;
        this.LIZIZ = onReceiveUnityMsg;
        this.LIZJ = new BusinessListener() { // from class: X.0JL8
            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void onReceiveExitGameRequest() {
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void onReceiveAuthRequest() {
                BusinessListener.DefaultImpls.onReceiveAuthRequest(this);
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void onReceiveRealNameAuthRequest() {
                BusinessListener.DefaultImpls.onReceiveRealNameAuthRequest(this);
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public void onCommonBizEvent(CloudGameBizEvent cloudGameBizEvent) {
                BusinessListener.DefaultImpls.onCommonBizEvent(this, cloudGameBizEvent);
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void onCommonNotify(Map<String, Object> map) {
                BusinessListener.DefaultImpls.onCommonNotify(this, map);
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void onReceiveMiddlewareCustomMsg(JSONObject jSONObject) {
                BusinessListener.DefaultImpls.onReceiveMiddlewareCustomMsg(this, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void onReceivePodInfo(JSONObject jSONObject) {
                BusinessListener.DefaultImpls.onReceivePodInfo(this, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void onReceiveCustomMsg(String str) {
                BusinessListener.DefaultImpls.onReceiveCustomMsg(this, str);
                if (str == null) {
                    return;
                }
                try {
                    this.LIZ.LIZIZ.invoke(str);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.scx.eng.xpl.cha1.XplayMsgChannel$XplayMsgListener", "orec1cusms", "java/lang/Exception", ProfileManager.VERSION);
                    SCXMonitor.LIZIZ("xplay_onReceiveCustomMsg", e);
                }
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void showShareImageDialog(String str, boolean z) {
                BusinessListener.DefaultImpls.showShareImageDialog(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void cloudFileTransfer(String str, String[] strArr, String str2, Function2<? super Boolean, ? super String, Unit> function2) {
                BusinessListener.DefaultImpls.cloudFileTransfer(this, str, strArr, str2, function2);
            }
        };
        xplayViewInterface.sendCustomMessage("_message_for_connect_ws_", new C12DV(null));
    }
}
