package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ydW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869350ydW implements InterfaceC1869310ydS {
    public static final C1869350ydW LIZ = new C1869350ydW();

    public final void LIZ(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        C1002310c54.LIZJ(eventName, params);
    }

    public final void LIZIZ(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        C1002310c54.LIZLLL(eventName, params);
    }
}
