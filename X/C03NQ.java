package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.03NQ, reason: invalid class name */
/* loaded from: classes12.dex */
public abstract class C03NQ extends AbstractC8318036r {
    public abstract String LJIIJJI();

    public abstract void LJIIL(long j, JSONObject jSONObject);

    @Override // X.AbstractC8318036r
    public final void LJIIJ(long j, JSONObject jSONObject) {
        String strOptString;
        if (jSONObject == null || (strOptString = jSONObject.optString("enter_from")) == null) {
            strOptString = "";
        }
        if (strOptString.length() > 0 && !Intrinsics.areEqual(strOptString, LJIIJJI())) {
            return;
        }
        LJIIL(j, jSONObject);
    }
}
