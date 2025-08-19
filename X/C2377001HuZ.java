package X;

import java.util.List;

/* renamed from: X.1HuZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2377001HuZ implements InterfaceC2377071Hug {
    public final String LIZ;
    public final List<InterfaceC2377051Hue> LIZIZ;

    @Override // X.InterfaceC2377071Hug
    public final List<InterfaceC2377051Hue> LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2377071Hug
    public final String name() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        AbstractC2377011Hua.LIZJ(sb, new C2376991HuY(), this);
        return sb.toString();
    }

    public C2377001HuZ(String str, List<InterfaceC2377051Hue> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
