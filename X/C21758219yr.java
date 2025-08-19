package X;

import java.io.Writer;

/* renamed from: X.19yr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21758219yr extends Writer {
    public final StringBuilder a = new StringBuilder(128);

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        LIZ();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        LIZ();
    }

    public final void LIZ() {
        if (this.a.length() > 0) {
            StringBuilder sb = this.a;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                LIZ();
            } else {
                this.a.append(c);
            }
        }
    }
}
