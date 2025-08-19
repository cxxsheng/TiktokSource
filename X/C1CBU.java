package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1CBU, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1CBU {
    public final String LIZ;

    public JSONObject LIZ(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        return jsonObject;
    }

    public C1CBU(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
    }
}
