package X;

import bytekn.foundation.io.file.ContentEncoding;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FdN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315381FdN implements InterfaceC2316301Fer {
    public static final /* synthetic */ int LJFF = 0;
    public final C2315491FdY LIZ;
    public final ContentEncoding LIZIZ;
    public byte[] LIZJ;
    public int LIZLLL;
    public int LJ;

    @Override // X.InterfaceC2316301Fer
    public final void close() throws IOException {
        this.LIZ.close();
        this.LIZJ = null;
    }

    public final boolean LIZ() throws Exception {
        byte[] bArr = this.LIZJ;
        if (bArr != null) {
            int iLIZ = this.LIZ.LIZ(bArr, bArr.length);
            if (iLIZ <= 0) {
                return false;
            }
            this.LIZLLL = 0;
            this.LJ = iLIZ;
            return true;
        }
        throw new Exception("buf is null!");
    }

    public final String LIZIZ() {
        byte[] bArr = this.LIZJ;
        if (bArr == null) {
            return null;
        }
        if (this.LIZLLL >= this.LJ && !LIZ()) {
            return null;
        }
        int i = this.LIZLLL;
        int i2 = this.LJ;
        while (i < i2) {
            int i3 = i + 1;
            if (bArr[i] == 10) {
                int i4 = this.LIZLLL;
                if (i != i4) {
                    int i5 = i - 1;
                    if (bArr[i5] == 13) {
                        i = i5;
                    }
                }
                String strLIZIZ = C2315411FdQ.LIZIZ(bArr, i4, i - i4, this.LIZIZ);
                this.LIZLLL = i3;
                return strLIZIZ;
            }
            i = i3;
        }
        final int i6 = (this.LJ - this.LIZLLL) + 80;
        C2315891FeC c2315891FeC = new C2315891FeC(i6) { // from class: X.1FdP
            @Override // X.C2315891FeC
            public final String toString() {
                int i7 = this.LIZIZ;
                if (i7 > 0 && this.LIZ[i7 - 1] == 13) {
                    i7--;
                }
                try {
                    return C2315411FdQ.LIZIZ(this.LIZ, 0, i7, this.LIZJ.LIZIZ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.eff1.ca.dis3.StrictLineReader$readLine$1$out$1", "tstr", "java/lang/Exception", ProfileManager.VERSION);
                    throw new AssertionError(e);
                }
            }
        };
        while (true) {
            int i7 = this.LIZLLL;
            c2315891FeC.LIZ(bArr, i7, this.LJ - i7);
            this.LJ = -1;
            if (!LIZ()) {
                return null;
            }
            int i8 = this.LIZLLL;
            int i9 = this.LJ;
            while (i8 < i9) {
                int i10 = i8 + 1;
                if (bArr[i8] == 10) {
                    int i11 = this.LIZLLL;
                    if (i8 != i11) {
                        c2315891FeC.LIZ(bArr, i11, i8 - i11);
                    }
                    this.LIZLLL = i10;
                    return c2315891FeC.toString();
                }
                i8 = i10;
            }
        }
    }

    public C2315381FdN(C2315491FdY inputStream, ContentEncoding contentEncoding) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(contentEncoding, "contentEncoding");
        this.LIZ = inputStream;
        this.LIZIZ = contentEncoding;
        if (contentEncoding == ContentEncoding.Ascii) {
            this.LIZJ = new byte[8192];
            return;
        }
        throw new IllegalArgumentException("Unsupported encoding!");
    }
}
