package X;

import android.app.Activity;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0BJj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C290320BJj {
    public static void LIZ(InterfaceC290330BJk interfaceC290330BJk, Activity activity, String schema, String str, Function2 function2, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(schema, "schema");
        boolean zLIZ = interfaceC290330BJk.LIZ(activity, schema, str, false, jSONObject);
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(zLIZ), null);
        }
    }
}
