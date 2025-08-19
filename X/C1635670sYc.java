package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sYc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1635670sYc {
    public final Map<String, String> LIZ;

    public C1635670sYc(Map<String, String> queriesMap) {
        Intrinsics.checkNotNullParameter(queriesMap, "queriesMap");
        this.LIZ = queriesMap;
    }

    public final void LIZ(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str2 != null) {
            this.LIZ.put(str, str2);
        }
    }
}
