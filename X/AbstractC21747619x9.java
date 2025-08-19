package X;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ExecutorService;

/* renamed from: X.19x9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public abstract class AbstractC21747619x9<In, P> {
    public final List<P> LIZ;
    public long LIZIZ;
    public final ExecutorService LIZJ;
    public final Queue<InterfaceC21748419xH<P>> LIZLLL = new LinkedList();

    public static void LIZ(InputStream inputStream, OutputStream outputStream) throws IOException {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream);
        try {
            byte[] bArr = new byte[32768];
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    bufferedOutputStream.write(bArr, 0, i);
                } else {
                    return;
                }
            }
        } finally {
            bufferedOutputStream.flush();
        }
    }

    public AbstractC21747619x9(List<P> list, long j, ExecutorService executorService) {
        this.LIZ = list;
        this.LIZIZ = j;
        this.LIZJ = executorService;
        if (executorService != null) {
        } else {
            throw new IllegalArgumentException("ExecutorService is null!");
        }
    }
}
