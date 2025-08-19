package com.bytedance.android.gamecp.common.utils;

import X.C1232870i4w;
import com.bytedance.android.gamecp.common.model.ShowCardResult;
import com.bytedance.android.gamecp.common.monitor.LiveTracingMonitor;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameOrderMonitor extends C1232870i4w {
    public static final GameOrderMonitor LIZ = new GameOrderMonitor();
    public static final LiveTracingMonitor.EventModule LIZIZ = LiveTracingMonitor.EventModule.GAME_ORDER;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class OrderCardSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ OrderCardSource[] $VALUES;
        public static final OrderCardSource ENTER_ROOM;
        public static final OrderCardSource IM;
        public final String value;

        public static EnumEntries<OrderCardSource> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static OrderCardSource[] values() {
            return (OrderCardSource[]) $VALUES.clone();
        }

        static {
            OrderCardSource orderCardSource = new OrderCardSource("IM", 0, "IM");
            IM = orderCardSource;
            OrderCardSource orderCardSource2 = new OrderCardSource("ENTER_ROOM", 1, "enterRoom");
            ENTER_ROOM = orderCardSource2;
            OrderCardSource[] orderCardSourceArr = {orderCardSource, orderCardSource2};
            $VALUES = orderCardSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(orderCardSourceArr);
        }

        public static OrderCardSource valueOf(String str) {
            return (OrderCardSource) Enum.valueOf(OrderCardSource.class, str);
        }

        public OrderCardSource(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public final void LIZJ(JSONObject jSONObject, boolean z) {
        String strOptString;
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (!z) {
            String str = "";
            if (jSONObject != null && (strOptString = jSONObject.optString(PushMessageHelper.ERROR_MESSAGE, "")) != null) {
                str = strOptString;
            }
            C1232870i4w.LIZIZ(jSONObject2, "error_msg", str);
            int iOptInt = -1;
            if (jSONObject != null) {
                iOptInt = jSONObject.optInt("status_code", -1);
            }
            C1232870i4w.LIZ(jSONObject2, "error_code", iOptInt);
        }
        LIZLLL(this, "ttlive_reserve_game_playgroup_join", z, jSONObject2, jSONObject3, 20);
    }

    public final void LJ(OrderCardSource type, ShowCardResult result) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getCode() == 0) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            C1232870i4w.LIZIZ(jSONObject, "type", type.getValue());
            LIZLLL(this, "ttlive_reserve_game_receive_show_card_signal", true, jSONObject2, jSONObject, 20);
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        C1232870i4w.LIZIZ(jSONObject3, "error_msg", result.getMsg());
        C1232870i4w.LIZ(jSONObject3, "error_code", result.getCode());
        LIZLLL(this, "ttlive_reserve_game_show_card_all", false, jSONObject3, null, 52);
    }

    public static void LIZLLL(GameOrderMonitor gameOrderMonitor, String str, boolean z, JSONObject jSONObject, JSONObject jSONObject2, int i) throws JSONException {
        JSONObject jSONObject3;
        if ((i & 8) != 0) {
            jSONObject = new JSONObject();
        }
        if ((i & 16) != 0) {
            jSONObject3 = new JSONObject();
        } else {
            jSONObject3 = null;
        }
        if ((i & 32) != 0) {
            jSONObject2 = new JSONObject();
        }
        gameOrderMonitor.getClass();
        C1232870i4w.LIZ(jSONObject2, "status", !z ? 1 : 0);
        LiveTracingMonitor.LIZJ(str, LIZIZ, jSONObject2, jSONObject3, jSONObject);
    }
}
