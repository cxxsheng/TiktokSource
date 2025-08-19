package X;

/* renamed from: X.1FQO, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1FQO implements Comparable<C1FQO> {
    public final long a;
    public final long b;

    @Override // java.lang.Comparable
    public final int compareTo(C1FQO c1fqo) {
        return Long.compare(this.a, c1fqo.a);
    }

    public C1FQO(Long l, Long l2) {
        this.a = l.longValue();
        this.b = l2.longValue();
    }
}
