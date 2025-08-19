package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18rv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21460418rv extends AbstractC21459318rk {
    public final int LIZIZ;
    public final Integer LIZJ;
    public final int LIZLLL;

    @Override // X.AbstractC21459318rk
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.AbstractC21459318rk
    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("current", this.LIZIZ);
        jSONObject.put("previous", this.LIZJ);
        jSONObject.put("size", this.LIZLLL);
        return jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC21460418rv(int i, int i2, Integer num, String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZIZ = i;
        this.LIZJ = num;
        this.LIZLLL = i2;
    }
}
