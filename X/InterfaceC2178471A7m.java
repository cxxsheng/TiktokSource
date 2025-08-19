package X;

import com.squareup.okhttp.internal.framed.ErrorCode;
import java.io.Closeable;
import java.util.List;
import okio.Buffer;

/* renamed from: X.1A7m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public interface InterfaceC2178471A7m extends Closeable {
    void LJII(C1A8U c1a8u);

    void LJIJJLI(int i, ErrorCode errorCode, byte[] bArr);

    void LJIL(int i, ErrorCode errorCode);

    void LJJI(int i, boolean z, List list, boolean z2);

    void LJJIJIIJIL(C1A8U c1a8u);

    void connectionPreface();

    void data(boolean z, int i, Buffer buffer, int i2);

    void flush();

    int maxDataLength();

    void ping(boolean z, int i, int i2);

    void windowUpdate(int i, long j);
}
