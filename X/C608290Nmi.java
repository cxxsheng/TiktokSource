package X;

import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.window.shop.repository.tab.entity.WindowChildCategoryVO;

/* renamed from: X.0Nmi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608290Nmi {
    public static WindowChildCategoryVO.ChildCategoryItemVO LIZ(C608310Nmk c608310Nmk) {
        if (c608310Nmk == null) {
            return null;
        }
        C608300Nmj c608300Nmj = WindowChildCategoryVO.ChildCategoryTextVO.Companion;
        C608330Nmm c608330NmmLIZLLL = c608310Nmk.LIZLLL();
        c608300Nmj.getClass();
        WindowChildCategoryVO.ChildCategoryTextVO childCategoryTextVOLIZ = C608300Nmj.LIZ(c608330NmmLIZLLL);
        if (childCategoryTextVOLIZ == null) {
            return null;
        }
        ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
        String strLIZ = c608310Nmk.LIZ();
        eCColorUtils.getClass();
        Integer numLIZIZ = ECColorUtils.LIZIZ(strLIZ);
        if (numLIZIZ == null) {
            return null;
        }
        return new WindowChildCategoryVO.ChildCategoryItemVO(C608300Nmj.LIZ(c608310Nmk.LIZIZ()), childCategoryTextVOLIZ, C608300Nmj.LIZ(c608310Nmk.LIZJ()), numLIZIZ.intValue());
    }
}
