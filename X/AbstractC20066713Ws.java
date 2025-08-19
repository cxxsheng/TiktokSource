package X;

import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.playerkit.model.DashPlayInfo;
import com.vivo.push.BuildConfig;

/* renamed from: X.13Ws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20066713Ws implements InterfaceC20055013Sf {
    public final InterfaceC20049613Qd a;

    @Override // X.InterfaceC20055013Sf
    public /* synthetic */ void LIZ(C13XJ c13xj) {
    }

    public AbstractC20066713Ws(InterfaceC20049613Qd interfaceC20049613Qd) {
        this.a = interfaceC20049613Qd;
    }

    public static void LIZLLL(C13XJ c13xj, DashPlayInfo dashPlayInfo) {
        c13xj.setIntOption(LivePhotoEditExperiments.DEFAULT, dashPlayInfo.LJIILLIIL);
        c13xj.setIntOption(501, dashPlayInfo.LJIIZILJ);
        c13xj.setIntOption(502, dashPlayInfo.LJIJJLI);
        c13xj.setIntOption(BuildConfig.VERSION_CODE, dashPlayInfo.LJIJ);
        c13xj.setIntOption(505, dashPlayInfo.LJIJI);
        c13xj.setIntOption(506, dashPlayInfo.LJIJJ);
        c13xj.setFloatOption(529, dashPlayInfo.LJIL);
        c13xj.setFloatOption(527, dashPlayInfo.LJJ);
        c13xj.setFloatOption(528, dashPlayInfo.LJJI);
    }
}
