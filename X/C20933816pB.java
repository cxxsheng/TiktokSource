package X;

import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16pB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20933816pB {
    public static final JSONObject LIZ(InterfaceC20933716pA interfaceC20933716pA) {
        String string;
        Intrinsics.checkNotNullParameter(interfaceC20933716pA, "<this>");
        JsonObject extra = interfaceC20933716pA.getExtra();
        if (extra != null && (string = extra.toString()) != null) {
            return new JSONObject(string);
        }
        return null;
    }
}
