package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PmN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659040PmN {
    public final HashMap<String, List<String>> LIZ = new HashMap<>();

    public final void LIZ(String key, String dressId) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        List<String> arrayList = this.LIZ.get(key);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.LIZ.put(key, arrayList);
        }
        arrayList.add(dressId);
    }
}
