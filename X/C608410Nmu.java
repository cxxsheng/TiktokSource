package X;

import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.bytedance.android.window.shop.home.tab.BaseTabViewModel;

/* renamed from: X.0Nmu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608410Nmu {
    public static String LIZJ(WindowV2ProductItemVO windowV2ProductItemVO, BaseTabViewModel baseTabViewModel) {
        BaseWindowTabViewModel baseWindowTabViewModel;
        String str;
        String strTakeIfNotEmpty;
        if (!(baseTabViewModel instanceof BaseWindowTabViewModel) || (baseWindowTabViewModel = (BaseWindowTabViewModel) baseTabViewModel) == null || (str = baseWindowTabViewModel.g) == null || (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str)) == null) {
            String str2 = (String) windowV2ProductItemVO.C.LIZ(C608240Nmd.LJ);
            if (str2 == null) {
                return "101";
            }
            return str2;
        }
        return strTakeIfNotEmpty;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x02e9 A[PHI: r14
      0x02e9: PHI (r14v2 int) = (r14v1 int), (r14v1 int), (r14v1 int), (r14v6 int) binds: [B:53:0x0297, B:55:0x029c, B:57:0x02a0, B:73:0x02e7] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZ(com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel r14, com.bytedance.android.window.shop.home.tab.BaseTabViewModel r15, com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO r16, com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType r17, java.lang.String r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 980
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C608410Nmu.LIZ(com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel, com.bytedance.android.window.shop.home.tab.BaseTabViewModel, com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO, com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType, java.lang.String, java.lang.String):java.util.Map");
    }
}
