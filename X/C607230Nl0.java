package X;

import com.bytedance.android.window.shop.repository.tab.entity.WindowProductCategoryVODeprecated;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nl0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C607230Nl0 {
    public static C606390Nje LIZ(String str, List categoryDtoList) {
        Intrinsics.checkNotNullParameter(categoryDtoList, "categoryDtoList");
        WindowProductCategoryVODeprecated windowProductCategoryVODeprecatedLIZ = C610740Nqf.LIZ(categoryDtoList);
        if (windowProductCategoryVODeprecatedLIZ == null) {
            return null;
        }
        return new C606390Nje(windowProductCategoryVODeprecatedLIZ, str);
    }
}
