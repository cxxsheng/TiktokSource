package X;

import Y.ARunnableS347S0100000_11;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.service.protocol.host.method.IHostEventCallback;
import com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow;
import org.json.JSONObject;

/* renamed from: X.0JGq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C493450JGq extends IHostEventCallback {
    public final /* synthetic */ AppbrandLiveWindow LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C493450JGq(AppbrandLiveWindow appbrandLiveWindow) {
        super("live_room_lifecycle_event");
        this.LIZ = appbrandLiveWindow;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.host.method.IHostEventCallback
    public void onEventCallback(JSONObject jSONObject) {
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("event");
            strOptString.getClass();
            if (!strOptString.equals("onDestroy") && !strOptString.equals("onResume")) {
                return;
            }
            BdpPool.runOnMainQuickly(new ARunnableS347S0100000_11(this, 39));
        }
    }
}
