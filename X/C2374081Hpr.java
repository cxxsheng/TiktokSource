package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hpr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374081Hpr extends AbstractC2374641Hql {
    public static final C2374081Hpr b = new C2374081Hpr(0);

    @Override // X.AbstractC2372861Hnt
    public final String LJ() {
        return "char";
    }

    @Override // X.InterfaceC2372871Hnu
    public final C2372761Hnj getType() {
        return C2372761Hnj.i;
    }

    @Override // X.InterfaceC2372911Hny
    public final String toHuman() {
        return Integer.toString(this.a);
    }

    public final String toString() {
        int i = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("char{0x");
        sb.append(C2374501HqX.LIZJ(i));
        sb.append(" / ");
        sb.append(i);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2374081Hpr(char c) {
        super(c);
    }
}
