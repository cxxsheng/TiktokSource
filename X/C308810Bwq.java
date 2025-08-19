package X;

import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ContextTraceLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bwq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308810Bwq implements InterfaceC2359281HGx {
    public static final C308810Bwq a = new C308810Bwq();
    public static final ContextTraceLogger b = new ContextTraceLogger("FromRequestIdInjector", null);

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
        InterfaceC1702506eq interfaceC1702506eq;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        switch (eventName.hashCode()) {
            case -1837102167:
                if (!eventName.equals("livesdk_fans_club_join_success")) {
                    return;
                }
                break;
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
            case 21313630:
                if (!eventName.equals("livesdk_audience_live_message")) {
                    return;
                }
                break;
            case 516631638:
                if (!eventName.equals("livesdk_send_gift")) {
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
            case 2041791848:
                if (!eventName.equals("livesdk_like")) {
                    return;
                }
                break;
            default:
                return;
        }
        String str = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702506eq = (InterfaceC1702506eq) roomContextLIZLLL.I4.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[103])) != null) {
            str = (String) interfaceC1702506eq.getValue();
        }
        params.put("from_request_id", str);
        ContextTraceLogger contextTraceLogger = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inject from_request_id ");
        sb.append(str);
        contextTraceLogger.d(StringBuilderCache.release(sb));
    }
}
