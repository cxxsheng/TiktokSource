package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bUA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979430bUA {
    public static boolean LIZIZ;
    public static final Map<String, InterfaceC979460bUD> LIZ = new LinkedHashMap();
    public static final C979420bU9 LIZJ = new InterfaceC979460bUD() { // from class: X.0bU9
        @Override // X.InterfaceC979460bUD
        public final void onMessage(JSONObject message) {
            Intrinsics.checkNotNullParameter(message, "message");
            InterfaceC979460bUD interfaceC979460bUD = (InterfaceC979460bUD) ((LinkedHashMap) C979430bUA.LIZ).get(message.optString("life_homepage_fresh_type"));
            if (interfaceC979460bUD != null) {
                interfaceC979460bUD.onMessage(message);
            }
        }
    };
}
