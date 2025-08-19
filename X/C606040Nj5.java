package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nj5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606040Nj5 {
    public static final List<List<String>> LIZ = new ArrayList();
    public static List<String> LIZIZ = new ArrayList();

    public static void LIZ(String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        if (LIZIZ.size() < 50) {
            LIZIZ.add(productId);
        }
    }
}
