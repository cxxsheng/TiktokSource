package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hpo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374051Hpo extends AbstractC2374641Hql {
    public static final C2374051Hpo b = new C2374051Hpo(Float.floatToIntBits(0.0f));

    @Override // X.AbstractC2372861Hnt
    public final String LJ() {
        return "float";
    }

    @Override // X.InterfaceC2372871Hnu
    public final C2372761Hnj getType() {
        return C2372761Hnj.k;
    }

    @Override // X.InterfaceC2372911Hny
    public final String toHuman() {
        return Float.toString(Float.intBitsToFloat(this.a));
    }

    static {
        new C2374051Hpo(Float.floatToIntBits(1.0f));
        new C2374051Hpo(Float.floatToIntBits(2.0f));
    }

    public final String toString() {
        int i = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("float{0x");
        sb.append(C2374501HqX.LJ(i));
        sb.append(" / ");
        sb.append(Float.intBitsToFloat(i));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2374051Hpo(int i) {
        super(i);
    }
}
