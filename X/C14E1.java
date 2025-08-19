package X;

import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.tablandback.BackComponentConfig;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14E1, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14E1 implements InterfaceC20272714Dy {
    public final BackComponentConfig LIZ;

    @Override // X.InterfaceC20272714Dy
    public final void LIZ(String foldReason) {
        Intrinsics.checkNotNullParameter(foldReason, "foldReason");
    }

    @Override // X.InterfaceC20272714Dy
    public final void LIZIZ(String failReason) {
        Intrinsics.checkNotNullParameter(failReason, "failReason");
    }

    @Override // X.InterfaceC20272714Dy
    public final void LIZJ() {
    }

    @Override // X.InterfaceC20272714Dy
    public final void LIZLLL(C20272814Dz callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.InterfaceC20272714Dy
    public final void onClose(String closeReason) {
        Intrinsics.checkNotNullParameter(closeReason, "closeReason");
    }

    @Override // X.InterfaceC20272714Dy
    public final void onShow() {
    }

    public C14E1(BackComponentConfig backComponentConfig) {
        this.LIZ = backComponentConfig;
    }

    public final void LJ(String str, String str2, String str3) {
        C14E2 mPFTabLandBackAbility;
        String str4;
        Integer num;
        Integer numValueOf;
        Map<String, Integer> mapLIZJ;
        Map<String, String> mapLIZLLL;
        List<String> listLJ;
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            BackComponentConfig backComponentConfig = this.LIZ;
            if ((backComponentConfig != null && (listLJ = backComponentConfig.LJ()) != null && listLJ.contains(str)) || (mPFTabLandBackAbility = EzHomePage.getMPFTabLandBackAbility()) == null) {
                return;
            }
            BackComponentConfig backComponentConfig2 = this.LIZ;
            Integer numValueOf2 = null;
            if (backComponentConfig2 != null && (mapLIZLLL = backComponentConfig2.LIZLLL()) != null) {
                str4 = mapLIZLLL.get(str2);
            } else {
                str4 = null;
            }
            BackComponentConfig backComponentConfig3 = this.LIZ;
            if (backComponentConfig3 != null && (mapLIZJ = backComponentConfig3.LIZJ()) != null) {
                num = mapLIZJ.get(str);
            } else {
                num = null;
            }
            BackComponentConfig backComponentConfig4 = this.LIZ;
            if (backComponentConfig4 != null) {
                numValueOf = Integer.valueOf(backComponentConfig4.LIZIZ());
            } else {
                numValueOf = null;
            }
            BackComponentConfig backComponentConfig5 = this.LIZ;
            if (backComponentConfig5 != null) {
                numValueOf2 = Integer.valueOf(backComponentConfig5.LIZ());
            }
            mPFTabLandBackAbility.R21(new C14E0(str2, str, str3, str2, new C14E4(str4, num, numValueOf, numValueOf2)), this);
        }
    }
}
