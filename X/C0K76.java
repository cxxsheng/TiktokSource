package X;

import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0K76, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0K76 implements XBaseResultModel {
    public final Map<String, Object> LIZ;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
    public final Map<String, Object> convert() {
        return this.LIZ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
    public final JSONObject toJSON() {
        return FormatExtensionKtKt.toJSONObject(this.LIZ);
    }

    public C0K76(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZ = linkedHashMap;
        if (str != null) {
            linkedHashMap.put("prefetchData", str);
        }
    }
}
