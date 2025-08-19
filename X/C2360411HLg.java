package X;

import android.content.Context;
import com.ss.android.ugc.aweme.qrcode.presenter.IPerceptionScanCallback;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanView;
import com.ss.android.ugc.aweme.qrcode.presenter.PerceptionScanStartParam;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanImpl;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HLg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2360411HLg implements QrCodeScanService {
    public static final C2360411HLg LIZIZ = new C2360411HLg();
    public final /* synthetic */ QrCodeScanService LIZ = QrCodeScanImpl.LJIIL();

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService
    public final C21327418Rp LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService
    public final void LIZIZ() {
        this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService
    public final boolean LIZJ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return this.LIZ.LIZJ(enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService
    public final int LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService
    public final Class<?> LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService
    public final void LJI() {
        this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService
    public final C055I LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService
    public final void LJIIIIZZ(Context fragmentActivity, PerceptionScanStartParam param, IPerceptionScanCallback callback) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LJIIIIZZ(fragmentActivity, param, callback);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService
    public final InterfaceC2360561HLv LJIIIZ(InterfaceC2360521HLr iScanHandler, IScanView iScanView) {
        Intrinsics.checkNotNullParameter(iScanHandler, "iScanHandler");
        Intrinsics.checkNotNullParameter(iScanView, "iScanView");
        return this.LIZ.LJIIIZ(iScanHandler, iScanView);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService
    public final boolean LJIIJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJIIJ(context);
    }
}
