package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ContextTraceLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bwp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308800Bwp implements InterfaceC2359281HGx {
    public static final C308800Bwp a = new C308800Bwp();
    public static final ContextTraceLogger b = new ContextTraceLogger("ClearScreenFromPinchInjector", null);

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
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtSm1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtRm1;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        switch (eventName.hashCode()) {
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
            case 2041791848:
                if (!eventName.equals("livesdk_like")) {
                    return;
                }
                break;
            default:
                return;
        }
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        boolean z = true;
        if ((roomContextLIZLLL2 == null || (interfaceC1162204ZtRm1 = roomContextLIZLLL2.rm1()) == null || !interfaceC1162204ZtRm1.getValue().booleanValue()) && ((roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3)) == null || (interfaceC1162204ZtSm1 = roomContextLIZLLL.sm1()) == null || !interfaceC1162204ZtSm1.getValue().booleanValue())) {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf.booleanValue()) {
            boolValueOf.booleanValue();
            params.put("is_pinch_enter", ProfileManager.VERSION);
        }
        ContextTraceLogger contextTraceLogger = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inject is_pinch_enter: ");
        sb.append(z);
        contextTraceLogger.d(StringBuilderCache.release(sb));
    }
}
