package X;

import android.os.Vibrator;
import android.ss.com.vboost.CapabilityType;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372051Hma extends C2372121Hmh implements InterfaceC2372141Hmj {
    public C2371541Hll LIZJ;

    public final boolean LIZJ(CapabilityType capabilityType) {
        C2371541Hll c2371541Hll = this.LIZJ;
        return c2371541Hll != null && c2371541Hll.LIZ().contains(capabilityType);
    }

    @Override // X.InterfaceC2372141Hmj
    public final Object LIZIZ(C2372091Hme c2372091Hme) {
        StringBuilder sb;
        String str;
        switch (C2405411IzI.LIZ[c2372091Hme.LIZ.ordinal()]) {
            case 1:
            case 2:
            case 3:
                C20308014Rn.LIZ.a();
                break;
            case 4:
                sb = StringBuilderCache.get();
                sb.append("reset tid:");
                sb.append(c2372091Hme.LJII);
                str = " priority";
                sb.append(str);
                StringBuilderCache.release(sb);
                C2371831HmE.LIZ("f");
                break;
            case 5:
                sb = StringBuilderCache.get();
                sb.append("reset tid:");
                sb.append(c2372091Hme.LJII);
                str = " core bind";
                sb.append(str);
                StringBuilderCache.release(sb);
                C2371831HmE.LIZ("f");
                break;
            case 6:
                C2371831HmE.LIZ("j");
                Vibrator vibrator = C2185641AZb.LIZ;
                if (vibrator == null) {
                    C2371831HmE.LIZIZ("j");
                    break;
                } else {
                    C2185641AZb.LIZIZ = true;
                    vibrator.cancel();
                    break;
                }
            case 7:
                C20308014Rn.LIZ.a();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("release boost for ");
                sb2.append(c2372091Hme.LIZLLL.LIZ.getDesc());
                StringBuilderCache.release(sb2);
                C2371831HmE.LIZJ("f");
                break;
            default:
                C2371831HmE.LJ("f");
                break;
        }
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2372051Hma(android.content.Context r18) {
        /*
            Method dump skipped, instructions count: 748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2372051Hma.<init>(android.content.Context):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a9 A[Catch: JSONException -> 0x01bf, TryCatch #0 {JSONException -> 0x01bf, blocks: (B:27:0x00ad, B:29:0x00b3, B:30:0x00c5, B:32:0x00cb, B:34:0x00db, B:35:0x0101, B:37:0x0107, B:41:0x011f, B:52:0x013b, B:54:0x014e, B:53:0x0145, B:44:0x0128, B:55:0x0151, B:59:0x016d, B:70:0x0189, B:71:0x01a9, B:62:0x0176, B:72:0x01b6, B:73:0x01ba), top: B:104:0x00ad }] */
    @Override // X.InterfaceC2372141Hmj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C2372091Hme r14) {
        /*
            Method dump skipped, instructions count: 750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2372051Hma.LIZ(X.1Hme):java.lang.Object");
    }
}
