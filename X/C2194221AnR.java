package X;

import Y.AActionS117S1100000_44;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.common.utils.RxJavaExtensionKt;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.risk.RiskInfoUpdateService;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.idl.media.VideoPlayable;
import com.ss.android.ugc.aweme.miniluna.repo.LunaRepository;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AnR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194221AnR extends RiskInfoUpdateService {
    @Override // com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.risk.RiskInfoUpdateService
    public final void LJJJZ(DspPlaylist playlist, C2194581Ao1 dataSource) {
        MDLunaDataSource mDLunaDataSource;
        Intrinsics.checkNotNullParameter(playlist, "playlist");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        if ((dataSource instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) dataSource) != null) {
            IPlayable lunaOriginData = mDLunaDataSource.getLunaOriginData();
            if (lunaOriginData instanceof TrackPlayable) {
                TrackPlayable trackPlayable = (TrackPlayable) lunaOriginData;
                if (trackPlayable.getTrack().getExpireAt() != null && trackPlayable.getTrack().isExpired()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(mDLunaDataSource.getId());
                    sb.append(playlist.LJIIJJI().LIZ);
                    sb.append(playlist.hashCode());
                    String strLJJJLIIL = RiskInfoUpdateService.LJJJLIIL(RiskInfoUpdateService.LJJJLL(mDLunaDataSource).getType(), StringBuilderCache.release(sb));
                    if (LJJJLZIJ().contains(strLJJJLIIL)) {
                        return;
                    }
                    LJJJLZIJ().add(strLJJJLIIL);
                    CompositeDisposable compositeDisposable = this.a;
                    C2194861AoT c2194861AoT = LunaRepository.LIZ;
                    Observable observableDoFinally = RxExtKt.io2main(LunaRepository.LJIIIIZZ(trackPlayable.getTrack(), "", "guide_use_default")).doFinally(new AActionS117S1100000_44(this, strLJJJLIIL, 0));
                    Intrinsics.checkNotNullExpressionValue(observableDoFinally, "doFinally(...)");
                    compositeDisposable.add(RxJavaExtensionKt.LIZ(observableDoFinally));
                    return;
                }
                return;
            }
            if (lunaOriginData instanceof VideoPlayable) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(mDLunaDataSource.getId());
                sb2.append(playlist.LJIIJJI().LIZ);
                sb2.append(playlist.hashCode());
                String strLJJJLIIL2 = RiskInfoUpdateService.LJJJLIIL(RiskInfoUpdateService.LJJJLL(mDLunaDataSource).getType(), StringBuilderCache.release(sb2));
                if (LJJJLZIJ().contains(strLJJJLIIL2)) {
                    return;
                }
                LJJJLZIJ().add(strLJJJLIIL2);
                VideoPlayable videoPlayable = (VideoPlayable) lunaOriginData;
                if (videoPlayable.getVideo().getExpireAt() != null && videoPlayable.getVideo().isExpired()) {
                    CompositeDisposable compositeDisposable2 = this.a;
                    C2194861AoT c2194861AoT2 = LunaRepository.LIZ;
                    Observable observableDoFinally2 = RxExtKt.io2main(LunaRepository.LJIIIZ(videoPlayable.getVideo())).doFinally(new AActionS117S1100000_44(this, strLJJJLIIL2, 1));
                    Intrinsics.checkNotNullExpressionValue(observableDoFinally2, "doFinally(...)");
                    compositeDisposable2.add(RxJavaExtensionKt.LIZ(observableDoFinally2));
                }
            }
        }
    }
}
