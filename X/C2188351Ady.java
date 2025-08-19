package X;

import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import io.reactivex.Observable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ady, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2188351Ady extends DspPlaylist {
    public int LJIIJJI;
    public PlayMode LJIIJ = PlayMode.LIST_LOOP;
    public C2189241AfP LJIIL = C2189241AfP.LJIIIIZZ;
    public final C2188341Adx LJIILIIL = new DspDataLoader() { // from class: X.1Adx
        @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader
        public final Observable<List<C2194581Ao1>> LIZIZ(C2188001AdP param) {
            Intrinsics.checkNotNullParameter(param, "param");
            Observable<List<C2194581Ao1>> observableJust = Observable.just(this.LJ.LIZIZ);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }

        @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader
        public final Observable<List<C2194581Ao1>> LIZJ(C2188001AdP param) {
            Intrinsics.checkNotNullParameter(param, "param");
            this.LJ.setHasMore(false);
            LIZ().onNext(CollectionsKt__CollectionsKt.emptyList());
            InterfaceC2188361Adz interfaceC2188361Adz = this.LJ.LJI;
            if (interfaceC2188361Adz != null) {
                Object[] objArr = new Object[2];
                objArr[0] = Integer.valueOf(param.LIZ);
                DspScene dspScene = param.LIZIZ;
                if (dspScene == null) {
                    dspScene = DspScene.UNKNOWN;
                }
                objArr[1] = Integer.valueOf(dspScene.getServerValue());
                interfaceC2188361Adz.loadMore(objArr);
            }
            Observable<List<C2194581Ao1>> observableJust = Observable.just(CollectionsKt__CollectionsKt.emptyList());
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
    };

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final DspDataLoader LJI() {
        return this.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final PlayMode LJIIIZ() {
        return this.LJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final C2189241AfP LJIIJJI() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC2195061Aon
    public final int getCurrentIndex() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC2195061Aon
    public final void LIZ(int i) {
        this.LJIIJJI = i;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final void LJIILL(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "<set-?>");
        this.LJIIJ = playMode;
    }

    @Override // com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist
    public final boolean LJIILJJIL(C2194581Ao1 dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        if (this.LIZIZ.size() - LJIILIIL(dataSource) <= 3) {
            return true;
        }
        return false;
    }
}
