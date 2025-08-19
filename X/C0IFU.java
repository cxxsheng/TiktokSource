package X;

import java.io.IOException;
import java.io.Writer;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0IFU, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IFU implements Iterable<String> {
    public final ConcurrentLinkedQueue<String> a = new ConcurrentLinkedQueue<>();
    public final AtomicInteger b = new AtomicInteger(0);

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return this.a.iterator();
    }

    public final void LIZ(Writer writer, char[] cArr) throws IOException {
        int i;
        if (writer != null && cArr != null && cArr.length != 0) {
            int length = cArr.length;
            Iterator<String> it = iterator();
            int i2 = length;
            int i3 = 0;
            while (it.hasNext()) {
                String next = it.next();
                int length2 = next.length();
                int i4 = 0;
                while (length2 > 0) {
                    if (i2 > length2) {
                        i = length2;
                    } else {
                        i = i2;
                    }
                    int i5 = i4 + i;
                    next.getChars(i4, i5, cArr, i3);
                    i2 -= i;
                    i3 += i;
                    length2 -= i;
                    if (i2 == 0) {
                        try {
                            writer.write(cArr, 0, length);
                        } catch (Exception unused) {
                        }
                        i2 = length;
                        i3 = 0;
                    }
                    i4 = i5;
                }
            }
            if (i3 > 0) {
                try {
                    writer.write(cArr, 0, i3);
                } catch (Exception unused2) {
                }
            }
            try {
                writer.flush();
            } catch (Exception unused3) {
            }
        }
    }
}
