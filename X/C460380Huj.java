package X;

import android.system.Os;
import android.system.OsConstants;
import java.io.FileDescriptor;

/* renamed from: X.0Huj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460380Huj implements InterfaceC2363041HVj {
    public static final long LIZLLL = Os.sysconf(OsConstants._SC_PAGESIZE);
    public final FileDescriptor LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    @Override // X.InterfaceC2363041HVj
    public final long size() {
        return this.LIZJ;
    }

    public C460380Huj(FileDescriptor fileDescriptor, long j, long j2) {
        this.LIZ = fileDescriptor;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC2363041HVj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.InterfaceC460390Huk r26, long r27, int r29) throws android.system.ErrnoException {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C460380Huj.LIZ(X.0Huk, long, int):void");
    }
}
