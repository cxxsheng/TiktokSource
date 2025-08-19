package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0N42, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N42 {
    public static final String LIZIZ(int i, String componentId, String str) {
        boolean z;
        String str2 = str;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String strRelease = "c9627.d153041";
        if (!z) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"."}, false, 0, 6, (Object) null);
            String str3 = (String) CollectionsKt___CollectionsKt.firstOrNull(listSplit$default);
            String str4 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1);
            if (str3 == null || str3.length() == 0 || str4 == null || str4.length() == 0) {
                str2 = "c9627.d153041";
            }
            if (!Intrinsics.areEqual(str3, "c9627")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("c9627.");
                sb.append(str4);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = str2;
            }
        }
        return strRelease + "_i" + i + "_w" + componentId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012b  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v2, types: [com.bytedance.android.shopping.mall.homepage.card.headercard.model.Bcm, java.util.Map] */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.shopping.mall.homepage.card.headercard.util.BtmPositionResult LIZ(com.bytedance.android.shopping.mall.homepage.card.headercard.model.BtmData r14, boolean r15, int r16, int r17, java.lang.String r18, int r19) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0N42.LIZ(com.bytedance.android.shopping.mall.homepage.card.headercard.model.BtmData, boolean, int, int, java.lang.String, int):com.bytedance.android.shopping.mall.homepage.card.headercard.util.BtmPositionResult");
    }
}
