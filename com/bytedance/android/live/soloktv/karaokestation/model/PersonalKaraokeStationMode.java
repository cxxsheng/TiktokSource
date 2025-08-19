package com.bytedance.android.live.soloktv.karaokestation.model;

import X.AbstractC19783912Ly;
import X.C0A5V;
import X.C12M5;
import X.C1637570sbg;
import X.C945080aal;
import Y.AConsumerS93S0100000_5;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.soloktv.api.PracticesongApi;
import com.bytedance.android.live.soloktv.api.SoloKtvApi;
import com.bytedance.android.live.soloktv.model.GetPersonalKtvResponse;
import com.bytedance.android.live.soloktv.model.JumpRealTimeChorusRoomParams;
import com.bytedance.android.live.soloktv.model.PersonalKaraokeAnchorGetSongInfoResponse;
import com.bytedance.android.live.soloktv.model.PersonalKaraokeTabListResponse;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PersonalKaraokeStationMode {
    public static final /* synthetic */ int LIZ = 0;

    public final Disposable LIZLLL(long j, Function1<? super C12M5<PersonalKaraokeTabListResponse>, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        Observable<C12M5<PersonalKaraokeTabListResponse>> observableSyncPersonalKaraokeTabList;
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        SoloKtvApi soloKtvApi = (SoloKtvApi) LiveClient.get().getService(SoloKtvApi.class);
        if (soloKtvApi != null && (observableSyncPersonalKaraokeTabList = soloKtvApi.syncPersonalKaraokeTabList()) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableSyncPersonalKaraokeTabList.compose(new C945080aal());
            if (observableCompose != 0) {
                return observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 44), 11), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallback, (Function1<? super AbstractC19783912Ly, Unit>) 45), 11));
            }
            return null;
        }
        return null;
    }

    public final Disposable LIZ(long j, long j2, Function1<? super C12M5<PersonalKaraokeAnchorGetSongInfoResponse>, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        Observable<C12M5<PersonalKaraokeAnchorGetSongInfoResponse>> observableAnchorGetSongInfo;
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        SoloKtvApi soloKtvApi = (SoloKtvApi) LiveClient.get().getService(SoloKtvApi.class);
        if (soloKtvApi != null && (observableAnchorGetSongInfo = soloKtvApi.anchorGetSongInfo(j2)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableAnchorGetSongInfo.compose(new C945080aal());
            if (observableCompose != 0) {
                return observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 38), 11), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallback, (Function1<? super AbstractC19783912Ly, Unit>) 39), 11));
            }
            return null;
        }
        return null;
    }

    public final Disposable LIZIZ(long j, JumpRealTimeChorusRoomParams data, Function1<? super C12M5<C0A5V>, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        Observable<C12M5<C0A5V>> observableJumpRealTimeChorusRoom;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        SoloKtvApi soloKtvApi = (SoloKtvApi) LiveClient.get().getService(SoloKtvApi.class);
        if (soloKtvApi != null && (observableJumpRealTimeChorusRoom = soloKtvApi.jumpRealTimeChorusRoom(data.getJumpScene(), data.getJumpRooms())) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableJumpRealTimeChorusRoom.compose(new C945080aal());
            if (observableCompose != 0) {
                return observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 40), 11), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallback, (Function1<? super AbstractC19783912Ly, Unit>) 41), 11));
            }
            return null;
        }
        return null;
    }

    public final Disposable LIZJ(long j, int i, Function1<? super C12M5<GetPersonalKtvResponse>, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        Observable<C12M5<GetPersonalKtvResponse>> personalKtvData;
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        PracticesongApi practicesongApi = (PracticesongApi) LiveClient.get().getService(PracticesongApi.class);
        if (practicesongApi != null && (personalKtvData = practicesongApi.getPersonalKtvData(i)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = personalKtvData.compose(new C945080aal());
            if (observableCompose != 0) {
                return observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 42), 11), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallback, (Function1<? super AbstractC19783912Ly, Unit>) 43), 11));
            }
            return null;
        }
        return null;
    }
}
