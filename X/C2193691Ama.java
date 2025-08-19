package X;

import Y.AObjectS174S0100000_37;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ama, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193691Ama extends AbstractC1363360lTP<C1363330lTM> {
    public final InterfaceC1363350lTO LIZLLL;
    public final TrackPlayable LJ;
    public FrameLayout LJFF;

    @Override // X.AbstractC1363360lTP
    public final void LIZJ() {
        MutableLiveData<List<Integer>> mutableLiveData;
        C1363330lTM c1363330lTM = (C1363330lTM) this.LIZJ;
        if (c1363330lTM != null && (mutableLiveData = c1363330lTM.c) != null) {
            mutableLiveData.observe(this.LIZIZ, new AObjectS174S0100000_37(this, 78));
        }
    }

    @Override // X.AbstractC1363360lTP
    public final void LIZ() {
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        C2194581Ao1 current;
        TrackPlayable trackPlayableLIZIZ;
        C1363330lTM c1363330lTM = (C1363330lTM) this.LIZJ;
        if (c1363330lTM != null) {
            InterfaceC1363350lTO interfaceC1363350lTO = this.LIZLLL;
            if (interfaceC1363350lTO != null) {
                abstractC2194381AnhLJLLLL = interfaceC1363350lTO.LJLLLL();
            } else {
                abstractC2194381AnhLJLLLL = null;
            }
            TrackPlayable trackPlayable = this.LJ;
            if (trackPlayable != null) {
                c1363330lTM.c.postValue(C2194571Ao0.LIZLLL(trackPlayable.getTrack()));
            } else {
                if (abstractC2194381AnhLJLLLL == null || (current = abstractC2194381AnhLJLLLL.getCurrent()) == null || (trackPlayableLIZIZ = C2194621Ao5.LIZIZ(current)) == null) {
                    return;
                }
                c1363330lTM.c.postValue(C2194571Ao0.LIZLLL(trackPlayableLIZIZ.getTrack()));
            }
        }
    }

    @Override // X.AbstractC1363360lTP
    public final void LIZIZ(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LJFF = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tls);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2193691Ama(MDBaseFragment hostFragment, InterfaceC1363350lTO interfaceC1363350lTO, TrackPlayable trackPlayable) {
        super(C1363330lTM.class, hostFragment);
        Intrinsics.checkNotNullParameter(hostFragment, "hostFragment");
        this.LIZLLL = interfaceC1363350lTO;
        this.LJ = trackPlayable;
    }
}
