package X;

import Y.AConsumerS133S0100000_46;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.common.utils.RxJavaExtensionKt;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.risk.ReportActionType;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.miniluna.api.IMusicLunaApi;
import com.ss.android.ugc.aweme.miniluna.idl.media.FeedRelatedItem;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetAction;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.idl.media.VideoPlayable;
import com.ss.android.ugc.aweme.miniluna.repo.LunaRepository;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.plugin.ILunaPlayActionReportService;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AnK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194151AnK extends C2195731Aps implements ILunaPlayActionReportService, InterfaceC2199061AvF {
    public final PageContext a;
    public final CompositeDisposable b = new CompositeDisposable();
    public C1919000zvb c;

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onUnRegister() {
        super.onUnRegister();
        InterfaceC2194161AnL interfaceC2194161AnL = (InterfaceC2194161AnL) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194161AnL != null) {
            interfaceC2194161AnL.LJJJJZ(this);
        }
        this.b.dispose();
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
        C2194581Ao1 current;
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        String sceneName;
        C1919000zvb c1919000zvb;
        InterfaceC2195061Aon interfaceC2195061AonLJIILIIL;
        String str;
        List<FeedRelatedItem> list;
        DspPlaylist dspPlaylist;
        int preRiskResult;
        List<FeedRelatedItem> list2;
        InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) getService(InterfaceC2194801AoN.class);
        String str2 = null;
        if (interfaceC2194751AoI != null) {
            current = interfaceC2194751AoI.getCurrent();
        } else {
            current = null;
        }
        if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null) {
            C1919000zvb c1919000zvb2 = this.c;
            boolean z = true;
            if (c1919000zvb2 == null || (list2 = c1919000zvb2.LIZIZ) == null || ((list2 instanceof Collection) && list2.isEmpty())) {
                sceneName = lunaOriginData.getSceneName();
                MiniLunaSceneName.Companion.getClass();
                if (!Intrinsics.areEqual(sceneName, MiniLunaSceneName.AWEME_MANUAL.getSceneName()) || (Intrinsics.areEqual(lunaOriginData.getSceneName(), MiniLunaSceneName.SEARCH_TRACK_RECO.getSceneName()) && Intrinsics.areEqual(lunaOriginData.getSubSceneName(), MiniLunaSceneName.SEARCH.getSceneName()))) {
                    c1919000zvb = new C1919000zvb(CollectionsKt__CollectionsJVMKt.listOf(new FeedRelatedItem(lunaOriginData.getPlayableId(), C2194531Anw.LJII(lunaOriginData).getServerValue())), lunaOriginData.getRequestId());
                    this.c = c1919000zvb;
                } else {
                    c1919000zvb = null;
                }
            } else {
                Iterator<T> it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (Intrinsics.areEqual(((FeedRelatedItem) it.next()).getItemId(), lunaOriginData.getPlayableId())) {
                        if (Intrinsics.areEqual(c1919000zvb2.LIZJ, lunaOriginData.getRequestId())) {
                        }
                    }
                }
                sceneName = lunaOriginData.getSceneName();
                MiniLunaSceneName.Companion.getClass();
                if (!Intrinsics.areEqual(sceneName, MiniLunaSceneName.AWEME_MANUAL.getSceneName())) {
                }
                c1919000zvb = new C1919000zvb(CollectionsKt__CollectionsJVMKt.listOf(new FeedRelatedItem(lunaOriginData.getPlayableId(), C2194531Anw.LJII(lunaOriginData).getServerValue())), lunaOriginData.getRequestId());
                this.c = c1919000zvb;
            }
            if ((lunaOriginData instanceof VideoPlayable) || ((lunaOriginData instanceof TrackPlayable) && (preRiskResult = ((TrackPlayable) lunaOriginData).getTrack().getPreRiskResult()) != 1 && preRiskResult != 2)) {
                CompositeDisposable compositeDisposable = this.b;
                C2194861AoT c2194861AoT = LunaRepository.LIZ;
                String value = ReportActionType.PLAY.getValue();
                String serverValue = C2194531Anw.LJII(lunaOriginData).getServerValue();
                String playableId = lunaOriginData.getPlayableId();
                String sceneName2 = lunaOriginData.getSceneName();
                if (sceneName2 == null) {
                    sceneName2 = C2192061Ajx.LIZIZ(this.a);
                }
                InterfaceC2194751AoI interfaceC2194751AoI2 = (InterfaceC2194751AoI) getService(InterfaceC2194801AoN.class);
                if (interfaceC2194751AoI2 != null) {
                    interfaceC2195061AonLJIILIIL = interfaceC2194751AoI2.LJIILIIL();
                } else {
                    interfaceC2195061AonLJIILIIL = null;
                }
                if ((interfaceC2195061AonLJIILIIL instanceof DspPlaylist) && (dspPlaylist = (DspPlaylist) interfaceC2195061AonLJIILIIL) != null) {
                    str = dspPlaylist.LJII;
                } else {
                    str = null;
                }
                boolean zLIZIZ = C2193501AmH.LIZIZ(lunaOriginData);
                if (c1919000zvb == null || !c1919000zvb.LIZ) {
                    z = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                if (c1919000zvb != null) {
                    list = c1919000zvb.LIZIZ;
                    str2 = c1919000zvb.LIZJ;
                } else {
                    list = null;
                }
                compositeDisposable.add(RxJavaExtensionKt.LJ(C2198121Atj.LIZ.getReportActionsResponse(new IMusicLunaApi.ActionParams(CollectionsKt__CollectionsJVMKt.listOf(new NetAction(value, serverValue, playableId, sceneName2, str, zLIZIZ, boolValueOf, list, str2))))).subscribe(new AConsumerS133S0100000_46((Function1) AFLambdaS359S0000000_7.get$arr$(326), 46), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(lunaOriginData, 246), 46)));
            }
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    public C2194151AnK(PageContext pageContext) {
        this.a = pageContext;
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onRegister(String namespace) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        super.onRegister(namespace);
        InterfaceC2194161AnL interfaceC2194161AnL = (InterfaceC2194161AnL) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194161AnL != null) {
            interfaceC2194161AnL.LJJJJI(this);
        }
    }
}
