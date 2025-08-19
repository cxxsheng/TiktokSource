package X;

import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l7K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349670l7K extends AbstractC942680aWt {
    @Override // X.AbstractC942680aWt
    public final String LIZJ() {
        return "verify_coupon";
    }

    @Override // X.AbstractC942680aWt
    public final boolean LIZIZ(ScanResult data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String result = data.getResult();
        if (result != null && PoiServiceImpl.LLJJJJLIIL().LJJLI(data.getPageFrom(), result)) {
            return true;
        }
        return false;
    }
}
