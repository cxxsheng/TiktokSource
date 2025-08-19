package X;

import com.ss.android.ugc.aweme.qrcode.api.QRCodeApi;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import java.util.concurrent.Callable;

/* renamed from: X.15p7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20678615p7 extends C0G8J<QRCodeInfo> {
    public final void LIZIZ(final int i, final int i2, final String str, final String str2) {
        C1008460cEz.LIZIZ().LIZ(this.a, new Callable() { // from class: X.15lL
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return QRCodeApi.LIZIZ(i, str, i2, str2, null, null);
            }
        }, 0);
    }
}
