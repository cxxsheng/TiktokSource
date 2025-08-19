package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1HqF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374321HqF extends AbstractC2374651Hqm {
    public static final C2374321HqF b = new C2374321HqF(Double.doubleToLongBits(0.0d));

    @Override // X.AbstractC2372861Hnt
    public final String LJ() {
        return "double";
    }

    @Override // X.InterfaceC2372871Hnu
    public final C2372761Hnj getType() {
        return C2372761Hnj.j;
    }

    @Override // X.InterfaceC2372911Hny
    public final String toHuman() {
        return Double.toString(Double.longBitsToDouble(this.a));
    }

    static {
        new C2374321HqF(Double.doubleToLongBits(1.0d));
    }

    public final String toString() {
        long j = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("double{0x");
        sb.append(C2374501HqX.LJFF(j));
        sb.append(" / ");
        sb.append(Double.longBitsToDouble(j));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2374321HqF(long j) {
        super(j);
    }
}
