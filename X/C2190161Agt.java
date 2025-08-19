package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.guider.background.BackgroundPlayableGuideLogicCenter;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarLogicCenter;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1Agt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190161Agt extends C1363370lTQ {
    public static final /* synthetic */ int j = 0;
    public boolean d;
    public C2191101AiP e;
    public MinibarLogicCenter g;
    public BackgroundPlayableGuideLogicCenter h;
    public final ArrayList<C2191121AiR> c = new ArrayList<>();
    public final C2190171Agu f = new InterfaceC2190191Agw() { // from class: X.1Agu
        @Override // X.InterfaceC2190191Agw
        public final boolean useMiniLuna() {
            return this.LIZ.d;
        }
    };
    public final MutableLiveData<DspPlaylist> i = new MutableLiveData<>();

    @Override // X.C1363370lTQ, androidx.lifecycle.ViewModel
    public final void onCleared() {
        Iterator<C2191121AiR> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
        super.onCleared();
    }

    public final void Yk1(MDPageKey mDPageKey, TabInfo tabInfo, boolean z, boolean z2) {
        TabInfo tabInfoLJ;
        this.d = z2;
        C2191101AiP c2191101AiP = new C2191101AiP(this);
        this.c.add(c2191101AiP);
        this.e = c2191101AiP;
        MinibarLogicCenter minibarLogicCenter = new MinibarLogicCenter(this, this.e, this.f);
        this.c.add(minibarLogicCenter);
        this.g = minibarLogicCenter;
        C2191101AiP c2191101AiP2 = this.e;
        if (c2191101AiP2 != null) {
            tabInfoLJ = c2191101AiP2.LJ();
        } else {
            tabInfoLJ = null;
        }
        BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter = new BackgroundPlayableGuideLogicCenter(this, tabInfoLJ);
        this.c.add(backgroundPlayableGuideLogicCenter);
        this.h = backgroundPlayableGuideLogicCenter;
        C2191251Aie c2191251Aie = new C2191251Aie(mDPageKey, tabInfo, AccountProxyService.userService().isLogin(), z, false, z2);
        Iterator<C2191121AiR> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(c2191251Aie);
        }
    }
}
