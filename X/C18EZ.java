package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18EZ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18EZ {
    public final HashMap<String, JSONObject> LIZ = new HashMap<>();

    public final void LIZ(String messageId, JSONObject data) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ.put(messageId, data);
    }
}
