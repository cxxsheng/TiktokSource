package X;

import Y.AConsumerS173S0000000_2;
import Y.AConsumerS268S0200000_2;
import Y.AObjectS64S0200000_2;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.minigame.SeiMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.04I8, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04I8 extends AbstractC1132304Og<LiveContext> {
    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.AbstractC1132304Og
    public final void LJ(C1116204Ib c1116204Ib) {
        if (c1116204Ib.LJIJ != null) {
            C1875507Gc.LIZ = 0;
            C1875507Gc.LIZJ = true;
            C1875507Gc.LIZLLL = 1.0f;
            C1875507Gc.LJ = false;
            ALogger.d("SandwichBorderInfo", "LandscapePicTypeSettingManager onExitRoom");
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJFF(C1116204Ib c1116204Ib) {
        ((C1116504Ie) c1116204Ib.LIZIZ("RoomDataConst_live_room_player_context")).LIZLLL.getEventHub().getSeiUpdate().observe(c1116204Ib.LJII, new AObjectS64S0200000_2(this, c1116204Ib, 10));
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIIZ(C1116204Ib context) {
        RoomSession roomSession = C04IU.LIZJ(context).LIZLLL;
        if (roomSession != null) {
            C281190AtO.cl1(roomSession.LJIIL);
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJI(C1116204Ib c1116204Ib, C04JK c04jk) {
        c1116204Ib.LJJI.add(RxBus.LIZJ().LIZIZ(C04O3.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS268S0200000_2(this, c1116204Ib, 22), new AConsumerS173S0000000_2(7)));
    }

    public static void LJIILL(C1116204Ib c1116204Ib, String str) {
        C04IW c04iwLIZJ = C04IU.LIZJ(c1116204Ib);
        RoomSession roomSession = c04iwLIZJ.LIZLLL;
        if (roomSession.LJIILLIIL == LiveMode.SCREEN_RECORD && roomSession.LJLLLLLL != null && TextUtils.equals(c04iwLIZJ.LIZLLL.LJLLLLLL.livePlatformSource, "timor_game") && C04MB.LIZ.getValue().LIZIZ() && str != null) {
            try {
                if (str.contains("sei_key_timor_live")) {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("sei_key_timor_live");
                    SeiMessage seiMessage = new SeiMessage(jSONObjectOptJSONObject.optInt("msg_type"), jSONObjectOptJSONObject.optString("action_type"), jSONObjectOptJSONObject.optString("msg"));
                    DataCenter dataCenter = c04iwLIZJ.LIZLLL.LJI;
                    if (dataCenter != null) {
                        dataCenter.lambda$put$1("data_sei_message", seiMessage);
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.gam.roo40", "sseimefomiga", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }
}
