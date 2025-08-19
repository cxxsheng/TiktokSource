package X;

import android.os.Bundle;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.profit.vote.transfer.IVoteListModel;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aRE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939170aRE implements IBackendHandler, C07VH {
    @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
    public final String LIZIZ() {
        return "voteList";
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
        return "webcast_gift_vote_list";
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
        return IVoteListModel.class;
    }

    @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
    public final boolean enable() {
        return LiveInfraSettingKeys.LIVE_ROOM_BACKEND_BUSINESS_SWITCH.getValue().getVoteBackendEnable();
    }

    @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
    public final JSONObject LIZ(Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILLIIL(jSONObject, "open", true);
        BaseMonitor.LJIILJJIL(jSONObject, "biz_data_type", "pb");
        BaseMonitor.LJIILJJIL(jSONObject, "request_source", "enter_room");
        return jSONObject;
    }
}
