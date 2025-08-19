package X;

import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.lynx.hybrid.base.IKitView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593800NAp {
    public final ECLynxCard LIZ;
    public IKitView LIZIZ;
    public AnnieXLynxView LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public C593910NBa LJFF;
    public C593900NAz LJI;
    public ECLynxCardPerfSession LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public long LJIIJ;
    public int LJIIJJI;
    public ECLynxLoadParam LJIIL;
    public String LJIILIIL;
    public ECJsEventSubscriber LJIILJJIL;

    public final boolean LIZ() throws Throwable {
        if (!this.LIZLLL ? this.LIZIZ != null : this.LIZJ != null) {
            if (this.LJFF != null && this.LJIIL != null && this.LJIILJJIL != null) {
                return true;
            }
        }
        LIZJ(null);
        this.LIZJ = null;
        this.LIZLLL = false;
        this.LJ = String.valueOf(hashCode());
        this.LJFF = null;
        this.LJI = null;
        this.LJIIIIZZ = true;
        this.LJIIIZ = false;
        this.LJIIJ = 0L;
        this.LJIIJJI = 0;
        LIZIZ(null);
        this.LJIILJJIL = null;
        return false;
    }

    public final void LIZIZ(ECLynxLoadParam eCLynxLoadParam) {
        String str;
        if (eCLynxLoadParam != null) {
            str = eCLynxLoadParam.LIZLLL;
        } else {
            str = null;
        }
        this.LJIILIIL = str;
        this.LJIIL = eCLynxLoadParam;
    }

    public C593800NAp(ECLynxCard lynxCard) {
        Intrinsics.checkNotNullParameter(lynxCard, "lynxCard");
        this.LIZ = lynxCard;
        this.LJ = String.valueOf(hashCode());
        this.LJIIIIZZ = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.lynx.hybrid.base.IKitView r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 653
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C593800NAp.LIZJ(com.bytedance.lynx.hybrid.base.IKitView):void");
    }
}
