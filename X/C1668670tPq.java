package X;

import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.keepbgplay.KeepBgPlayComponent;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.metrics.VideoPlayPauseEvent;

/* renamed from: X.0tPq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1668670tPq implements InterfaceC20207113vG {
    public final /* synthetic */ KeepBgPlayComponent LIZ;

    @Override // X.InterfaceC20207113vG
    public final boolean isPlaying() {
        return this.LIZ.a.feedPlayerContext().LJIJJLI(this.LIZ.LJLIL());
    }

    @Override // X.InterfaceC20207113vG
    public final void LIZ() {
        this.LIZ.a.feedPlayerContext().LJIIJ().LLIIJLIL().execCommand(new C1685790trS(false));
        this.LIZ.a.feedPlayerContext().LJIIJ().resumePlay();
    }

    @Override // X.InterfaceC20207113vG
    public final void moveToPrevious() {
        InterfaceC1688750twE interfaceC1688750twE;
        IBaseListFragmentPanel iBaseListFragmentPanelR2;
        C1668630tPm c1668630tPmLIZ;
        Fragment fragmentP = this.LIZ.a.getFragmentP();
        if (fragmentP != null && (c1668630tPmLIZ = C08C6.LIZ(fragmentP)) != null) {
            c1668630tPmLIZ.d = Boolean.FALSE;
        }
        ActivityResultCaller fragmentP2 = this.LIZ.a.getFragmentP();
        if ((fragmentP2 instanceof InterfaceC1688750twE) && (interfaceC1688750twE = (InterfaceC1688750twE) fragmentP2) != null && (iBaseListFragmentPanelR2 = interfaceC1688750twE.r2()) != null && (iBaseListFragmentPanelR2 instanceof InterfaceC1668680tPr)) {
            ((InterfaceC1668680tPr) iBaseListFragmentPanelR2).Q80();
        }
        Aweme awemeLJLIL = this.LIZ.LJLIL();
        if (awemeLJLIL != null) {
            KeepBgPlayComponent keepBgPlayComponent = this.LIZ;
            keepBgPlayComponent.LJZL(keepBgPlayComponent.LJL(awemeLJLIL), false, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20207113vG
    public final void tryPause() {
        long jLIZLLL;
        FeedPlayProgressParam feedPlayProgressParam;
        KeepBgPlayComponent keepBgPlayComponent = this.LIZ;
        int pageTypeP = keepBgPlayComponent.a.getPageTypeP();
        Fragment fragmentP = keepBgPlayComponent.a.getFragmentP();
        if (fragmentP != null) {
            if (fragmentP.getActivity() != null && (feedPlayProgressParam = (FeedPlayProgressParam) ((QPlayVM) ViewModelProviders.of(fragmentP).get(QPlayVM.class)).g.getValue()) != null) {
                jLIZLLL = (long) (feedPlayProgressParam.LIZLLL() * (feedPlayProgressParam.LJFF() / 100));
            } else {
                jLIZLLL = -1;
            }
            String eventType = keepBgPlayComponent.getEventType();
            VideoPlayPauseEvent videoPlayPauseEvent = new VideoPlayPauseEvent();
            videoPlayPauseEvent.LJJJJIZL(pageTypeP, keepBgPlayComponent.LJLIL());
            videoPlayPauseEvent.LJJJJZI = eventType;
            videoPlayPauseEvent.LJJJZ = "";
            videoPlayPauseEvent.LJJL = Long.valueOf(jLIZLLL);
            videoPlayPauseEvent.LJIJJ(keepBgPlayComponent.parentTrackNode(), new String[0]);
            videoPlayPauseEvent.post();
        }
        this.LIZ.a.feedPlayerContext().LJJIII();
    }

    public C1668670tPq(KeepBgPlayComponent keepBgPlayComponent) {
        this.LIZ = keepBgPlayComponent;
    }

    @Override // X.InterfaceC20207113vG
    public final void seekTo(long j) {
        this.LIZ.E.LIZLLL(j);
    }

    @Override // X.InterfaceC20207113vG
    public final void LIZJ(long j) {
        long currentPosition = this.LIZ.a.feedPlayerContext().LJIIJ().getCurrentPosition();
        this.LIZ.E.LIZLLL(Math.min(Math.max(0L, currentPosition + j), this.LIZ.a.feedPlayerContext().LJIIJ().getDuration()));
    }

    @Override // X.InterfaceC20207113vG
    public final void LIZIZ(boolean z) {
        C1668630tPm c1668630tPmLIZ;
        if (this.LIZ.LJLJI() == 1) {
            return;
        }
        Fragment fragmentP = this.LIZ.a.getFragmentP();
        if (fragmentP != null && (c1668630tPmLIZ = C08C6.LIZ(fragmentP)) != null) {
            c1668630tPmLIZ.d = Boolean.valueOf(z);
        }
        KeepBgPlayComponent keepBgPlayComponent = this.LIZ;
        if (keepBgPlayComponent.LJLJL(keepBgPlayComponent.LJLIL()) && !z) {
            this.LIZ.LLD(0);
            return;
        }
        Aweme awemeLJLIL = this.LIZ.LJLIL();
        if (awemeLJLIL == null) {
            return;
        }
        KeepBgPlayComponent keepBgPlayComponent2 = this.LIZ;
        keepBgPlayComponent2.LJZL(keepBgPlayComponent2.LJL(awemeLJLIL), true, z);
    }
}
