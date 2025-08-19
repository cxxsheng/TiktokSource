package X;

import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15t8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20703515t8 extends AbstractScanResultHandler {
    public AbstractC942680aWt action;

    public final AbstractC942680aWt getAction() {
        return this.action;
    }

    public final void setAction(AbstractC942680aWt abstractC942680aWt) {
        this.action = abstractC942680aWt;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public void afterHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        AbstractC942680aWt abstractC942680aWt = this.action;
        if (abstractC942680aWt == null) {
            super.afterHandle(scanResult);
        } else {
            abstractC942680aWt.LIZ(scanResult);
        }
    }
}
