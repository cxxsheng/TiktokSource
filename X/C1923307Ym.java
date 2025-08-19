package X;

import com.ss.android.ugc.aweme.discover.model.CommerceShoppingCartDetail;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Ym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1923307Ym {
    public static boolean LIZ(CommerceShoppingCartDetail commerceShoppingCartDetail) {
        Intrinsics.checkNotNullParameter(commerceShoppingCartDetail, "commerceShoppingCartDetail");
        Boolean hasShoppingCartAuthority = commerceShoppingCartDetail.getHasShoppingCartAuthority();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(hasShoppingCartAuthority, bool) || Intrinsics.areEqual(commerceShoppingCartDetail.isLimited(), bool)) {
            return true;
        }
        return false;
    }
}
