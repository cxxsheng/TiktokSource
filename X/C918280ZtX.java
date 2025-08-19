package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZtX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C918280ZtX implements InterfaceC2359281HGx {
    public static boolean a = true;
    public static long b;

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
        if (Intrinsics.areEqual(eventName, "livesdk_room_enter_success")) {
            if (a) {
                b = System.currentTimeMillis();
                a = false;
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(eventName, "livesdk_live_leave")) {
            return;
        }
        params.put("duration_session", String.valueOf(System.currentTimeMillis() - b));
        a = true;
        b = 0L;
    }
}
