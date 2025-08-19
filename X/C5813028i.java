package X;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.028i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5813028i implements InterfaceC1509200pGd {
    public String LIZ;

    @Override // X.InterfaceC1509200pGd
    public final String getErrorMsg() {
        return this.LIZ;
    }

    @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
    public final JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorMsg", this.LIZ);
        return jSONObject;
    }

    @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
    public final Map<String, Object> convert() {
        String str = this.LIZ;
        Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.Any");
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("errorMsg", str));
    }

    @Override // X.InterfaceC1509200pGd
    public final void setErrorMsg(String str) {
        this.LIZ = str;
    }

    public C5813028i(String str) {
        this.LIZ = str;
    }
}
