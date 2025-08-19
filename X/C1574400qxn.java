package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qxn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574400qxn extends AbstractC1574710qyI<JSONObject> {
    public final String LIZ;
    public final JSONObject LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;

    @Override // X.AbstractC1574710qyI
    public final JSONObject LIZ() {
        return this.LIZIZ;
    }

    public /* synthetic */ C1574400qxn(String str, String str2, JSONObject jSONObject, int i) {
        this(str, (Integer) null, (i & 4) != 0 ? null : str2, jSONObject);
    }

    public C1574400qxn(String event, Integer num, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = event;
        this.LIZIZ = jSONObject;
        this.LIZJ = str;
        this.LIZLLL = num;
    }
}
