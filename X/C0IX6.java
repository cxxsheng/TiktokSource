package X;

import com.bytedance.bdp.app.miniapp.pkg.app.MetaSource;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IX6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IX6 {
    @JvmStatic
    public static MiniAppMetaInfo LIZ(JSONObject data, String encryKey, String encryIV, SchemaInfo.VersionType versionType, TriggerType triggerType, MetaSource source) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(encryKey, "encryKey");
        Intrinsics.checkNotNullParameter(encryIV, "encryIV");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        Intrinsics.checkNotNullParameter(source, "source");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("encryKey", encryKey);
        jSONObject.put("encryIV", encryIV);
        jSONObject.put("versionType", versionType.name());
        jSONObject.put("requestType", triggerType.getMainType());
        jSONObject.put("value", data);
        return new MiniAppMetaInfo(jSONObject, triggerType, source);
    }
}
