package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_transfer_scan_guide")
/* renamed from: X.0Uip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784240Uip {
    public static final C784230Uio LIZ;

    static {
        C784230Uio c784230Uio = new C784230Uio(3, 604800, "扫一扫支持识万物啦");
        C784230Uio c784230Uio2 = (C784230Uio) ABManager.getInstance().getValueSafely(true, "search_transfer_scan_guide", 31744, C784230Uio.class, c784230Uio);
        if (c784230Uio2 != null) {
            c784230Uio = c784230Uio2;
        }
        LIZ = c784230Uio;
    }
}
