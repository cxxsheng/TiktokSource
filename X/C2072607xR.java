package X;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07xR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2072607xR {
    public final Map<Integer, List<View>> LIZ = new LinkedHashMap();

    public final void LIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        List<View> arrayList = (List) ((LinkedHashMap) this.LIZ).get(Integer.valueOf(i));
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(view);
        this.LIZ.put(Integer.valueOf(i), arrayList);
    }
}
