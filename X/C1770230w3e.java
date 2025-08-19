package X;

import android.app.Application;
import android.net.Uri;
import com.bytedance.common.utility.Logger;

/* renamed from: X.0w3e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770230w3e {
    public InterfaceC1770370w3s LIZ;
    public Uri LIZIZ;
    public final C1770400w3v LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public final int[] LJI = new int[11];

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0w3v] */
    public C1770230w3e() {
        try {
            this.LIZJ = new Object() { // from class: X.0w3v
            };
            Application application = C2317371Fga.LIZ;
            String str = C0HLB.LIZ;
            C2317371Fga.LJ();
        } catch (Throwable th) {
            Logger.throwException(th);
        }
    }

    public final void LIZ() {
        int[] iArr = this.LJI;
        this.LIZLLL = iArr[3];
        int i = iArr[2];
        if (i != 0 && i != 180) {
            this.LJ = iArr[1];
            this.LJFF = iArr[0];
        } else {
            this.LJ = iArr[0];
            this.LJFF = iArr[1];
        }
    }
}
