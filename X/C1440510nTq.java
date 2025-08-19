package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nTq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1440510nTq implements InterfaceC2359281HGx {
    public static final C1440510nTq a = new C1440510nTq();
    public static LiveMode b = LiveMode.UNDEFINED;

    @Override // X.InterfaceC2359281HGx
    public final void A1() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void LJJJLIIL() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void f9(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        switch (eventName.hashCode()) {
            case -1797048300:
                if (!eventName.equals("livesdk_anchor_welfare_confirm")) {
                    return;
                }
                break;
            case -1138677207:
                if (!eventName.equals("livesdk_anchor_welfare_show")) {
                    return;
                }
                break;
            case -953918500:
                if (!eventName.equals("livesdk_anchor_welfare_click")) {
                    return;
                }
                break;
            case 347525552:
                if (!eventName.equals("livesdk_anchor_welfare_frequency")) {
                    return;
                }
                break;
            case 515553751:
                if (!eventName.equals("livesdk_anchor_welfare_delete")) {
                    return;
                }
                break;
            default:
                return;
        }
        String strLIZJ = C1444670naY.LIZJ(b);
        if (strLIZJ.length() <= 0) {
            return;
        }
        params.put("live_type", strLIZJ);
    }
}
