package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.guider.background.BackgroundPlayableGuideLogicCenter;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarLogicCenter;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* renamed from: X.1Afu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2189551Afu extends C1363370lTQ {
    public final TabInfo c;
    public boolean d;
    public final MinibarLogicCenter e;
    public final BackgroundPlayableGuideLogicCenter f;
    public final MutableLiveData<DspPlaylist> g;

    @Override // X.C1363370lTQ, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.e.LIZLLL();
        BackgroundPlayableGuideLogicCenter backgroundPlayableGuideLogicCenter = this.f;
        backgroundPlayableGuideLogicCenter.getClass();
        ActivityStack.removeAppBackGroundListener(backgroundPlayableGuideLogicCenter);
    }

    public C2189551Afu() {
        TabInfo tabInfo = TabInfo.DSP_OTHER_COLLECTION;
        this.c = tabInfo;
        this.e = new MinibarLogicCenter(this, new InterfaceC2191151AiU() { // from class: X.1Afw
            @Override // X.InterfaceC2191151AiU
            public final int LIZ() {
                return 0;
            }
        }, new InterfaceC2190191Agw() { // from class: X.1Afv
            @Override // X.InterfaceC2190191Agw
            public final boolean useMiniLuna() {
                return this.LIZ.d;
            }
        });
        this.f = new BackgroundPlayableGuideLogicCenter(this, tabInfo);
        this.g = new MutableLiveData<>();
    }
}
