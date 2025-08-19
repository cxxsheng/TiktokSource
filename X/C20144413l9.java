package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.toutiao.proxyserver.Proxy;
import com.toutiao.proxyserver.SocketWriteException;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: X.13l9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20144413l9 {
    public final OutputStream LIZ;
    public int LIZIZ;
    public boolean LIZJ;

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final void LIZ() throws SocketWriteException, IOException {
        try {
            this.LIZ.flush();
        } catch (IOException e) {
            if (Proxy.LJII != null) {
                ((C20061413Ur) Proxy.LJII).LIZ(-1, "flush error.");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("flush error");
            sb.append(e.toString());
            C13VE.LIZJ("TAG_PROXY_ProxyTask", StringBuilderCache.release(sb), null);
            throw new SocketWriteException(e);
        }
    }

    public final void LIZLLL(byte[] bArr, int i) throws SocketWriteException, IOException {
        try {
            this.LIZ.write(bArr, 0, i);
            this.LIZIZ += i;
        } catch (IOException e) {
            if (Proxy.LJII != null) {
                ((C20061413Ur) Proxy.LJII).LIZ(-1, "Write data to player error.");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("writeData error");
            sb.append(e.toString());
            C13VE.LIZJ("TAG_PROXY_ProxyTask", StringBuilderCache.release(sb), null);
            throw new SocketWriteException(e);
        }
    }

    public final void LJ(int i, byte[] bArr) throws SocketWriteException, IOException {
        if (!this.LIZJ) {
            try {
                this.LIZ.write(bArr, 0, i);
                this.LIZJ = true;
            } catch (IOException e) {
                if (Proxy.LJII != null) {
                    ((C20061413Ur) Proxy.LJII).LIZ(-1, "Write header to player error.");
                }
                throw new SocketWriteException(e);
            }
        }
    }

    public C20144413l9(OutputStream outputStream, int i, String str) {
        this.LIZ = outputStream;
        this.LIZIZ = i;
    }
}
