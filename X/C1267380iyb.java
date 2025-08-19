package X;

import java.io.Writer;

/* renamed from: X.0iyb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1267380iyb extends Writer {
    public int a;

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Writer append(char c) {
        this.a++;
        return this;
    }

    @Override // java.io.Writer
    public final void write(int i) {
        this.a++;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        this.a += charSequence.length();
        return this;
    }

    @Override // java.io.Writer
    public final void write(String str) {
        this.a += str.length();
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Writer append(CharSequence charSequence) {
        this.a += charSequence.length();
        return this;
    }

    @Override // java.io.Writer
    public final void write(char[] cArr) {
        this.a += cArr.length;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final /* bridge */ /* synthetic */ Appendable append(char c) {
        append(c);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence, int i, int i2) {
        append(charSequence, i, i2);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Writer append(CharSequence charSequence, int i, int i2) {
        this.a += i2 - i;
        return this;
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i, int i2) {
        this.a += i2;
    }

    @Override // java.io.Writer
    public final void write(String str, int i, int i2) {
        this.a += i2;
    }
}
