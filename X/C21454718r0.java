package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18r0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21454718r0 extends AbstractC21459318rk {
    public final String LIZIZ;

    @Override // X.AbstractC21459318rk
    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("from", this.LIZIZ);
        if (C21455118r4.LIZIZ) {
            jSONObject.put("change_times", C21455118r4.LIZ);
        }
        return jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21454718r0(String type) {
        super("feedback");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZIZ = type;
    }
}
