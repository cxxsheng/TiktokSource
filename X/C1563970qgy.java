package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qgy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1563970qgy {
    public final String LIZ;
    public final Object LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final boolean LJ;

    public C1563970qgy(String rawValue) {
        Intrinsics.checkNotNullParameter(rawValue, "rawValue");
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZLLL = "";
        this.LIZLLL = rawValue;
        this.LJ = true;
    }

    public C1563970qgy(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZLLL = "";
        String strOptString = json.optString("type");
        Intrinsics.checkNotNullExpressionValue(strOptString, "json.optString(\"type\")");
        this.LIZ = strOptString;
        Object objOpt = json.opt("value");
        Intrinsics.checkNotNullExpressionValue(objOpt, "json.opt(\"value\")");
        this.LIZIZ = objOpt;
        this.LIZJ = json.optBoolean("enableAppIdIsolation", false);
        this.LJ = false;
    }
}
