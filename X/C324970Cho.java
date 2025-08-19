package X;

import com.bytedance.android.shopping.anchorv3.guessulike.model.GULFeedbackResponseDTO;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324970Cho {
    public static final C324970Cho LIZ = new C324970Cho();
    public static final HashSet<String> LIZIZ = new HashSet<>();
    public static int LIZJ = -1;
    public static GULFeedbackResponseDTO LIZLLL;

    public static String LIZ() {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = LIZIZ.iterator();
        int i = 0;
        while (it.hasNext()) {
            String next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            sb.append(next);
            if (i < LIZIZ.size() - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0033 A[PHI: r1
      0x0033: PHI (r1v1 int) = (r1v0 int), (r1v3 int) binds: [B:19:0x0030, B:13:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(java.lang.Integer r3) {
        /*
            com.bytedance.android.shopping.anchorv3.guessulike.model.GULFeedbackResponseDTO r0 = X.C324970Cho.LIZLLL
            if (r0 == 0) goto L35
            java.util.Map r1 = r0.getNegFeedbackStyles()
            if (r1 == 0) goto L35
            java.lang.String r0 = java.lang.String.valueOf(r3)
            java.lang.Object r3 = r1.get(r0)
            com.bytedance.android.shopping.anchorv3.guessulike.model.NegFeedbackStyle r3 = (com.bytedance.android.shopping.anchorv3.guessulike.model.NegFeedbackStyle) r3
        L14:
            r2 = 0
            if (r3 == 0) goto L37
            java.util.List r0 = r3.getItems()
            if (r0 == 0) goto L2f
            int r1 = r0.size()
        L21:
            java.lang.Integer r0 = r3.getFirstPageLimit()
            if (r0 == 0) goto L33
            int r0 = r0.intValue()
        L2b:
            if (r1 <= r0) goto L37
            r0 = 1
            return r0
        L2f:
            r1 = 0
            if (r3 == 0) goto L33
            goto L21
        L33:
            r0 = 0
            goto L2b
        L35:
            r3 = 0
            goto L14
        L37:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C324970Cho.LIZIZ(java.lang.Integer):boolean");
    }

    public static void LIZJ(int i, String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        LIZIZ.add(i + "_2_" + productId);
    }
}
