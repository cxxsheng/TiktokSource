package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14UU, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14UU extends C14UW {
    public final String LIZIZ;
    public final String LIZJ;

    @Override // X.C14UX
    public final boolean LIZ(JSONObject jSONObject) {
        return Intrinsics.areEqual(String.valueOf(jSONObject.opt(this.LIZIZ)), this.LIZJ);
    }

    public C14UU(String str, String str2) {
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
