package X;

import java.util.regex.Pattern;

/* renamed from: X.1Hub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2377021Hub implements InterfaceC2377051Hue {
    public final Pattern LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final InterfaceC2377061Huf LJ;

    @Override // X.InterfaceC2377051Hue
    public final boolean LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2377051Hue
    public final Pattern LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2377051Hue
    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2377051Hue
    public final InterfaceC2377061Huf LIZLLL() {
        return this.LJ;
    }

    @Override // X.InterfaceC2377051Hue
    public final String alias() {
        return this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        AbstractC2377011Hua.LIZIZ(sb, new C2376991HuY(), this);
        return sb.toString();
    }

    public C2377021Hub(Pattern pattern, boolean z, boolean z2, String str, InterfaceC2377061Huf interfaceC2377061Huf) {
        this.LIZ = pattern;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = str;
        this.LJ = interfaceC2377061Huf;
    }
}
