package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.01pt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C497001pt {
    public final JSONObject LIZ;

    public final ArrayList<Long> LIZ() {
        ArrayList<Long> arrayList = new ArrayList<>();
        Iterator<String> keys = this.LIZ.keys();
        Intrinsics.checkNotNullExpressionValue(keys, "keys");
        while (keys.hasNext()) {
            arrayList.add(Long.valueOf(this.LIZ.optLong(keys.next())));
        }
        return arrayList;
    }

    public C497001pt(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        this.LIZ = jsonObject;
    }
}
