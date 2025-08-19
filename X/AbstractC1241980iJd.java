package X;

/* renamed from: X.0iJd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1241980iJd implements Comparable<AbstractC1241980iJd> {
    public final long a;

    public AbstractC1241980iJd(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(AbstractC1241980iJd abstractC1241980iJd) {
        return (this.a > abstractC1241980iJd.a ? 1 : (this.a == abstractC1241980iJd.a ? 0 : -1));
    }
}
