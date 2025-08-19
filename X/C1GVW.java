package X;

import com.bytedance.android.monitorV2.base.BaseNativeInfo;
import com.bytedance.android.monitorV2.util.JsonUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1GVW, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GVW extends BaseNativeInfo {
    public final JSONObject LIZ;

    @Override // com.bytedance.android.monitorV2.base.BaseMonitorData
    public final void fillInJsonObject(JSONObject jSONObject) {
        JsonUtils.deepCopy(jSONObject, this.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1GVW(String eventType, JSONObject data) {
        super(eventType);
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
    }
}
