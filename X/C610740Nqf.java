package X;

import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.window.shop.repository.tab.entity.WindowProductCategoryVODeprecated;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Nqf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C610740Nqf {
    public static WindowProductCategoryVODeprecated LIZ(List categoryDtoList) {
        WindowProductCategoryVODeprecated.CategoryType categoryType;
        int i;
        List<String> urlList;
        List<String> urlList2;
        Object c344980DXp;
        Intrinsics.checkNotNullParameter(categoryDtoList, "categoryDtoList");
        ArrayList arrayList = new ArrayList();
        Iterator it = categoryDtoList.iterator();
        while (it.hasNext()) {
            C610750Nqg dto = (C610750Nqg) it.next();
            WindowProductCategoryVODeprecated.CategoryType[] categoryTypeArr = C611000Nr5.LIZJ;
            Intrinsics.checkNotNullParameter(dto, "dto");
            Integer numLJIIIIZZ = dto.LJIIIIZZ();
            if (numLJIIIIZZ == null) {
                categoryType = WindowProductCategoryVODeprecated.CategoryType.TEXT;
            } else {
                WindowProductCategoryVODeprecated.CategoryType[] categoryTypeArr2 = C611000Nr5.LIZJ;
                int length = categoryTypeArr2.length;
                for (int i2 = 0; i2 < length; i2++) {
                    categoryType = categoryTypeArr2[i2];
                    if (categoryType.getTypeInt() != numLJIIIIZZ.intValue()) {
                    }
                }
            }
            if (categoryType != null && (i = C610900Nqv.LIZ[categoryType.ordinal()]) != -1) {
                if (i != 1) {
                    if (i == 2) {
                        int i3 = C344980DXp.LJFF;
                        String strLIZIZ = dto.LIZIZ();
                        String strLIZJ = dto.LIZJ();
                        ECUrlModel eCUrlModelLJFF = dto.LJFF();
                        ECUrlModel eCUrlModelLJIIJ = dto.LJIIJ();
                        if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ) && eCUrlModelLJFF != null && (urlList = eCUrlModelLJFF.getUrlList()) != null && !urlList.isEmpty() && eCUrlModelLJIIJ != null && (urlList2 = eCUrlModelLJIIJ.getUrlList()) != null && !urlList2.isEmpty()) {
                            c344980DXp = new C344980DXp(strLIZIZ, strLIZJ, eCUrlModelLJFF, eCUrlModelLJIIJ);
                            arrayList.add(c344980DXp);
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    int i4 = C344920DXj.LJIIIIZZ;
                    String strLIZIZ2 = dto.LIZIZ();
                    String strLIZJ2 = dto.LIZJ();
                    String strLJ = dto.LJ();
                    String strLJIIIZ = dto.LJIIIZ();
                    ECUrlModel eCUrlModelLJFF2 = dto.LJFF();
                    ECUrlModel eCUrlModelLJIIJ2 = dto.LJIIJ();
                    String strLIZLLL = dto.LIZLLL();
                    if (strLIZIZ2 != null && !StringsKt__StringsKt.isBlank(strLIZIZ2) && strLIZJ2 != null) {
                        ECColorUtils.INSTANCE.getClass();
                        c344980DXp = new C344920DXj(strLIZIZ2, strLIZJ2, ECColorUtils.LIZIZ(strLJ), ECColorUtils.LIZIZ(strLJIIIZ), eCUrlModelLJFF2, eCUrlModelLJIIJ2, ECColorUtils.LIZIZ(strLIZLLL));
                        arrayList.add(c344980DXp);
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new WindowProductCategoryVODeprecated(arrayList);
    }
}
