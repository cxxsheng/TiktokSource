package com.bytedance.android.live.browser.jsbridge.state.annieObservable;

import X.AbstractC1443570nYm;
import X.C1566805y3;
import X.C1756906nc;
import X.InterfaceC1162704Zy;
import X.InterfaceC1725406iX;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.annie.api.data.subscribe.BaseDataObsProvider;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.livesdk.chatroom.VSDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class CurrentEpisodeState extends BaseDataObsProvider<Episode> {
    public final DataCenter b;
    public final VSDataContext c;
    public final Disposable d;
    public final InterfaceC1725406iX e;
    public final Disposable f;

    @Override // com.bytedance.android.annie.api.data.subscribe.BaseDataObsProvider, com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final String key() {
        return IStateObservingService.ObservableState.CurrentEpisode.LIZIZ.getKeyString();
    }

    @Override // X.InterfaceC1428420nAL
    public final void onRelease() {
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.f;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final Object LIZJ() {
        InterfaceC1162704Zy<Episode> episode;
        Episode value;
        InterfaceC1162704Zy<Episode> episode2;
        Episode value2;
        VSDataContext vSDataContext = this.c;
        if (vSDataContext == null || (episode2 = vSDataContext.getEpisode()) == null || (value2 = episode2.getValue()) == null) {
            InterfaceC1725406iX interfaceC1725406iX = this.e;
            if (interfaceC1725406iX == null || (episode = interfaceC1725406iX.getEpisode()) == null || (value = episode.getValue()) == null) {
                return this.b.get("data_vs_episode_data", (String) null);
            }
            return value;
        }
        return value2;
    }

    public CurrentEpisodeState(DataCenter dataCenter) {
        Disposable disposableSubscribe;
        InterfaceC1162704Zy<Episode> episode;
        Observable<AbstractC1443570nYm<Episode>> observableOnValueChanged;
        InterfaceC1162704Zy<Episode> episode2;
        Observable<AbstractC1443570nYm<Episode>> observableOnValueChanged2;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
        VSDataContext.f6253m.getClass();
        VSDataContext vSDataContextLIZIZ = C1566805y3.LIZIZ(dataCenter);
        this.c = vSDataContextLIZIZ;
        Disposable disposableSubscribe2 = null;
        if (vSDataContextLIZIZ != null && (episode2 = vSDataContextLIZIZ.getEpisode()) != null && (observableOnValueChanged2 = episode2.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 775), 338));
        } else {
            disposableSubscribe = null;
        }
        this.d = disposableSubscribe;
        InterfaceC1725406iX interfaceC1725406iXLIZLLL = C1756906nc.LIZLLL(dataCenter);
        this.e = interfaceC1725406iXLIZLLL;
        if (interfaceC1725406iXLIZLLL != null && (episode = ((ReplayDataContext) interfaceC1725406iXLIZLLL).getEpisode()) != null && (observableOnValueChanged = episode.onValueChanged()) != null) {
            disposableSubscribe2 = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 776), 338));
        }
        this.f = disposableSubscribe2;
    }
}
