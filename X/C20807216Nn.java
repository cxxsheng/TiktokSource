package X;

import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.16Nn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20807216Nn {
    public static final C20807316No LIZ;

    public static boolean LIZ() {
        if (!C20807616Nr.LIZ() && !C20807616Nr.LIZIZ()) {
            return LIZ.LIZIZ();
        }
        return false;
    }

    static {
        C20807316No c20807316No = new C20807316No(false, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, null, null, null, false);
        C20807316No c20807316No2 = (C20807316No) HostServiceUtilsKt.LJIJJ().LIZJ("delivery_goods_detail_pre_page_prefetch", C20807316No.class, null);
        if (c20807316No2 != null) {
            c20807316No = c20807316No2;
        }
        LIZ = c20807316No;
    }
}
