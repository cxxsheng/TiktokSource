package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cRE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016050cRE {
    public static String LIZ(Js2NativeEvent js2NativeEvent, String str) {
        String string;
        XReadableMap params = js2NativeEvent.getParams();
        if (params != null && (string = params.getString("open_session_id")) != null && string.length() != 0) {
            if (Intrinsics.areEqual(str, string)) {
                return null;
            }
            return "open_id_mismatch";
        }
        return "empty_session_id";
    }
}
