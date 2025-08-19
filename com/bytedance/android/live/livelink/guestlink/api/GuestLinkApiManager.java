package com.bytedance.android.live.livelink.guestlink.api;

import X.AbstractC19783912Ly;
import X.AbstractC299700Bi9;
import X.C12M5;
import X.C1637570sbg;
import X.C2520809nX;
import X.C2521009nZ;
import X.C299530Bhs;
import X.C299580Bhx;
import X.C299600Bhz;
import X.C945080aal;
import X.InterfaceC299640Bi3;
import X.InterfaceC299670Bi6;
import Y.AConsumerS94S0100000_6;
import android.os.SystemClock;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.livelink.api.guestlink.api.GuestLinkApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.multilink.base.model.guestlink.IGuestLinkEnterChannelResponse;
import com.bytedance.android.livesdk.multilink.base.model.guestlink.IGuestLinkJoinLinkedChannelResponse;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Single;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS10S1100100_6;
import kotlin.jvm.internal.ALambdaS14S0000100_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS5S0100200_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class GuestLinkApiManager extends AbstractC299700Bi9 implements InterfaceC299640Bi3 {
    @Override // X.InterfaceC299640Bi3
    public final void LJJIJIIJI(long j, long j2, long j3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leaveChannel, roomId: ");
        sb.append(j);
        sb.append(", channelId: ");
        sb.append(j2);
        sb.append(", isBackground: ");
        sb.append(j3);
        ALogger.i("GuestLinkApiManager", StringBuilderCache.release(sb));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Single<AbstractC19783912Ly> singleGuestLinkSendSignal = ((GuestLinkApi) LiveClient.get().getService(GuestLinkApi.class)).guestLinkSendSignal(j2, Long.valueOf(j3), j);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singleGuestLinkSendSignal.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS14S0000100_6(jElapsedRealtime, 15), 218), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(155), 218)), this.LIZ);
    }

    @Override // X.InterfaceC299640Bi3
    public final void LJJ(long j, long j2, String source, InterfaceC299670Bi6 interfaceC299670Bi6) {
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leaveChannel, roomId: ");
        sb.append(j);
        sb.append(", channelId: ");
        sb.append(j2);
        sb.append(", source: ");
        sb.append(source);
        ALogger.i("GuestLinkApiManager", StringBuilderCache.release(sb));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Single<C12M5<C2521009nZ>> singleLeaveChannel = ((GuestLinkApi) LiveClient.get().getService(GuestLinkApi.class)).leaveChannel(j, j2, source);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singleLeaveChannel.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jElapsedRealtime, interfaceC299670Bi6, 65), 218), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(interfaceC299670Bi6, jElapsedRealtime, 66), 218)), this.LIZ);
    }

    @Override // X.InterfaceC299640Bi3
    public final void LJJIIZI(long j, long j2, int i, C299600Bhz c299600Bhz) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("joinChannel, roomId: ");
        sb.append(j);
        sb.append(", channelId: ");
        sb.append(j2);
        ALogger.i("GuestLinkApiManager", StringBuilderCache.release(sb));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Single<C12M5<IGuestLinkJoinLinkedChannelResponse>> singleJoinChannel = ((GuestLinkApi) LiveClient.get().getService(GuestLinkApi.class)).joinChannel(j, j2, i);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singleJoinChannel.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jElapsedRealtime, c299600Bhz, 63), 218), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(c299600Bhz, jElapsedRealtime, 64), 218)), this.LIZ);
    }

    @Override // X.InterfaceC299640Bi3
    public final void LJIJI(long j, long j2, long j3, long j4, C299530Bhs c299530Bhs) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterChannel, roomId: ");
        sb.append(j);
        sb.append(", curChannelId: ");
        sb.append(j2);
        sb.append(", toChannelId: ");
        sb.append(j3);
        sb.append(", enterType: ");
        sb.append(j4);
        ALogger.i("GuestLinkApiManager", StringBuilderCache.release(sb));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Single<C12M5<IGuestLinkEnterChannelResponse>> singleEnterChannel = ((GuestLinkApi) LiveClient.get().getService(GuestLinkApi.class)).enterChannel(j, j2, j3, j4);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singleEnterChannel.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS5S0100200_6(jElapsedRealtime, c299530Bhs, j4, 2), 218), new AConsumerS94S0100000_6((Function1) new ALambdaS5S0100200_6(c299530Bhs, jElapsedRealtime, j4, 3), 218)), this.LIZ);
    }

    @Override // X.InterfaceC299640Bi3
    public final void LJJIFFI(long j, long j2, String source, String requestSource, C299580Bhx c299580Bhx) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishChannel, roomId: ");
        sb.append(j);
        sb.append(", channelId: ");
        sb.append(j2);
        sb.append(", source: ");
        sb.append(source);
        sb.append(", requestSource: ");
        sb.append(requestSource);
        ALogger.i("GuestLinkApiManager", StringBuilderCache.release(sb));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Single<C12M5<C2520809nX>> singleFinishChannel = ((GuestLinkApi) LiveClient.get().getService(GuestLinkApi.class)).finishChannel(j, j2, requestSource);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singleFinishChannel.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(jElapsedRealtime, c299580Bhx, requestSource, 25), 218), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(c299580Bhx, jElapsedRealtime, 62), 218)), this.LIZ);
    }
}
