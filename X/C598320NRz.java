package X;

import com.bytedance.android.ec.store.repository.dto.StoreV2CartsInfoDTO;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NRz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598320NRz {
    public static C0NS0 LIZ(StoreV2CartsInfoDTO dto) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        C0NS0 c0ns0 = new C0NS0();
        c0ns0.LIZ = dto.getJumpCartsUrl();
        dto.getProductNum();
        return c0ns0;
    }
}
