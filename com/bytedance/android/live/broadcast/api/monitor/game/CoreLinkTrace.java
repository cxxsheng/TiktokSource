package com.bytedance.android.live.broadcast.api.monitor.game;

import X.AbstractC1451370nlM;
import X.C1451360nlL;
import X.C1451430nlS;
import X.C1451450nlU;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class CoreLinkTrace extends AbstractC1451370nlM {
    public static final CoreLinkTrace LJII = new CoreLinkTrace();

    @Override // X.AbstractC1451370nlM
    public final String LIZLLL() {
        return "game_broadcast_core_trace";
    }

    public final void LJIIJJI(C1451430nlS c1451430nlS) throws JSONException {
        LJI(MapsKt__MapsKt.hashMapOf(TuplesKt.to("trace_step", c1451430nlS.LIZ), TuplesKt.to("trace_code", String.valueOf(c1451430nlS.LIZIZ)), TuplesKt.to("trace_msg", c1451430nlS.LIZJ)));
        C1451450nlU c1451450nlULIZJ = AbstractC1451370nlM.LIZJ();
        JSONObject jSONObject = c1451450nlULIZJ.LIZ;
        BaseMonitor.LJIILJJIL(jSONObject, "trace_step", c1451430nlS.LIZ);
        BaseMonitor.LJIIL(jSONObject, "trace_code", c1451430nlS.LIZIZ);
        BaseMonitor.LJIILJJIL(jSONObject, "trace_msg", c1451430nlS.LIZJ);
        AbstractC1451370nlM.LJFF(this, jSONObject, c1451450nlULIZJ.LIZJ);
        C1451450nlU c1451450nlULIZJ2 = AbstractC1451370nlM.LIZJ();
        LJ(c1451430nlS.LIZIZ, c1451430nlS.LIZ, c1451430nlS.LIZJ, c1451450nlULIZJ2.LIZ, c1451450nlULIZJ2.LIZIZ, c1451450nlULIZJ2.LIZJ);
    }

    @JvmStatic
    public static final void LJIIIIZZ(LiveMode liveMode, String step) {
        Intrinsics.checkNotNullParameter(step, "step");
        CoreLinkTrace coreLinkTrace = LJII;
        coreLinkTrace.getClass();
        if (!AbstractC1451370nlM.LIZIZ(liveMode)) {
            return;
        }
        coreLinkTrace.LJIIJJI(new C1451430nlS(step, 0, ""));
    }

    @JvmStatic
    public static final void LJII(LiveMode liveMode, Object obj) throws JSONException {
        String string;
        int errorCode;
        C1451430nlS c1451430nlS;
        CoreLinkTrace coreLinkTrace = LJII;
        coreLinkTrace.getClass();
        if (AbstractC1451370nlM.LIZIZ(liveMode) && Intrinsics.areEqual("game_broadcast_core_trace_create_room_end", "game_broadcast_core_trace_create_room_end")) {
            if (obj == null) {
                c1451430nlS = new C1451430nlS("game_broadcast_core_trace_create_room_end", -1, "room info null");
            } else {
                if (obj instanceof Exception) {
                    if (obj instanceof ApiServerException) {
                        ApiServerException apiServerException = (ApiServerException) obj;
                        errorCode = apiServerException.getErrorCode();
                        string = apiServerException.getErrorMsg();
                        if (string == null && (string = apiServerException.getPrompt()) == null) {
                            string = "";
                        }
                    } else {
                        string = ((Throwable) obj).getMessage();
                        if (string == null) {
                            string = "unknown";
                        }
                        errorCode = -2;
                    }
                } else if (obj instanceof Room) {
                    if (Room.isValid((IRoom) obj)) {
                        C1451360nlL.LIZIZ(((Room) obj).getIdStr());
                        errorCode = 0;
                        string = "success";
                    } else {
                        errorCode = -3;
                        string = "room is not valid";
                    }
                } else {
                    string = obj.toString();
                    errorCode = -4;
                }
                c1451430nlS = new C1451430nlS("game_broadcast_core_trace_create_room_end", errorCode, string);
            }
            coreLinkTrace.LJIIJJI(c1451430nlS);
        }
    }

    @JvmStatic
    public static final void LJIIJ(String step, String msg, LiveMode liveMode) {
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(msg, "msg");
        CoreLinkTrace coreLinkTrace = LJII;
        coreLinkTrace.getClass();
        if (!AbstractC1451370nlM.LIZIZ(liveMode)) {
            return;
        }
        coreLinkTrace.LJIIJJI(new C1451430nlS(step, 0, msg));
    }

    @JvmStatic
    public static final void LJIIIZ(LiveMode liveMode, String step, int i, String msg) {
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(msg, "msg");
        CoreLinkTrace coreLinkTrace = LJII;
        coreLinkTrace.getClass();
        if (!AbstractC1451370nlM.LIZIZ(liveMode)) {
            return;
        }
        coreLinkTrace.LJIIJJI(new C1451430nlS(step, i, msg));
    }
}
