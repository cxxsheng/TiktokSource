package X;

import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;

/* renamed from: X.0b9R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966580b9R {
    public static boolean LIZ() {
        Integer num = (Integer) HostServiceUtilsKt.LJIJJ().LIZJ("general_cache_strategy_enable", Integer.TYPE, 0);
        if (num == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }
}
