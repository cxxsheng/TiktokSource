package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Ltb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561600Ltb {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, JsonObject jsonObject, JsonElement jsonElement) {
        C2208601BPj c2208601BPj = C2208601BPj.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applyMsgToConfig: cmd: ");
        sb.append(str);
        sb.append(", data: ");
        sb.append(jsonElement);
        sb.append(", originConfig: ");
        sb.append(jsonObject);
        c2208601BPj.LIZLLL("HomeOperationConfigHelper", StringBuilderCache.release(sb));
        int i = 0;
        if (str != null && str.length() != 0) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new char[]{'/'}, false, 0, 6, (Object) null);
            if (!listSplit$default.isEmpty()) {
                if (!(listSplit$default instanceof Collection) || !listSplit$default.isEmpty()) {
                    Iterator it = listSplit$default.iterator();
                    while (it.hasNext()) {
                        if (((String) it.next()).length() <= 0) {
                            return;
                        }
                    }
                }
                int size = listSplit$default.size();
                JsonElement jsonElement2 = jsonObject;
                while (i < size) {
                    String str2 = (String) listSplit$default.get(i);
                    if (i == listSplit$default.size() - 1) {
                        jsonElement2.getAsJsonObject().add(str2, jsonElement);
                    } else {
                        JsonElement jsonElement3 = jsonElement2.getAsJsonObject().get(str2);
                        if (jsonElement3 == null || (jsonElement3 instanceof JsonNull)) {
                            jsonElement2.getAsJsonObject().add(str2, new JsonObject());
                        }
                        jsonElement2 = jsonElement2.getAsJsonObject().get(str2);
                        Intrinsics.checkNotNullExpressionValue(jsonElement2, "get(...)");
                    }
                    i++;
                    jsonElement2 = jsonElement2;
                }
            }
        }
    }
}
