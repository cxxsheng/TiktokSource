package X;

import android.os.Bundle;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17Qy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21070917Qy implements IBackendHandler, C07VH {
    @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
    public final String LIZIZ() {
        return "luckybox";
    }

    @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
    public final boolean LIZJ() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
    public final boolean LJFF() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
    public final String getPath() {
        return "webcast_luckybox_box_list";
    }

    @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
    public final /* synthetic */ boolean isPBWithoutBody() {
        return IBackendHandler.CC.$default$isPBWithoutBody(this);
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
    public final /* synthetic */ boolean returnOriginalResponse() {
        return IBackendHandler.CC.$default$returnOriginalResponse(this);
    }

    @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
    public final Class<?> LIZLLL() {
        return ILuckyBoxResponseData.class;
    }

    @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
    public final boolean enable() {
        if (LiveInfraSettingKeys.LIVE_ROOM_BACKEND_BUSINESS_SWITCH.getValue().getLuckyboxBackendEnable() && C671060QDt.LIZIZ().getLuckyBoxType() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
    public final JSONObject LIZ(Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILLIIL(jSONObject, "open", true);
        BaseMonitor.LJIIL(jSONObject, "biz_data_type", 2);
        return jSONObject;
    }
}
