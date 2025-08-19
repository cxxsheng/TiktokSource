package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.0YVD, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YVD {
    public static final int LIZJ = PlayerSettingCenter.getPlayerSearchPlayerPoolSize();
    public final List<IPlayerManager> LIZ = new LinkedList();
    public final ArrayList<WeakReference<InterfaceC867960XuZ>> LIZIZ = new ArrayList<>();

    public final C20073713Zk LIZ() {
        if (((LinkedList) this.LIZ).size() >= LIZJ) {
            IPlayerManager iPlayerManager = (IPlayerManager) ((LinkedList) this.LIZ).get(r1.size() - 1);
            iPlayerManager.LJLJJI();
            iPlayerManager.release();
            if (!this.LIZIZ.isEmpty()) {
                for (int i = 0; i < this.LIZIZ.size(); i++) {
                    InterfaceC867960XuZ interfaceC867960XuZ = this.LIZIZ.get(i).get();
                    if (interfaceC867960XuZ != null) {
                        interfaceC867960XuZ.LIZ(iPlayerManager);
                    }
                }
            }
            ((LinkedList) this.LIZ).remove(r1.size() - 1);
        }
        C20073713Zk c20073713ZkLIZ = C1690690tzM.LIZ(true, false);
        ((LinkedList) this.LIZ).add(c20073713ZkLIZ);
        return c20073713ZkLIZ;
    }

    public final void LIZIZ(IPlayerManager iPlayerManager) {
        if (iPlayerManager == null) {
            return;
        }
        iPlayerManager.LJLJJI();
        try {
            iPlayerManager.release();
            ((LinkedList) this.LIZ).remove(iPlayerManager);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new20.uti.pla56", "rec14pla", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZJ(InterfaceC867960XuZ interfaceC867960XuZ) {
        if (interfaceC867960XuZ == null) {
            return;
        }
        for (int i = 0; i < this.LIZIZ.size(); i++) {
            if (interfaceC867960XuZ.equals(this.LIZIZ.get(i).get())) {
                return;
            }
        }
        this.LIZIZ.add(new WeakReference<>(interfaceC867960XuZ));
    }

    public final void LIZLLL(InterfaceC867960XuZ interfaceC867960XuZ) {
        if (interfaceC867960XuZ == null) {
            return;
        }
        for (int i = 0; i < this.LIZIZ.size(); i++) {
            if (interfaceC867960XuZ.equals(this.LIZIZ.get(i).get())) {
                if (i != -1) {
                    this.LIZIZ.remove(i);
                    return;
                }
                return;
            }
        }
    }
}
