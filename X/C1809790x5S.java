package X;

import Y.ARunnableS41S1200000_35;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.service.protocol.host.method.IHostEventCallback;
import com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* renamed from: X.0x5S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1809790x5S extends IHostEventCallback {
    public final /* synthetic */ AppbrandLiveWindow LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1809790x5S(AppbrandLiveWindow appbrandLiveWindow) {
        super("live_lottery_state");
        this.LIZ = appbrandLiveWindow;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.host.method.IHostEventCallback
    public void onEventCallback(JSONObject jSONObject) {
        if (jSONObject != null) {
            BdpPool.runOnMainQuickly(new ARunnableS41S1200000_35(this, jSONObject.optString("to_state"), jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA), 3));
        }
    }
}
