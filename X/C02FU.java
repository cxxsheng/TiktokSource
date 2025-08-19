package X;

import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02FU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02FU {
    public static final void LIZ(JsonObject from, JsonObject to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Set<Map.Entry<String, JsonElement>> setEntrySet = from.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            to.add((String) entry.getKey(), (JsonElement) entry.getValue());
        }
    }

    public static final String LIZIZ(String str, String str2) {
        boolean z;
        boolean z2 = false;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (str2 == null || StringsKt__StringsKt.isBlank(str2)) {
                z2 = true;
            }
            if (!(!z2)) {
                str2 = null;
            }
            if (str2 == null) {
                return "{}";
            }
            return str2;
        }
        if (str2 == null || StringsKt__StringsKt.isBlank(str2)) {
            z2 = true;
        }
        if (z2) {
            return str;
        }
        try {
            JsonObject jsonObject = (JsonObject) GsonUtil.fromJson(str, JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonUtil.fromJson(str2, JsonObject.class);
            Intrinsics.checkNotNull(jsonObject);
            Intrinsics.checkNotNull(jsonObject2);
            LIZ(jsonObject, jsonObject2);
            String json = GsonUtil.toJson(jsonObject2);
            Intrinsics.checkNotNull(json);
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ECStoreAbsHeaderLivePresenterKt", "merjobjstr", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }
}
