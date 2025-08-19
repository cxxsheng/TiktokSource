package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;

/* renamed from: X.06xd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1819006xd implements InterfaceC1819106xe, C07VH {
    public Episode a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final IMainEpisode LIZ() {
        Episode episode = this.a;
        if (episode != null) {
            return (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
        }
        return null;
    }

    public final void LIZIZ(Integer num, Integer num2) {
        IMainEpisode iMainEpisode;
        ReplayPaidInfo replayPaidInfo;
        IMainEpisode iMainEpisode2;
        ReplayPaidInfo replayPaidInfo2;
        if (AnonymousClass0701.LIZLLL().isSaas()) {
            return;
        }
        if (num != null) {
            num.intValue();
            Episode episode = this.a;
            if (episode != null && (iMainEpisode2 = (IMainEpisode) episode.castTo(IMainEpisode.class)) != null && (replayPaidInfo2 = iMainEpisode2.getReplayPaidInfo()) != null) {
                replayPaidInfo2.setViewRight(num.intValue());
            }
        }
        if (num2 != null) {
            num2.intValue();
            Episode episode2 = this.a;
            if (episode2 != null && (iMainEpisode = (IMainEpisode) episode2.castTo(IMainEpisode.class)) != null && (replayPaidInfo = iMainEpisode.getReplayPaidInfo()) != null) {
                replayPaidInfo.setDelivery(num2.intValue());
            }
        }
    }
}
