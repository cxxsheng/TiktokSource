package X;

import java.util.Iterator;

/* renamed from: X.1FwW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2327251FwW implements Iterable<C2327231FwU> {
    public final String a;

    @Override // java.lang.Iterable
    public final Iterator<C2327231FwU> iterator() {
        return new C2327241FwV(this);
    }

    public C2327251FwW(String str) {
        this.a = str;
    }
}
