package X;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SdF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C729820SdF {
    public static final Map<String, C729810SdE> LIZ = new HashMap();

    public static C729810SdE LIZ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        HashMap map = (HashMap) LIZ;
        C729810SdE c729810SdE = (C729810SdE) map.get(creationId);
        if (c729810SdE == null) {
            C729810SdE c729810SdE2 = new C729810SdE(creationId);
            map.put(creationId, c729810SdE2);
            return c729810SdE2;
        }
        return c729810SdE;
    }
}
