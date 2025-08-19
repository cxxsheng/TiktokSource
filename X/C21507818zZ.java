package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18zZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21507818zZ extends AbstractC1574710qyI<JSONObject> {
    public final String LIZ;
    public final JSONObject LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;

    @Override // X.AbstractC1574710qyI
    public final JSONObject LIZ() {
        return this.LIZIZ;
    }

    public C21507818zZ(String event, Integer num, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = event;
        this.LIZIZ = jSONObject;
        this.LIZJ = str;
        this.LIZLLL = num;
    }
}
