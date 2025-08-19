package X;

import com.bytedance.android.shopping.store.home.entity.ECStoreDynamicTabDTO;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NRh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598140NRh {
    public static ECStoreDynamicTabDTO LIZ(C598120NRf tabVO) {
        Intrinsics.checkNotNullParameter(tabVO, "tabVO");
        ECStoreDynamicTabDTO eCStoreDynamicTabDTO = new ECStoreDynamicTabDTO();
        eCStoreDynamicTabDTO.setBundleUrl(tabVO.LJIJJ);
        eCStoreDynamicTabDTO.setTmpId(tabVO.LJIJJLI);
        eCStoreDynamicTabDTO.setData(tabVO.LJIL);
        eCStoreDynamicTabDTO.setConfig(tabVO.LJJ);
        eCStoreDynamicTabDTO.setLogExtra(tabVO.LJIILIIL);
        return eCStoreDynamicTabDTO;
    }
}
