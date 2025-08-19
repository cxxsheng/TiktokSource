package X;

import com.bytedance.android.shopping.store.home.entity.ECStoreDynamicTabDTO;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NRg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598130NRg {
    public static final /* synthetic */ int LIZ = 0;

    public static StoreTabConfig LIZ(C598120NRf tabVO, boolean z, Map map) {
        Intrinsics.checkNotNullParameter(tabVO, "tabVO");
        int iHashCode = tabVO.hashCode();
        int i = tabVO.LIZLLL;
        String strLIZJ = tabVO.LIZJ();
        Integer num = tabVO.LJIJI;
        ECStoreDynamicTabDTO.Companion.getClass();
        return new StoreTabConfig(iHashCode, i, strLIZJ, z, num, C598140NRh.LIZ(tabVO), map);
    }
}
