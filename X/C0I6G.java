package X;

import android.content.Context;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.0I6G, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I6G extends C0I4U {
    public final CountDownLatch f;
    public final C0I6P g;
    public volatile boolean h;

    @Override // X.C0I4U
    public final String LIZJ() {
        return "d_s0";
    }

    @Override // X.C0I4U
    public final String LIZ() {
        return this.d;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0179  */
    @Override // X.C0I4U
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZLLL() {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0I6G.LIZLLL():java.lang.String");
    }

    public C0I6G(Context context, C0I4Q c0i4q) {
        super(context, c0i4q);
        this.f = new CountDownLatch(1);
        this.g = new C0I6P();
        this.h = false;
    }
}
