package X;

import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.window.shop.repository.tab.entity.WindowChildCategoryVO;

/* renamed from: X.0Nmj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608300Nmj {
    public static WindowChildCategoryVO.ChildCategoryTextVO LIZ(C608330Nmm c608330Nmm) {
        String strLIZIZ;
        if (c608330Nmm == null || (strLIZIZ = c608330Nmm.LIZIZ()) == null) {
            return null;
        }
        ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
        String strLIZ = c608330Nmm.LIZ();
        eCColorUtils.getClass();
        Integer numLIZIZ = ECColorUtils.LIZIZ(strLIZ);
        if (numLIZIZ == null) {
            return null;
        }
        return new WindowChildCategoryVO.ChildCategoryTextVO(strLIZIZ, numLIZIZ.intValue());
    }
}
