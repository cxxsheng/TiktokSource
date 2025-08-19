package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0mr2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1416450mr2 extends C1415610mpg {
    public InterfaceC1416530mrA LIZIZ;
    public boolean LIZLLL;
    public final HashMap<String, String> LIZJ = new HashMap<>();
    public JSONObject LJ = new JSONObject();
    public final HashMap<String, String> LJFF = new HashMap<>();

    public final void LIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJFF.put(key, value);
    }
}
