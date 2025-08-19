package com.bytedance.android.live.liveinteract.revenue.game.mic;

import X.C0CHG;
import X.C0PZH;
import X.C307980BvV;
import X.C309360Bxj;
import X.C311230C1u;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC658630Pli;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.revenue.game.api.LinkMicGameApi;
import com.bytedance.android.live.liveinteract.wrds.LinkWRDSHelper;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData;
import com.bytedance.android.livesdkapi.depend.message.VideoChatDynamic1V7Info;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS85S0110000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MicSeatStatusAnchorController implements InterfaceC658630Pli {
    public final Context LIZIZ;
    public boolean LIZJ;
    public final CompositeDisposable LIZLLL;

    @Override // X.InterfaceC658630Pli
    public final void onSeiUpdated(SeiAppData seiAppData) {
    }

    @Override // X.InterfaceC658630Pli
    public final void onDestroy() {
        ALogger.i("MicSeatStatusController#Anchor", "onDestroy");
        this.LIZLLL.clear();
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
        this.LIZJ = z;
        C307980BvV c307980BvV = C311230C1u.LIZ;
        if (c307980BvV != null) {
            c307980BvV.LJZ(Boolean.valueOf(z), "is_mic_seat_fold");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate, status: ");
        sb.append(lValueOf);
        sb.append(", isCurrentMicSeatStash: ");
        sb.append(this.LIZJ);
        ALogger.i("MicSeatStatusController#Anchor", StringBuilderCache.release(sb));
        C0PZH c0pzhLIZIZ2 = LinkWRDSHelper.LIZIZ();
        if (c0pzhLIZIZ2 != null && (wRDSSettingItemAl1 = c0pzhLIZIZ2.al1()) != null && (observable = wRDSSettingItemAl1.LJ) != null && (disposableSubscribe = observable.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 277), 119))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LIZLLL);
        }
    }

    public MicSeatStatusAnchorController(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = context;
        this.LIZLLL = new CompositeDisposable();
    }

    @Override // X.InterfaceC658630Pli
    public final void LJJ(boolean z) {
        long roomId;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClickFoldButton: ");
        sb.append(z);
        ALogger.i("MicSeatStatusController#Anchor", StringBuilderCache.release(sb));
        int i = 1;
        boolean z2 = !z;
        LinkMicGameApi linkMicGameApi = (LinkMicGameApi) LiveClient.get().getService(LinkMicGameApi.class);
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        if (z2) {
            i = 2;
        }
        Disposable disposableSubscribe = RxUtilKt.LJFF(linkMicGameApi.positionStashPop(roomId, i)).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS85S0110000_15(z2, this, 1), 119), new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 276), 119));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LIZLLL);
        }
        C0CHG.LJI(z2);
    }
}
