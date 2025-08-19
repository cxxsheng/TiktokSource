package X;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: X.1FwV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2327241FwV implements Iterator<C2327231FwU> {
    public final C2327231FwU a = new C2327231FwU();
    public final StringBuilder b = new StringBuilder();
    public final int c;
    public int d;
    public final /* synthetic */ C2327251FwW e;

    @Override // java.util.Iterator
    public final C2327231FwU next() {
        C2327231FwU c2327231FwU = this.a;
        String str = c2327231FwU.LIZ;
        String str2 = c2327231FwU.LIZIZ;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return this.a;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        C2327231FwU c2327231FwU = this.a;
        c2327231FwU.LIZ = "";
        c2327231FwU.LIZIZ = "";
        this.b.setLength(0);
        int i = this.d;
        String strTrim = null;
        boolean z = false;
        String strTrim2 = null;
        while (true) {
            if (i < this.c) {
                char cCharAt = this.e.a.charAt(i);
                if (strTrim == null) {
                    if (':' == cCharAt) {
                        if (this.b.length() > 0) {
                            strTrim = this.b.toString().trim();
                        }
                        this.b.setLength(0);
                    } else if (';' == cCharAt) {
                        this.b.setLength(0);
                    } else if (Character.isWhitespace(cCharAt)) {
                        if (this.b.length() > 0) {
                            z = true;
                        }
                    } else if (z) {
                        this.b.setLength(0);
                        this.b.append(cCharAt);
                        z = false;
                    } else {
                        this.b.append(cCharAt);
                    }
                } else if (strTrim2 != null) {
                    continue;
                } else if (Character.isWhitespace(cCharAt)) {
                    if (this.b.length() > 0) {
                        this.b.append(cCharAt);
                    }
                } else if (';' == cCharAt) {
                    strTrim2 = this.b.toString().trim();
                    this.b.setLength(0);
                    if (!TextUtils.isEmpty(strTrim) && !TextUtils.isEmpty(strTrim2)) {
                        this.d = i + 1;
                        C2327231FwU c2327231FwU2 = this.a;
                        c2327231FwU2.LIZ = strTrim;
                        c2327231FwU2.LIZIZ = strTrim2;
                        break;
                    }
                } else {
                    this.b.append(cCharAt);
                }
                i++;
            } else if (strTrim != null && this.b.length() > 0) {
                String strTrim3 = this.b.toString().trim();
                C2327231FwU c2327231FwU3 = this.a;
                c2327231FwU3.LIZ = strTrim;
                c2327231FwU3.LIZIZ = strTrim3;
                this.d = this.c;
            }
        }
        C2327231FwU c2327231FwU4 = this.a;
        String str = c2327231FwU4.LIZ;
        String str2 = c2327231FwU4.LIZIZ;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return true;
    }

    public C2327241FwV(C2327251FwW c2327251FwW) {
        this.e = c2327251FwW;
        this.c = c2327251FwW.a.length();
    }
}
