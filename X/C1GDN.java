package X;

import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GDN, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GDN {
    public final int LIZ;
    public final String LIZIZ;
    public final JsonObject LIZJ;

    public C1GDN(JsonObject jsonObject, String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = i;
        this.LIZIZ = name;
        this.LIZJ = jsonObject;
    }
}
