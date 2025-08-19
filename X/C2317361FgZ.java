package X;

import com.ss.ugc.effectplatform.bridge.network.ByteReadStream;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FgZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2317361FgZ extends InputStream {
    public final ByteReadStream a;

    @Override // java.io.InputStream
    public final int read() {
        return this.a.read();
    }

    public C2317361FgZ(ByteReadStream stream) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        this.a = stream;
    }

    @Override // java.io.InputStream
    public final int read(byte[] b, int i, int i2) {
        Intrinsics.checkNotNullParameter(b, "b");
        return this.a.read(b, i, i2);
    }
}
