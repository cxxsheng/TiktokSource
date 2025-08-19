package X;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02hQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C699302hQ {
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;

    public C699302hQ(JsonObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = new ArrayList();
        String asString = json.get("key").getAsString();
        Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
        this.LIZ = asString;
        String asString2 = json.get("operator").getAsString();
        Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
        this.LIZIZ = asString2;
        JsonArray asJsonArray = json.get("value").getAsJsonArray();
        if (asJsonArray != null) {
            ArrayList arrayList = new ArrayList();
            int size = asJsonArray.size();
            for (int i = 0; i < size; i++) {
                String asString3 = asJsonArray.get(i).getAsString();
                Intrinsics.checkNotNullExpressionValue(asString3, "getAsString(...)");
                arrayList.add(asString3);
            }
            this.LIZJ = arrayList;
        }
    }
}
