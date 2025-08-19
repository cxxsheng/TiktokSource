package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FyR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411720FyR {
    public static final ArrayList<TimeSpeedModelExtension> LIZ(String str) {
        Gson gson = new Gson();
        Object objFromJson = GsonProtectorUtils.fromJson(gson, str, new TypeToken<ArrayList<JsonObject>>() { // from class: X.0FyQ
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        ArrayList arrayList = (ArrayList) objFromJson;
        ArrayList<TimeSpeedModelExtension> arrayList2 = new ArrayList<>(arrayList.size());
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            arrayList2.add(TimeSpeedModelExtension.fromJson(gson, (JsonObject) next));
        }
        return arrayList2;
    }
}
