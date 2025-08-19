package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1HqH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374341HqH extends AbstractC2374651Hqm {
    public static final C2374341HqH b = new C2374341HqH(0);

    @Override // X.AbstractC2372861Hnt
    public final String LJ() {
        return "long";
    }

    @Override // X.InterfaceC2372871Hnu
    public final C2372761Hnj getType() {
        return C2372761Hnj.f4999m;
    }

    @Override // X.InterfaceC2372911Hny
    public final String toHuman() {
        return Long.toString(this.a);
    }

    static {
        new C2374341HqH(1L);
    }

    public final String toString() {
        long j = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("long{0x");
        sb.append(C2374501HqX.LJFF(j));
        sb.append(" / ");
        sb.append(j);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2374341HqH(long j) {
        super(j);
    }
}
