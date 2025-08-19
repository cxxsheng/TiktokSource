package X;

import okio.Buffer;
import okio.BufferedSource;

/* renamed from: X.1GFP, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1GFP {
    public abstract BufferedSource LIZ();

    public abstract long LIZIZ();

    public final String LIZJ() {
        BufferedSource bufferedSourceLIZ = LIZ();
        if (bufferedSourceLIZ == null) {
            return null;
        }
        Buffer buffer = new Buffer();
        Buffer buffer2 = new Buffer();
        while (true) {
            long j = bufferedSourceLIZ.read(buffer2, 1024L);
            if (j != -1) {
                buffer.write(buffer2, j);
            } else {
                buffer.flush();
                String utf8 = buffer.readUtf8();
                bufferedSourceLIZ.close();
                buffer2.close();
                buffer.close();
                return utf8;
            }
        }
    }
}
