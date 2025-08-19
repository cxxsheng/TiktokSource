package X;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l6R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349120l6R extends AbstractC942680aWt {
    @Override // X.AbstractC942680aWt
    public final String LIZJ() {
        return "book_detail";
    }

    @Override // X.AbstractC942680aWt
    public final boolean LIZIZ(ScanResult data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return C1031890cqm.LIZIZ.openBookDetail(AppMonitor.INSTANCE.getCurrentActivity(), data.LJI, "scan_qr_code", true);
    }
}
