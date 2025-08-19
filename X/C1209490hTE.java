package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hTE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1209490hTE implements Comparable<C1209490hTE> {
    public final int a;
    public Map<String, Object> b;

    public C1209490hTE(int i) {
        this.a = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C1209490hTE c1209490hTE) {
        C1209490hTE other = c1209490hTE;
        Intrinsics.checkNotNullParameter(other, "other");
        return this.a - other.a;
    }
}
