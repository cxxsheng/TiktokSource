package X;

import com.bytedance.android.monitorV2.base.BaseNativeInfo;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1GVV, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GVV extends BaseNativeInfo {
    public final String LIZ;
    public final JSONObject LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1GVV) {
            return CheckNpe.checkEqual(((C1GVV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    @Override // com.bytedance.android.monitorV2.base.BaseNativeInfo
    public final String toString() {
        return CheckNpe.toStringFormat("LynxViewMonitor$EventNativeInfo:%s,%s", LIZ());
    }

    @Override // com.bytedance.android.monitorV2.base.BaseMonitorData
    public final void fillInJsonObject(JSONObject jSONObject) {
        JsonUtils.deepCopy(jSONObject, this.LIZIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1GVV(String eventType, JSONObject data) {
        super(eventType);
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = eventType;
        this.LIZIZ = data;
    }
}
