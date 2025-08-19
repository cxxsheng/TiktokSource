package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Phk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC656170Phk implements Comparable<AbstractC656170Phk> {
    public final String a;
    public final int b;

    @Override // java.lang.Comparable
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final int compareTo(AbstractC656170Phk other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.compare(this.b, other.b);
    }

    public AbstractC656170Phk(String str, int i) {
        this.a = str;
        this.b = i;
    }
}
