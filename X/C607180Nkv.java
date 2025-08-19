package X;

import com.bytedance.android.window.shop.repository.tab.entity.WindowProductCategoryVODeprecated;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nkv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C607180Nkv {
    public static C606970Nka LIZ(String str, List categoryDtoList) {
        Intrinsics.checkNotNullParameter(categoryDtoList, "categoryDtoList");
        WindowProductCategoryVODeprecated windowProductCategoryVODeprecatedLIZ = C610740Nqf.LIZ(categoryDtoList);
        if (windowProductCategoryVODeprecatedLIZ == null) {
            return null;
        }
        if (str == null) {
            C611000Nr5 c611000Nr5 = (C611000Nr5) CollectionsKt___CollectionsKt.firstOrNull((List) windowProductCategoryVODeprecatedLIZ.j);
            if (c611000Nr5 != null) {
                str = c611000Nr5.LIZ;
            } else {
                str = null;
            }
        }
        return new C606970Nka(windowProductCategoryVODeprecatedLIZ, str);
    }
}
