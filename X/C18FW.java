package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.ss.android.ugc.aweme.live_ad.model.BizTag;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18FW, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18FW {
    public IRoomState LIZ;
    public Context LIZIZ;
    public boolean LIZJ;
    public Runnable LIZLLL;
    public boolean LJ;

    public final IRoomState LIZIZ() {
        IRoomState iRoomState = this.LIZ;
        if (iRoomState != null) {
            return iRoomState;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentRoomState");
        return null;
    }

    public final String LIZ() {
        if (TextUtils.equals("ad_union", C21296618Ft.LIZIZ(LIZIZ()))) {
            return BizTag.AdUnion.getStringValue();
        }
        if (!TextUtils.equals("general_search", C21296618Ft.LIZIZ(LIZIZ())) && !TextUtils.equals("ad_link_search", C21296618Ft.LIZIZ(LIZIZ()))) {
            if (TextUtils.equals("ad_link_goldtask", C21296618Ft.LIZIZ(LIZIZ()))) {
                return BizTag.GoldTask.getStringValue();
            }
            if (TextUtils.equals("ad_link_reward", C21296618Ft.LIZIZ(LIZIZ()))) {
                return BizTag.Reward.getStringValue();
            }
            String strLIZIZ = C21296618Ft.LIZIZ(LIZIZ());
            if (strLIZIZ != null && StringsKt__StringsJVMKt.startsWith$default(strLIZIZ, "byteunion", false, 2, null)) {
                return BizTag.ByteUnion.getStringValue();
            }
            return BizTag.Webcast.getStringValue();
        }
        return BizTag.Search.getStringValue();
    }

    public final void LIZJ(String str, boolean z, boolean z2) throws JSONException {
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("is_ad", Boolean.valueOf(z));
            if (str == null) {
                str = "";
            }
            jSONObject.putOpt("coupon_token", str);
            jSONObject.putOpt("is_optimize", Boolean.valueOf(z2));
            jSONObject.putOpt("from_click_event", Boolean.FALSE);
            jSONObject.putOpt("room_id", LIZIZ().getRoomId());
            iAppLogDepend.onEventV3Json("qcpx_coupon_request", jSONObject);
        }
    }
}
