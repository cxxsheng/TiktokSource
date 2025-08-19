package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1Hnm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2372791Hnm extends AbstractC2372801Hnn {
    public final C2372781Hnl c;
    public C2372781Hnl d;

    @Override // X.InterfaceC2372871Hnu
    public final C2372761Hnj getType() {
        return this.c.b;
    }

    @Override // X.AbstractC2372801Hnn, X.AbstractC2372861Hnt
    public final int LIZLLL(AbstractC2372861Hnt abstractC2372861Hnt) {
        int iLIZLLL = super.LIZLLL(abstractC2372861Hnt);
        if (iLIZLLL != 0) {
            return iLIZLLL;
        }
        return this.c.compareTo(((AbstractC2372791Hnm) abstractC2372861Hnt).c);
    }

    public final int LJFF(boolean z) {
        C2372781Hnl c2372781Hnl;
        if (z) {
            c2372781Hnl = this.c;
        } else {
            if (this.d == null) {
                C2372761Hnj c2372761Hnj = this.a.a;
                C2372781Hnl c2372781Hnl2 = this.c;
                c2372781Hnl2.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("(");
                sb.append(c2372761Hnj.a);
                sb.append(c2372781Hnl2.a.substring(1));
                String strRelease = StringBuilderCache.release(sb);
                C2374481HqV c2374481HqV = c2372781Hnl2.c;
                int length = c2374481HqV.b.length;
                C2374481HqV c2374481HqV2 = new C2374481HqV(length + 1);
                c2374481HqV2.LJ(0, c2372761Hnj);
                int i = 0;
                while (i < length) {
                    int i2 = i + 1;
                    c2374481HqV2.LJ(i2, c2374481HqV.b[i]);
                    i = i2;
                }
                c2374481HqV2.a = false;
                C2372781Hnl c2372781Hnl3 = new C2372781Hnl(strRelease, c2372781Hnl2.b, c2374481HqV2);
                C2372781Hnl c2372781Hnl4 = (C2372781Hnl) ((ConcurrentHashMap) C2372781Hnl.e).putIfAbsent(strRelease, c2372781Hnl3);
                if (c2372781Hnl4 != null) {
                    c2372781Hnl3 = c2372781Hnl4;
                }
                this.d = c2372781Hnl3;
            }
            c2372781Hnl = this.d;
        }
        C2374481HqV c2374481HqV3 = c2372781Hnl.c;
        int length2 = c2374481HqV3.b.length;
        int iLIZLLL = 0;
        for (int i3 = 0; i3 < length2; i3++) {
            iLIZLLL += c2374481HqV3.LJI(i3).LIZLLL();
        }
        return iLIZLLL;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AbstractC2372791Hnm(X.C2372771Hnk r4, X.C2372811Hno r5) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2372791Hnm.<init>(X.1Hnk, X.1Hno):void");
    }
}
