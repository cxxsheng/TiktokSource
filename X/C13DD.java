package X;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13DD, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13DD implements InterfaceC1796760wkR<Float> {
    @Override // X.InterfaceC1796760wkR
    public final Object LIZIZ(List<? extends Float> input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return Float.valueOf(CollectionsKt___CollectionsKt.sumOfFloat(input));
    }

    @Override // X.InterfaceC1796760wkR
    public final Float LIZ(JSONObject event, JSONObject jSONObject) {
        Object objOpt;
        Intrinsics.checkNotNullParameter(event, "event");
        String strLIZ = C13DH.LIZ(event, jSONObject);
        if (strLIZ != null && (objOpt = event.opt(strLIZ)) != null) {
            return C284300AyP.LIZ(objOpt);
        }
        return null;
    }
}
