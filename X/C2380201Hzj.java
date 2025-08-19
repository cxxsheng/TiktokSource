package X;

import java.io.InputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1Hzj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2380201Hzj {
    public final InputStream LIZIZ;
    public final C2380211Hzk LIZ = new C2380211Hzk();
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public final AtomicInteger LIZLLL = new AtomicInteger(0);

    public final void LIZ() {
        if (this.LIZJ.get()) {
            return;
        }
        int iLIZ = this.LIZ.LIZ();
        synchronized (this.LIZIZ) {
            if (iLIZ < this.LIZ.LIZ()) {
                return;
            }
            int iAvailable = this.LIZIZ.available();
            if (iAvailable < 2) {
                iAvailable = 1024;
            }
            byte[] bArr = new byte[Math.min(iAvailable, 1024)];
            while (true) {
                int i = this.LIZIZ.read(bArr);
                if (i == -1) {
                    this.LIZJ.set(true);
                    break;
                } else {
                    this.LIZ.LIZIZ(i, bArr);
                    if (i != 0) {
                        break;
                    }
                }
            }
        }
    }

    public C2380201Hzj(InputStream inputStream) {
        this.LIZIZ = inputStream;
    }
}
