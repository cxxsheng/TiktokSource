package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ContextTraceLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bwo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308790Bwo implements InterfaceC2359281HGx {
    public static final C308790Bwo a = new C308790Bwo();
    public static final ContextTraceLogger b = new ContextTraceLogger("TrialLiveInjector", null);

    @Override // X.InterfaceC2359281HGx
    public final void A1() {
        b.d("removed");
    }

    @Override // X.InterfaceC2359281HGx
    public final void LJJJLIIL() {
        b.d("added");
    }

    @Override // X.InterfaceC2359281HGx
    public final void f9(String eventName, Map<String, String> params) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        switch (eventName.hashCode()) {
            case -1122536402:
                if (!eventName.equals("livesdk_share")) {
                    return;
                }
                break;
            case -1115849514:
                if (!eventName.equals("livesdk_live_duration")) {
                    return;
                }
                break;
            case -1103263308:
                if (!eventName.equals("livesdk_dislike")) {
                    return;
                }
                break;
            case -804282046:
                if (!eventName.equals("livesdk_follow")) {
                    return;
                }
                break;
            case -597919004:
                if (!eventName.equals("livesdk_live_click_user")) {
                    return;
                }
                break;
            case -546689387:
                if (!eventName.equals("livesdk_live_user_report_submit_success")) {
                    return;
                }
                break;
            case -505186085:
                if (!eventName.equals("livesdk_unfollow")) {
                    return;
                }
                break;
            case 21313630:
                if (!eventName.equals("livesdk_audience_live_message")) {
                    return;
                }
                break;
            case 479193863:
                if (!eventName.equals("livesdk_rec_live_play")) {
                    return;
                }
                break;
            case 516631638:
                if (!eventName.equals("livesdk_send_gift")) {
                    return;
                }
                break;
            case 516908681:
                if (!eventName.equals("livesdk_send_prop")) {
                    return;
                }
                break;
            case 963627730:
                if (!eventName.equals("livesdk_report_submit")) {
                    return;
                }
                break;
            case 1059589542:
                if (!eventName.equals("livesdk_live_user_report")) {
                    return;
                }
                break;
            case 1499179894:
                if (!eventName.equals("livesdk_live_play")) {
                    return;
                }
                break;
            case 1499265855:
                if (!eventName.equals("livesdk_live_show")) {
                    return;
                }
                break;
            case 1744840954:
                if (!eventName.equals("livesdk_send_barrage")) {
                    return;
                }
                break;
            case 1763681274:
                if (!eventName.equals("livesdk_live_window_duration_v2")) {
                    return;
                }
                break;
            case 2009019068:
                if (!eventName.equals("livesdk_recharge_success")) {
                    return;
                }
                break;
            case 2022034541:
                if (!eventName.equals("livesdk_watch_onemin")) {
                    return;
                }
                break;
            case 2041791848:
                if (!eventName.equals("livesdk_like")) {
                    return;
                }
                break;
            default:
                return;
        }
        Integer numValueOf = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (numValueOf = Integer.valueOf(value.visibilityRange)) != null) {
            params.put("visibility_range", String.valueOf(numValueOf.intValue()));
        }
        ContextTraceLogger contextTraceLogger = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inject visibility_range: ");
        sb.append(numValueOf);
        contextTraceLogger.d(StringBuilderCache.release(sb));
    }
}
