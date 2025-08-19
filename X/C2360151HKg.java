package X;

import com.google.common.base.Supplier;
import com.ss.android.ugc.aweme.qrcode.scanner.DefaultMediaQRCodeScanner;
import com.ss.android.ugc.aweme.qrcode.view.ScanQRCodeActivityV2;

/* renamed from: X.1HKg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2360151HKg implements Supplier<InterfaceC20719915vm> {
    public DefaultMediaQRCodeScanner a;
    public final /* synthetic */ ScanQRCodeActivityV2 b;

    @Override // com.google.common.base.Supplier
    public final InterfaceC20719915vm get() {
        if (this.a == null) {
            ScanQRCodeActivityV2 scanQRCodeActivityV2 = this.b;
            this.a = new DefaultMediaQRCodeScanner(scanQRCodeActivityV2, scanQRCodeActivityV2.h, true, C20717015vJ.LIZIZ());
        }
        return this.a;
    }

    public C2360151HKg(ScanQRCodeActivityV2 scanQRCodeActivityV2) {
        this.b = scanQRCodeActivityV2;
    }
}
