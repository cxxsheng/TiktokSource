package X;

import androidx.fragment.app.FragmentActivity;
import com.google.common.base.Supplier;
import com.ss.android.ugc.aweme.qrcode.scanner.DefaultMediaQRCodeScanner;
import com.ss.android.ugc.aweme.qrcode.view.ScanFragment;

/* renamed from: X.1HLK, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HLK implements Supplier<InterfaceC20719915vm> {
    public DefaultMediaQRCodeScanner a;
    public final /* synthetic */ ScanFragment b;

    @Override // com.google.common.base.Supplier
    public final InterfaceC20719915vm get() {
        FragmentActivity activity = this.b.getActivity();
        if (this.a == null && activity != null) {
            this.a = new DefaultMediaQRCodeScanner(activity, C1352080lBD.LIZ(activity).a.getValue(), true, C20717015vJ.LIZIZ());
        }
        return this.a;
    }

    public C1HLK(ScanFragment scanFragment) {
        this.b = scanFragment;
    }
}
