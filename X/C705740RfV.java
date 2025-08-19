package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0RfV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705740RfV {
    public final JSONObject LIZ = new JSONObject();
    public boolean LIZIZ;

    public final void LIZ(int i, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ.put(name, i);
        this.LIZIZ = true;
    }

    public final void LIZIZ(Object value, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.put(name, value);
        this.LIZIZ = true;
    }
}
