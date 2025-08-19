package X;

import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fgi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1140970fgi {
    public static final Map<String, SoftReference<C1388330m7g>> LIZ = new LinkedHashMap();

    public static C1388330m7g LIZ(String templateId) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        SoftReference softReference = (SoftReference) ((LinkedHashMap) LIZ).get(templateId);
        if (softReference != null) {
            return (C1388330m7g) softReference.get();
        }
        return null;
    }
}
