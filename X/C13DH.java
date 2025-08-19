package X;

import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13DH, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13DH {
    public static String LIZ(JSONObject event, JSONObject jSONObject) {
        Object objOpt;
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        if (jSONObject != null && jSONObject.has("key") && (objOpt = jSONObject.opt("key")) != null && (string = objOpt.toString()) != null) {
            return string;
        }
        Set<String> setKeySet = StringExtensionsKt.toMap(event).keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (!Intrinsics.areEqual(obj, "event_name") && !Intrinsics.areEqual(obj, "timestamp_ms")) {
                arrayList.add(obj);
            }
        }
        return (String) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
    }
}
