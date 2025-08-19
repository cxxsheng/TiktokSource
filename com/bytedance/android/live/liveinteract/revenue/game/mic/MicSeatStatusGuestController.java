package com.bytedance.android.live.liveinteract.revenue.game.mic;

import X.C0CHG;
import X.C0PZH;
import X.C307980BvV;
import X.C311230C1u;
import X.C651620PaP;
import X.C651630PaQ;
import X.InterfaceC658630Pli;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.wrds.LinkWRDSHelper;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData;
import com.bytedance.android.livesdkapi.depend.message.VideoChatDynamic1V7Info;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;

/* loaded from: classes8.dex */
public final class MicSeatStatusGuestController implements InterfaceC658630Pli {
    public boolean LIZIZ;
    public final CompositeDisposable LIZJ = new CompositeDisposable();

    @Override // X.InterfaceC658630Pli
    public final void onSeiUpdated(SeiAppData seiAppData) {
    }

    @Override // X.InterfaceC658630Pli
    public final void onDestroy() {
        ALogger.i("MicSeatStatusController#Guest", "onDestroy");
        this.LIZJ.clear();
        C651630PaQ.f.getClass();
        C651630PaQ c651630PaQLIZ = C651620PaP.LIZ();
        if (c651630PaQLIZ != null) {
            c651630PaQLIZ.d = false;
        }
    }

    @Override // X.InterfaceC658630Pli
    public final void onCreate() {
        Long lValueOf;
        boolean z;
        WRDSSettingItem<IRoomLinkMicSyncData> wRDSSettingItemAl1;
        Observable<IRoomLinkMicSyncData> observable;
        Disposable disposableSubscribe;
        WRDSSettingItem<IRoomLinkMicSyncData> wRDSSettingItemAl12;
        IRoomLinkMicSyncData iRoomLinkMicSyncDataLIZJ;
        ClientUIInfo clientUIInfo;
        VideoChatDynamic1V7Info videoChatDynamic1V7Info;
        C0PZH c0pzhLIZIZ = LinkWRDSHelper.LIZIZ();
        if (c0pzhLIZIZ != null && (wRDSSettingItemAl12 = c0pzhLIZIZ.al1()) != null && (iRoomLinkMicSyncDataLIZJ = wRDSSettingItemAl12.LIZJ()) != null && (clientUIInfo = iRoomLinkMicSyncDataLIZJ.getClientUIInfo()) != null && (videoChatDynamic1V7Info = clientUIInfo.getVideoChatDynamic1V7Info()) != null) {
            lValueOf = Long.valueOf(videoChatDynamic1V7Info.getStatus());
        } else {
            lValueOf = null;
        }
        InterfaceC658630Pli.LIZ.getClass();
        if (lValueOf != null && lValueOf.longValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.LIZIZ = z;
        C307980BvV c307980BvV = C311230C1u.LIZ;
        if (c307980BvV != null) {
            c307980BvV.LJZ(Boolean.valueOf(z), "is_mic_seat_fold");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate, WRDS#status: ");
        sb.append(lValueOf);
        sb.append(", isCurrentMicSeatStash: ");
        sb.append(this.LIZIZ);
        ALogger.i("MicSeatStatusController#Guest", StringBuilderCache.release(sb));
        C0PZH c0pzhLIZIZ2 = LinkWRDSHelper.LIZIZ();
        if (c0pzhLIZIZ2 != null && (wRDSSettingItemAl1 = c0pzhLIZIZ2.al1()) != null && (observable = wRDSSettingItemAl1.LJ) != null && (disposableSubscribe = observable.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 278), 120))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LIZJ);
        }
    }

    @Override // X.InterfaceC658630Pli
    public final void LJJ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClickFoldButton: ");
        sb.append(z);
        ALogger.i("MicSeatStatusController#Guest", StringBuilderCache.release(sb));
        boolean z2 = !z;
        C651630PaQ.f.getClass();
        C651630PaQ c651630PaQLIZ = C651620PaP.LIZ();
        if (c651630PaQLIZ != null) {
            c651630PaQLIZ.d = true;
        }
        this.LIZIZ = z2;
        C307980BvV c307980BvV = C311230C1u.LIZ;
        if (c307980BvV != null) {
            c307980BvV.LJZ(Boolean.valueOf(z2), "is_mic_seat_fold");
        }
        C0CHG.LJI(z2);
    }
}
