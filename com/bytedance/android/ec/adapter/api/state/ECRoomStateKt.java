package com.bytedance.android.ec.adapter.api.state;

import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECRoomStateKt {
    public static final String toContextProvider(ECRoomState eCRoomState) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(toJSONObject(eCRoomState));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static final JSONObject toJSONObject(ECRoomState eCRoomState) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (eCRoomState != null) {
            jSONObject.put("roomID", eCRoomState.getRoomId());
            jSONObject.put("roomAnchorID", eCRoomState.getRoomAnchorId());
            jSONObject.put("roomAnchorSecID", eCRoomState.getRoomAnchorSecId());
            jSONObject.put("isAnchor", eCRoomState.isAnchor());
            jSONObject.put("isFollowed", eCRoomState.isFollowed());
            jSONObject.put("ecomLiveParams", new JSONObject(eCRoomState.getEnterRoomParams()));
            jSONObject.put("reportParams", new JSONObject(eCRoomState.getReportParams()));
        }
        return jSONObject;
    }
}
