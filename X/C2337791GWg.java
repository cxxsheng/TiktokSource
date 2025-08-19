package X;

import com.bytedance.android.monitorV2.entity.ContainerBase;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.CustomEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1GWg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2337791GWg {
    public final HybridEvent LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReportDataUtils$RegexInput:%s", this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2337791GWg)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2337791GWg) obj).LIZ}, new Object[]{this.LIZ});
    }

    public C2337791GWg(HybridEvent event) {
        String url;
        JSONObject jsonObject;
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = event;
        String str = "";
        if (!(event instanceof CommonEvent) ? !(!(event instanceof CustomEvent) || (url = ((CustomEvent) event).getCustomInfo().getUrl()) == null) : (url = event.getNativeBase().url) != null) {
            str = url;
        }
        this.LIZIZ = str;
        ContainerBase containerBase = event.LJII;
        if (containerBase != null) {
            jsonObject = containerBase.toJsonObject();
        } else {
            jsonObject = null;
        }
        String strSafeOptStr = JsonUtils.safeOptStr(jsonObject, "schema");
        Intrinsics.checkNotNullExpressionValue(strSafeOptStr, "safeOptStr(\n            …st.FIELD_SCHEMA\n        )");
        this.LIZJ = strSafeOptStr;
    }
}
