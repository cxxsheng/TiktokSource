package X;

import com.android.dex.util.ExceptionWithContext;
import com.android.dx.dex.code.LocalList;
import com.android.dx.dex.file.ItemType;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;

/* renamed from: X.1Hoe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373331Hoe extends AbstractC2373921Hpb {
    public final C2373171HoO e;
    public byte[] f;
    public final boolean g;
    public final C2373061HoD h;

    @Override // X.AbstractC2374541Hqb
    public final void LIZIZ(C2373841HpT c2373841HpT) {
    }

    @Override // X.AbstractC2374541Hqb
    public final ItemType LIZJ() {
        return ItemType.TYPE_DEBUG_INFO_ITEM;
    }

    @Override // X.AbstractC2373921Hpb
    public final void LJIIIZ(AbstractC2373941Hpd abstractC2373941Hpd, int i) {
        try {
            byte[] bArrLJIIL = LJIIL(abstractC2373941Hpd.LIZIZ, null, null, false);
            this.f = bArrLJIIL;
            LJIIJ(bArrLJIIL.length);
        } catch (RuntimeException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("...while placing debug info for ");
            sb.append(toHuman());
            throw ExceptionWithContext.withContext(e, StringBuilderCache.release(sb));
        }
    }

    @Override // X.AbstractC2373921Hpb
    public final void LJIIJJI(C2373841HpT c2373841HpT, C2373391Hok c2373391Hok) {
        if (c2373391Hok.LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJII());
            sb.append(" debug info");
            c2373391Hok.LIZJ(StringBuilderCache.release(sb));
            LJIIL(c2373841HpT, null, c2373391Hok, true);
        }
        c2373391Hok.LJIIIIZZ(this.f);
    }

    public C2373331Hoe(C2373171HoO c2373171HoO, boolean z, C2373061HoD c2373061HoD) {
        super(1, -1);
        if (c2373171HoO != null) {
            this.e = c2373171HoO;
            this.g = z;
            this.h = c2373061HoD;
            return;
        }
        throw new NullPointerException("code == null");
    }

    public final byte[] LJIIL(C2373841HpT c2373841HpT, String str, C2373391Hok c2373391Hok, boolean z) {
        C2373171HoO c2373171HoO = this.e;
        c2373171HoO.LIZ();
        C2373231HoU c2373231HoU = c2373171HoO.LJ;
        C2373171HoO c2373171HoO2 = this.e;
        c2373171HoO2.LIZ();
        LocalList localList = c2373171HoO2.LJFF;
        C2373171HoO c2373171HoO3 = this.e;
        c2373171HoO3.LIZ();
        C2373341Hof c2373341Hof = c2373171HoO3.LJI;
        C2373291Hoa c2373291Hoa = new C2373291Hoa(c2373231HoU, localList, c2373841HpT, c2373341Hof.LJI(), c2373341Hof.c, this.g, this.h);
        if (c2373391Hok == null) {
            try {
                return c2373291Hoa.LIZJ();
            } catch (IOException e) {
                throw ExceptionWithContext.withContext(e, "...while encoding debug info");
            }
        }
        c2373291Hoa.LJIIJJI = str;
        c2373291Hoa.LJIIJ = null;
        c2373291Hoa.LJIIIZ = c2373391Hok;
        c2373291Hoa.LJIIL = z;
        try {
            return c2373291Hoa.LIZJ();
        } catch (IOException e2) {
            throw ExceptionWithContext.withContext(e2, "...while encoding debug info");
        }
    }
}
