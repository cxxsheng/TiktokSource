package X;

import com.bytedance.gamecenter.base.order.GWaitDownloadSDKInit;
import com.bytedance.gamecenter.base.order.SdkInitStatusEnum;
import com.bytedance.gamecenter.base.order.ws.impl.OrderDownloadByWebSocketImpl;
import org.json.JSONObject;

/* renamed from: X.11ND, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11ND implements C11NJ {
    public final /* synthetic */ OrderDownloadByWebSocketImpl LIZ;
    public final /* synthetic */ JSONObject LIZIZ;

    @Override // X.C11NJ
    public final void LIZ(boolean z) {
        if (z) {
            this.LIZ.LJI(this.LIZIZ, SdkInitStatusEnum.INIT_FINISH);
        } else {
            this.LIZ.LJI(this.LIZIZ, SdkInitStatusEnum.WAIT_INIT);
        }
        GWaitDownloadSDKInit.LIZIZ(this);
    }

    public C11ND(OrderDownloadByWebSocketImpl orderDownloadByWebSocketImpl, JSONObject jSONObject) {
        this.LIZ = orderDownloadByWebSocketImpl;
        this.LIZIZ = jSONObject;
    }
}
