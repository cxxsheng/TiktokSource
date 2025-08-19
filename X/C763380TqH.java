package X;

import java.util.Comparator;

/* renamed from: X.0TqH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public class C763380TqH implements Comparator<C757540Tgr> {
    @Override // java.util.Comparator
    public final int compare(C757540Tgr c757540Tgr, C757540Tgr c757540Tgr2) {
        int i = c757540Tgr.LIZ;
        int i2 = c757540Tgr2.LIZ;
        if (i == i2) {
            return 0;
        }
        if (i < i2) {
            return -1;
        }
        return 1;
    }
}
