package X;

import com.ss.android.ugc.aweme.abtest.bean.DisableMiniDiversion;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.miniluna.vip.LunaCommercializationAB;
import com.ss.android.ugc.aweme.player.player.PageContext;

/* renamed from: X.1Ale, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193111Ale {
    public final /* synthetic */ C2193341Am1 LIZ;

    public final int LIZ() {
        PageContext pageContextLJIILIIL;
        DiversionEntranceParam diversionEntranceParam;
        int i;
        if (LunaCommercializationAB.LIZ()) {
            InterfaceC2193541AmL interfaceC2193541AmL = this.LIZ.a;
            if (interfaceC2193541AmL != null && (pageContextLJIILIIL = interfaceC2193541AmL.LJIILIIL()) != null && (diversionEntranceParam = pageContextLJIILIIL.e) != null && diversionEntranceParam.c && !DisableMiniDiversion.LIZIZ()) {
                if (MusicABTest.createIMusicABTestbyMonsterPlugin(false).getMiniLunaDiversionRoadOpt() && !GuideUseLunaUtils.LJIL(false)) {
                    i = 20;
                } else {
                    i = 30;
                }
                return C1098904Bk.LIZIZ(i);
            }
            return C1098904Bk.LIZIZ(36);
        }
        return C1098904Bk.LIZIZ(56);
    }

    public C2193111Ale(C2193341Am1 c2193341Am1) {
        this.LIZ = c2193341Am1;
    }
}
