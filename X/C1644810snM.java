package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0snM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644810snM {
    public final Map<String, String> LIZ;

    public C1644810snM(Map<String, String> fieldsMap) {
        Intrinsics.checkNotNullParameter(fieldsMap, "fieldsMap");
        this.LIZ = fieldsMap;
    }

    public final void LIZ(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str2 != null) {
            this.LIZ.put(str, str2);
        }
    }
}
