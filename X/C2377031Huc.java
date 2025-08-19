package X;

import java.util.List;

/* renamed from: X.1Huc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2377031Huc implements InterfaceC2377061Huf {
    public final String LIZ;
    public final List<InterfaceC2377071Hug> LIZIZ;

    @Override // X.InterfaceC2377061Huf
    public final List<InterfaceC2377071Hug> LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2377061Huf
    public final String name() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        AbstractC2377011Hua.LIZ(sb, new C2376991HuY(), this);
        return sb.toString();
    }

    public C2377031Huc(String str, List<InterfaceC2377071Hug> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
