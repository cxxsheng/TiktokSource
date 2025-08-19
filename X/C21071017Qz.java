package X;

import android.os.Bundle;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17Qz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21071017Qz implements IBackendHandler, C07VH {
    @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
    public final String LIZIZ() {
        return "dress";
    }

    @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
    public final /* synthetic */ boolean LIZJ() {
        return IBackendHandler.CC.$default$isList(this);
    }

    @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
    public final boolean LJFF() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
    public final String getPath() {
        return "/webcast/dress/list/";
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
        return C1413270mlu.class;
    }

    @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
    public final boolean enable() {
        return LiveInfraSettingKeys.LIVE_ROOM_BACKEND_BUSINESS_SWITCH.getValue().getDressBackendEnable();
    }

    @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
    public final JSONObject LIZ(Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILLIIL(jSONObject, "open", true);
        BaseMonitor.LJIIL(jSONObject, "biz_data_type", 1);
        InterfaceC21097617aV interfaceC21097617aV = C21097217aR.LIZ;
        BaseMonitor.LJIILJJIL(jSONObject, "version", C21097217aR.LIZJ);
        return jSONObject;
    }
}
