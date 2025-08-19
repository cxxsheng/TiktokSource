package X;

import com.ss.ugc.effectplatform.bridge.network.ByteReadStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FeF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315921FeF extends C2315491FdY {
    public final ByteReadStream LIZIZ;

    @Override // X.C2315491FdY, X.InterfaceC2316301Fer
    public final void close() {
        this.LIZIZ.close();
    }

    public C2315921FeF(ByteReadStream byteReadStream) {
        Intrinsics.checkNotNullParameter(byteReadStream, "byteReadStream");
        this.LIZIZ = byteReadStream;
    }

    @Override // X.C2315491FdY
    public final int LIZ(byte[] b, int i) {
        Intrinsics.checkNotNullParameter(b, "b");
        return this.LIZIZ.read(b, 0, i);
    }
}
