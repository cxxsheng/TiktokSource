package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fuj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1149660fuj implements InterfaceC1149690fum {
    public Number LIZ = 0;
    public String LIZIZ = "";
    public String LIZJ = "";

    @Override // X.InterfaceC1149690fum
    public final String getVersion_code() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1149690fum
    public final String getVersion_name() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1149690fum
    public final Number is_install() {
        return this.LIZ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
    public final JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_install", this.LIZ);
        jSONObject.put("version_code", this.LIZIZ);
        jSONObject.put("version_name", this.LIZJ);
        return jSONObject;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
    public final Map<String, Object> convert() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Number number = this.LIZ;
        Intrinsics.checkNotNull(number, "null cannot be cast to non-null type kotlin.Any");
        linkedHashMap.put("is_install", number);
        String str = this.LIZIZ;
        Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.Any");
        linkedHashMap.put("version_code", str);
        String str2 = this.LIZJ;
        Intrinsics.checkNotNull(str2, "null cannot be cast to non-null type kotlin.Any");
        linkedHashMap.put("version_name", str2);
        return linkedHashMap;
    }

    @Override // X.InterfaceC1149690fum
    public final void setVersion_code(String str) {
        this.LIZIZ = str;
    }

    @Override // X.InterfaceC1149690fum
    public final void setVersion_name(String str) {
        this.LIZJ = str;
    }

    @Override // X.InterfaceC1149690fum
    public final void set_install(Number number) {
        this.LIZ = number;
    }
}
