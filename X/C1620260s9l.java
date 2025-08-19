package X;

import com.bytedance.android.livesdk.dynamicstrategy.api.entity.NfaPattern;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s9l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620260s9l implements InterfaceC1620710sAU {
    public final String LIZ;
    public final String LIZIZ;
    public final NfaPattern LIZJ;
    public final long LIZLLL;
    public final C1620650sAO LJ;
    public final C1620280s9n LJFF;
    public final InterfaceC1620700sAT LJI;
    public int LJII;
    public C1620670sAQ LJIIIIZZ;
    public boolean LJIIIZ;

    @Override // X.InterfaceC1620710sAU
    public final void LIZIZ(long j) {
        int i = this.LIZJ.c;
        if (i != 1 && i != 2) {
            if (i == 4) {
                InterfaceC1620700sAT interfaceC1620700sAT = this.LJI;
                String str = this.LIZIZ;
                C1620280s9n c1620280s9n = this.LJFF;
                interfaceC1620700sAT.LIZ(c1620280s9n.LIZIZ, c1620280s9n.LIZJ, str);
                return;
            }
            return;
        }
        LIZ("Pattern TimeOut", true);
    }

    public final void LIZ(String stopReason, boolean z) {
        C1620670sAQ c1620670sAQ;
        C1620650sAO c1620650sAO;
        Intrinsics.checkNotNullParameter(stopReason, "stopReason");
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJFF.LIZ);
        sb.append("_:");
        sb.append(this.LIZJ.b);
        C1620270s9m.LIZJ(str, "NoneEvent", StringBuilderCache.release(sb), stopReason);
        this.LJIIIZ = true;
        this.LJII = 0;
        if (!z && (c1620670sAQ = this.LJIIIIZZ) != null && (c1620650sAO = this.LJ) != null) {
            c1620650sAO.LIZJ(c1620670sAQ);
        }
        this.LJIIIIZZ = null;
    }

    public C1620260s9l(String roomId, String nfaName, NfaPattern pattern, long j, C1620650sAO c1620650sAO, C1620280s9n cepNfaStateWrapper, InterfaceC1620700sAT moveToNextCallback) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(nfaName, "nfaName");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Intrinsics.checkNotNullParameter(cepNfaStateWrapper, "cepNfaStateWrapper");
        Intrinsics.checkNotNullParameter(moveToNextCallback, "moveToNextCallback");
        this.LIZ = roomId;
        this.LIZIZ = nfaName;
        this.LIZJ = pattern;
        this.LIZLLL = j;
        this.LJ = c1620650sAO;
        this.LJFF = cepNfaStateWrapper;
        this.LJI = moveToNextCallback;
        if (pattern.e > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(cepNfaStateWrapper.LIZ);
            sb.append('_');
            sb.append(pattern.b);
            C1620670sAQ c1620670sAQ = new C1620670sAQ(StringBuilderCache.release(sb), System.nanoTime() + (pattern.e * 1000 * 1000000), this);
            if (c1620650sAO != null) {
                c1620650sAO.LIZIZ(c1620670sAQ);
            }
            this.LJIIIIZZ = c1620670sAQ;
        }
    }
}
