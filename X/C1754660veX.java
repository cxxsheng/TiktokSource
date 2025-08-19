package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0veX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754660veX implements InterfaceC376100Ei5 {
    public final String LIZ(String str) {
        long jLJ = C1748690vUu.LJ(str);
        long j = Long.parseLong(C20437814rN.LIZ().LIZLLL());
        C20437814rN.LJI();
        if (jLJ <= 0) {
            C20437814rN.LIZLLL();
            C20437914rO c20437914rO = C20437914rO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getConversationIdByUid toUid invalid: ");
            sb.append(str);
            c20437914rO.LIZIZ("InternalService", StringBuilderCache.release(sb));
            return null;
        }
        C20437814rN.LJI();
        C20437814rN.LJI();
        if (j <= 0) {
            C20437814rN.LIZLLL();
            C20437914rO c20437914rO2 = C20437914rO.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getConversationIdByUid self uid invalid: ");
            sb2.append(j);
            sb2.append(", ");
            sb2.append(C20437814rN.LIZ().LJ());
            c20437914rO2.LIZIZ("InternalService", StringBuilderCache.release(sb2));
            return null;
        }
        return C20433614qh.LJFF().W(jLJ);
    }
}
