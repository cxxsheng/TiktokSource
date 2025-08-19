package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("delivery_goods_detail_page_struct_cache_expiration")
/* renamed from: X.0b32, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962610b32 {
    public static final C962610b32 LIZ = new C962610b32();
    public static final C959340axl LIZIZ;

    static {
        C959340axl c959340axl = new C959340axl(false, 259200000L);
        C959340axl c959340axl2 = (C959340axl) ABManager.getInstance().getValueSafely(true, "delivery_goods_detail_page_struct_cache_expiration", 31744, C959340axl.class, c959340axl);
        if (c959340axl2 != null) {
            c959340axl = c959340axl2;
        }
        LIZIZ = c959340axl;
    }
}
