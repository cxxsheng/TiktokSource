package X;

import android.view.Surface;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.13Wv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20067013Wv implements InterfaceC20067413Wz {
    public final C20066913Wu a;
    public final List<InterfaceC20067413Wz> b = new CopyOnWriteArrayList();

    @Override // X.InterfaceC20049713Qe
    public final boolean LIZLLL(PlayerCommand playerCommand) {
        return true;
    }

    @Override // X.InterfaceC20067413Wz
    public final /* synthetic */ int getOrder() {
        return 0;
    }

    @Override // X.InterfaceC20067413Wz
    public final /* synthetic */ boolean isEnable() {
        return true;
    }

    @Override // X.InterfaceC20067413Wz
    public final void LJ() {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC20067413Wz) it.next()).LJ();
        }
    }

    @Override // X.InterfaceC20067413Wz
    public final void LJIIIZ() {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC20067413Wz) it.next()).LJIIIZ();
        }
    }

    @Override // X.InterfaceC20067413Wz
    public final void LJIILIIL() {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC20067413Wz) it.next()).LJIILIIL();
        }
    }

    @Override // X.InterfaceC20067413Wz
    public final void LJIJI() {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC20067413Wz) it.next()).LJIJI();
        }
    }

    @Override // X.InterfaceC20067413Wz
    public final void LJJII() {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC20067413Wz) it.next()).LJJII();
        }
    }

    @Override // X.InterfaceC20067413Wz
    public final void LJJIL() {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC20067413Wz) it.next()).LJJIL();
        }
    }

    @Override // X.InterfaceC20067413Wz
    public final void LJJIZ() {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC20067413Wz) it.next()).LJJIZ();
        }
    }

    @Override // X.InterfaceC20067413Wz
    public final void LJJJIL() {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC20067413Wz) it.next()).LJJJIL();
        }
    }

    @Override // X.InterfaceC20067413Wz
    public final void LJJJJI() {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC20067413Wz) it.next()).LJJJJI();
        }
    }

    @Override // X.InterfaceC20067413Wz
    public final void LJJJJIZL() {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC20067413Wz) it.next()).LJJJJIZL();
        }
    }

    @Override // X.InterfaceC20067413Wz
    public final void LJJJJZ() {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC20067413Wz) it.next()).LJJJJZ();
        }
    }

    @Override // X.InterfaceC20067413Wz
    public final void LJJL() {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC20067413Wz) it.next()).LJJL();
        }
    }

    @Override // X.InterfaceC20067413Wz
    public final void LJJLIIIIJ() {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC20067413Wz) it.next()).LJJLIIIIJ();
        }
    }

    @Override // X.InterfaceC20067413Wz
    public final void onSeekStart() {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC20067413Wz) it.next()).onSeekStart();
        }
    }

    @Override // X.C13X4
    public final Map<String, String> LJIIIIZZ() {
        HashMap map = new HashMap();
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            Map<String, String> mapLJIIIIZZ = ((C13X4) it.next()).LJIIIIZZ();
            if (mapLJIIIIZZ != null) {
                map.putAll(mapLJIIIIZZ);
            }
        }
        return map;
    }

    @Override // X.C13X4
    public final Map<String, String> LJIIJ() {
        HashMap map = new HashMap();
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            Map<String, String> mapLJIIJ = ((C13X4) it.next()).LJIIJ();
            if (mapLJIIJ != null) {
                map.putAll(mapLJIIJ);
            }
        }
        return map;
    }

    @Override // X.C13X4
    public final Map<String, String> LJIL() {
        HashMap map = new HashMap();
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            Map<String, String> mapLJIL = ((C13X4) it.next()).LJIL();
            if (mapLJIL != null) {
                map.putAll(mapLJIL);
            }
        }
        return map;
    }

    @Override // X.C13X4
    public final Map<String, String> LJJJJJ() {
        HashMap map = new HashMap();
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            Map<String, String> mapLJJJJJ = ((C13X4) it.next()).LJJJJJ();
            if (mapLJJJJJ != null) {
                map.putAll(mapLJJJJJ);
            }
        }
        return map;
    }

    @Override // X.C13X4
    public final Map<String, String> LJJJJLL() {
        HashMap map = new HashMap();
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            Map<String, String> mapLJJJJLL = ((C13X4) it.next()).LJJJJLL();
            if (mapLJJJJLL != null) {
                map.putAll(mapLJJJJLL);
            }
        }
        return map;
    }

    public C20067013Wv(C20066913Wu c20066913Wu) {
        this.a = c20066913Wu;
    }

    public final void LIZ(C20049813Qf c20049813Qf) {
        if (c20049813Qf == null || !c20049813Qf.isEnable() || ((CopyOnWriteArrayList) this.b).contains(c20049813Qf)) {
            return;
        }
        ((CopyOnWriteArrayList) this.b).add(c20049813Qf);
    }

    @Override // X.InterfaceC20067413Wz
    public final void LJIILJJIL(Surface surface) {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC20067413Wz) it.next()).LJIILJJIL(surface);
        }
    }

    @Override // X.InterfaceC20067413Wz
    public final void LJIIZILJ(Surface surface) {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC20067413Wz) it.next()).LJIIZILJ(surface);
        }
    }

    @Override // X.InterfaceC20067413Wz
    public final void LJJ(Map<String, Object> map) {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC20067413Wz) it.next()).LJJ(map);
        }
    }

    @Override // X.InterfaceC20067413Wz
    public final void LJJJJLI(boolean z) {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC20067413Wz) it.next()).LJJJJLI(z);
        }
    }

    @Override // X.InterfaceC20067413Wz
    public final void LJJLIIIJILLIZJL(boolean z) {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC20067413Wz) it.next()).LJJLIIIJILLIZJL(z);
        }
    }

    @Override // X.InterfaceC20067413Wz
    public final void LJJLIIIJJIZ(Map<String, Object> map) {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC20067413Wz) it.next()).LJJLIIIJJIZ(map);
        }
    }

    @Override // X.InterfaceC20049713Qe
    public final <T> T execCommand(PlayerCommand<T> playerCommand) {
        if (playerCommand == null) {
            return null;
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC20049713Qe interfaceC20049713Qe = (InterfaceC20049713Qe) it.next();
            if (interfaceC20049713Qe.LIZLLL(playerCommand)) {
                return (T) interfaceC20049713Qe.execCommand(playerCommand);
            }
        }
        return (T) C13YW.LIZ(this.a, playerCommand);
    }
}
