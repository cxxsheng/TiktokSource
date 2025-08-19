package X;

/* renamed from: X.0wVk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1787650wVk implements Comparable<C1787650wVk> {
    public final int a;
    public final int b;
    public final String c;
    public final String d;

    @Override // java.lang.Comparable
    public final int compareTo(C1787650wVk c1787650wVk) {
        C1787650wVk c1787650wVk2 = c1787650wVk;
        int i = this.a - c1787650wVk2.a;
        if (i == 0) {
            return this.b - c1787650wVk2.b;
        }
        return i;
    }

    public C1787650wVk(int i, int i2, String str, String str2) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
    }
}
