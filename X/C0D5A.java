package X;

import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D5A, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D5A {
    public static final List<List<String>> LIZ = new ArrayList();
    public static List<String> LIZIZ = new ArrayList();

    public static String LIZIZ() {
        return CollectionsKt___CollectionsKt.joinToString$default(LIZIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    public static void LIZ(String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        if (LIZIZ.size() < 50) {
            LIZIZ.add(productId);
        }
    }
}
