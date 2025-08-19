package X;

/* renamed from: X.0jUD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1286980jUD implements Comparable {
    public final String a;
    public final String b;
    public final long c;
    public long e = System.currentTimeMillis();
    public int d = 1;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.c;
        long j2 = ((C1286980jUD) obj).c;
        if (j == j2) {
            return 0;
        }
        if (j > j2) {
            return 1;
        }
        return -1;
    }

    public C1286980jUD(String str, long j, String str2) {
        this.a = str;
        this.c = j;
        this.b = str2;
    }
}
