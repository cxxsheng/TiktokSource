package X;

import com.bytedance.android.live.revlink.api.ILinkService;
import com.ss.ttm.player.MediaPlayer;
import java.util.Map;

/* renamed from: X.0sh0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640870sh0 {
    public final void LIZ() {
        InterfaceC1640830sgw interfaceC1640830sgw = (InterfaceC1640830sgw) C658270Pl8.LIZ(InterfaceC1640830sgw.class);
        AbstractC1616020s2v abstractC1616020s2v = new AbstractC1616020s2v() { // from class: X.16qP
            @Override // X.AbstractC1616020s2v
            public final void LIZIZ(Map map, C1616030s2w c1616030s2w) {
            }

            @Override // X.AbstractC1616020s2v
            public final boolean LIZ(int i, Map map, C1616030s2w c1616030s2w) {
                C20991216yR c20991216yRLJLJLJ;
                if ((i == 1 || i == 2) && C20901916k2.LIZLLL() != null && (c20991216yRLJLJLJ = C20901916k2.LIZLLL().LJLJLJ()) != null && c20991216yRLJLJLJ.LJJLL() && C20901916k2.LIZLLL() != null && C20901916k2.LIZLLL().LJLJLJ() != null) {
                    C20991216yR c20991216yRLJLJLJ2 = C20901916k2.LIZLLL().LJLJLJ();
                    C0P7C.LLLJ.getClass();
                    c20991216yRLJLJLJ2.LJL(new C20993716yq(C643810P6y.LIZIZ));
                    C670470QBm chorusService = ((C17CZ) C1486680ogJ.LIZ(C17CZ.class)).getChorusService();
                    if (chorusService != null && chorusService.LJ()) {
                        chorusService.LIZIZ(Long.toString(((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getRevenueLinkDataHolder().getChannelId()));
                        return false;
                    }
                }
                return false;
            }
        };
        InterfaceC1640830sgw.LJIILIIL.getClass();
        interfaceC1640830sgw.pS0(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR, abstractC1616020s2v);
    }

    public final void LIZIZ() {
        InterfaceC1640830sgw interfaceC1640830sgw = (InterfaceC1640830sgw) C658270Pl8.LIZ(InterfaceC1640830sgw.class);
        InterfaceC1640830sgw.LJIILIIL.getClass();
        interfaceC1640830sgw.unregisterPerformanceStrategyTask(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
    }
}
