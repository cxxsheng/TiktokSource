package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.FilterWriter;
import java.io.Writer;

/* renamed from: X.0izv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268200izv extends FilterWriter {
    public final String a;
    public final int b;
    public final int c;
    public int d;
    public boolean e;
    public int f;

    @Override // java.io.FilterWriter, java.io.Writer
    public final void write(int i) {
        int i2;
        synchronized (((FilterWriter) this).lock) {
            boolean z = true;
            if (this.e) {
                if (i != 32) {
                    this.e = false;
                } else {
                    int i3 = this.f + 1;
                    this.f = i3;
                    int i4 = this.c;
                    if (i3 >= i4) {
                        this.f = i4;
                        this.e = false;
                    }
                }
            }
            if (this.d == this.b && i != 10) {
                ((FilterWriter) this).out.write(10);
                this.d = 0;
            }
            if (this.d == 0) {
                String str = this.a;
                if (str != null) {
                    ((FilterWriter) this).out.write(str);
                }
                if (!this.e) {
                    int i5 = 0;
                    while (true) {
                        i2 = this.f;
                        if (i5 >= i2) {
                            break;
                        }
                        ((FilterWriter) this).out.write(32);
                        i5++;
                    }
                    this.d = i2;
                }
            }
            ((FilterWriter) this).out.write(i);
            if (i == 10) {
                this.d = 0;
                if (this.c == 0) {
                    z = false;
                }
                this.e = z;
                this.f = 0;
            } else {
                this.d++;
            }
        }
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public final void write(char[] cArr, int i, int i2) {
        synchronized (((FilterWriter) this).lock) {
            while (i2 > 0) {
                write(cArr[i]);
                i++;
                i2--;
            }
        }
    }

    public C1268200izv(Writer writer, int i, String str) {
        int i2;
        super(writer);
        if (i >= 0) {
            if (i != 0) {
                i2 = i;
            } else {
                i2 = UserPublishActiveness.INVALID_VALUE;
            }
            this.b = i2;
            int i3 = i >> 1;
            this.c = i3;
            this.a = str.length() == 0 ? null : str;
            this.d = 0;
            this.e = i3 != 0;
            this.f = 0;
            return;
        }
        throw new IllegalArgumentException("width < 0");
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public final void write(String str, int i, int i2) {
        synchronized (((FilterWriter) this).lock) {
            while (i2 > 0) {
                write(str.charAt(i));
                i++;
                i2--;
            }
        }
    }
}
