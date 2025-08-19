package X;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fdi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315591Fdi extends C2315451FdU {
    public final C2315451FdU LIZIZ;
    public long LIZJ;

    @Override // X.C2315451FdU
    public final void LIZ() throws IOException {
        this.LIZIZ.LIZ();
    }

    @Override // X.C2315451FdU, X.InterfaceC2316301Fer
    public final void close() throws IOException {
        this.LIZIZ.close();
    }

    public C2315591Fdi(C2315451FdU fileOutputStream) {
        Intrinsics.checkNotNullParameter(fileOutputStream, "fileOutputStream");
        this.LIZIZ = fileOutputStream;
    }

    @Override // X.C2315451FdU
    public final void LIZJ(byte[] buffer, int i) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.LIZIZ.LIZJ(buffer, i);
        this.LIZJ += i;
    }
}
