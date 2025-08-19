package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.model;

import X.AbstractC19783912Ly;
import X.C0A5V;
import X.C12M5;
import X.C1637570sbg;
import X.C945080aal;
import Y.AConsumerS93S0100000_5;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.ktv.common.model.api.GetHighScoreSungSongsResponse;
import com.bytedance.android.live.ktv.common.model.api.GetOrderedSongListResponse;
import com.bytedance.android.live.ktv.common.model.api.GetSungSongListResponse;
import com.bytedance.android.live.liveinteract.banner.BannerApi;
import com.bytedance.android.live.liveinteract.banner.KtvActivityLinkResponse;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.soloktv.model.JumpRealTimeChorusRoomParams;
import com.bytedance.android.livesdk.ktvimpl.base.api.KSongAnchorApi;
import com.bytedance.android.livesdk.ktvimpl.base.api.KtvRoomApi;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class KtvModeModel {
    public static final /* synthetic */ int LIZ = 0;

    public final Disposable LJ(long j, JumpRealTimeChorusRoomParams data, Function1<? super C12M5<C0A5V>, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        return ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).jumpRealTimeChorusRoom(data.getJumpScene(), data.getJumpRooms()).retryWhen(RxUtil.rxRetryHelper(3, 1000L)).compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 72), 30), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallback, (Function1<? super AbstractC19783912Ly, Unit>) 73), 30));
    }

    public final Disposable LIZ(long j, long j2, String activityIds, Function1<? super C12M5<KtvActivityLinkResponse>, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        Intrinsics.checkNotNullParameter(activityIds, "activityIds");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        Observable<C12M5<KtvActivityLinkResponse>> activityLinks = ((BannerApi) LiveClient.get().getService(BannerApi.class)).getActivityLinks(j2, activityIds, "ktv_banner");
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return activityLinks.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 64), 30), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallback, (Function1<? super AbstractC19783912Ly, Unit>) 65), 30));
    }

    public final Disposable LIZIZ(long j, long j2, String toUserId, Function1 successCallback, Function1 failCallback) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        Observable<C12M5<GetHighScoreSungSongsResponse>> highScoreSongList = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).getHighScoreSongList(KtExtFunsKt.parseLong(toUserId), toUserId, 0, j2, 0L, 10L);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return highScoreSongList.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 66), 30), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallback, (Function1<? super AbstractC19783912Ly, Unit>) 67), 30));
    }

    public final Disposable LIZJ(long j, long j2, long j3, Function1<? super C12M5<GetOrderedSongListResponse>, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        return ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).getOrderSongList(j2, j3).retryWhen(RxUtil.rxRetryHelper(3, 1000L)).compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 68), 30), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallback, (Function1<? super AbstractC19783912Ly, Unit>) 69), 30));
    }

    public final Disposable LIZLLL(long j, long j2, String str, Function1<? super C12M5<GetSungSongListResponse>, Unit> successCallback, Function1<? super Throwable, Unit> failCallback) {
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        Observable<C12M5<GetSungSongListResponse>> sungSongList = ((KSongAnchorApi) LiveClient.get().getService(KSongAnchorApi.class)).getSungSongList(j2, str);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return sungSongList.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) successCallback, (Function1<? super AbstractC19783912Ly, Unit>) 70), 30), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(j, (long) failCallback, (Function1<? super AbstractC19783912Ly, Unit>) 71), 30));
    }
}
