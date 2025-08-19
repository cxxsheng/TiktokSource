package X;

import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16pO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20935116pO {
    public static final JSONObject LIZ(InterfaceC20935016pN interfaceC20935016pN) {
        String string;
        Intrinsics.checkNotNullParameter(interfaceC20935016pN, "<this>");
        JsonObject data = interfaceC20935016pN.getData();
        if (data != null && (string = data.toString()) != null) {
            return new JSONObject(string);
        }
        return null;
    }
}
