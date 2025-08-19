package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hpq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374071Hpq extends AbstractC2374641Hql {
    public static final C2374071Hpq b = new C2374071Hpq((byte) 0);

    @Override // X.AbstractC2372861Hnt
    public final String LJ() {
        return "byte";
    }

    @Override // X.InterfaceC2372871Hnu
    public final C2372761Hnj getType() {
        return C2372761Hnj.h;
    }

    @Override // X.InterfaceC2372911Hny
    public final String toHuman() {
        return Integer.toString(this.a);
    }

    public final String toString() {
        int i = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("byte{0x");
        sb.append(C2374501HqX.LIZIZ(i));
        sb.append(" / ");
        sb.append(i);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2374071Hpq(byte b2) {
        super(b2);
    }
}
