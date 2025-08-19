package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16hS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20885916hS {
    public static final boolean LIZ(InterfaceC20886016hT interfaceC20886016hT) {
        List<Long> pkTimeToEnd;
        Intrinsics.checkNotNullParameter(interfaceC20886016hT, "<this>");
        if (!interfaceC20886016hT.getFeatureEnable() || (pkTimeToEnd = interfaceC20886016hT.getPkTimeToEnd()) == null || pkTimeToEnd.isEmpty()) {
            return false;
        }
        return true;
    }
}
