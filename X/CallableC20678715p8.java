package X;

import com.ss.android.ugc.aweme.qrcode.api.QRCodeApi;
import java.util.concurrent.Callable;

/* renamed from: X.15p8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class CallableC20678715p8 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return QRCodeApi.LIZ(this.a, this.b, this.c);
    }

    public CallableC20678715p8(int i, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }
}
