package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.AdChargeConfig;
import com.ss.ugc.aweme.LVideoAdChargeInfo;

/* renamed from: X.0u50, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1694190u50 extends AbstractC1694160u4x {
    public final Aweme LIZIZ;

    @Override // X.AbstractC1694160u4x, X.InterfaceC1694180u4z
    public String description() {
        return "iaa";
    }

    @Override // X.InterfaceC1694180u4z
    public final String LIZIZ() {
        return LIZLLL(this.LIZIZ);
    }

    @Override // X.InterfaceC1694180u4z
    public final String LIZ() {
        boolean z;
        boolean z2;
        AdChargeConfig adChargeConfig;
        Aweme aweme;
        Aweme aweme2 = this.LIZIZ;
        if (aweme2 != null && C1693080u3D.LJIIIZ(aweme2)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "success";
        }
        Aweme aweme3 = this.LIZIZ;
        if (aweme3 != null && C1693080u3D.LJIIZILJ(aweme3)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 || ((aweme = this.LIZIZ) != null && C1693080u3D.LJIILLIIL(aweme))) {
            Aweme aweme4 = this.LIZIZ;
            if (aweme4 != null && !C1693080u3D.LIZ(2, aweme4) && !C1693080u3D.LIZ(7, aweme4)) {
                return "";
            }
            Aweme aweme5 = this.LIZIZ;
            if (aweme5 != null && C1693090u3E.LJFF(aweme5)) {
                return "success";
            }
            Aweme aweme6 = this.LIZIZ;
            if (aweme6 == null || (adChargeConfig = aweme6.adChargeConfig) == null || adChargeConfig.finishedCount != 0) {
                return "sub_succ";
            }
            return "lock";
        }
        Aweme aweme7 = this.LIZIZ;
        if (aweme7 == null || !C1693080u3D.LJIIJJI(aweme7)) {
            return "";
        }
        Aweme aweme8 = this.LIZIZ;
        if (aweme8 != null && !C1693080u3D.LJIIJ(aweme8)) {
            return "";
        }
        Aweme aweme9 = this.LIZIZ;
        if (aweme9 != null) {
            LVideoAdChargeInfo lVideoAdChargeInfo = aweme9.lvideoAdChargeConfig;
            if (lVideoAdChargeInfo != null && lVideoAdChargeInfo.unlockType == 1) {
                return "success";
            }
            LVideoAdChargeInfo lVideoAdChargeInfo2 = aweme9.lvideoAdChargeConfig;
            if (lVideoAdChargeInfo2 != null && lVideoAdChargeInfo2.unlockType == 2) {
                return "sub_succ";
            }
        }
        return "lock";
    }

    public C1694190u50(Aweme aweme, InterfaceC1694180u4z interfaceC1694180u4z) {
        super(interfaceC1694180u4z);
        this.LIZIZ = aweme;
    }
}
