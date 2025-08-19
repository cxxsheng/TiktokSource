package X;

import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* renamed from: X.14UN, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14UN extends AbstractC21459318rk {
    public final int LIZIZ;
    public final String LIZJ;

    @Override // X.AbstractC21459318rk
    public final JSONObject LIZ() {
        return new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("code", Integer.valueOf(this.LIZIZ)), TuplesKt.to("msg", this.LIZJ)));
    }

    public C14UN(int i, String str) {
        super("adRequestError");
        this.LIZIZ = i;
        this.LIZJ = str;
    }
}
