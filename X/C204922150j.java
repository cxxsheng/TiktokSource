package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.150j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204922150j {
    public static C14OY LIZ(JSONObject jsonObject) {
        boolean z;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        float fOptDouble = (float) jsonObject.optDouble("center_x", 0.0d);
        float fOptDouble2 = (float) jsonObject.optDouble("center_y", 0.0d);
        float fOptDouble3 = (float) jsonObject.optDouble("radius", 0.0d);
        if (jsonObject.optInt("downgrade", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        return new C14OY(fOptDouble, fOptDouble2, fOptDouble3, jsonObject.optInt("location_type", 0), z);
    }
}
