package X;

import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import android.os.SystemClock;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.livelink.api.multilink.api.LinkApi;
import com.bytedance.android.live.livelink.api.multilink.monitor.LinkMonitor;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.model.IApplyResult;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.LinkFinishResult;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult;
import com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS10S1100100_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C316020CKf extends AbstractC316090CKm implements InterfaceC316030CKg {
    @Override // X.InterfaceC316030CKg
    public final void LJIJJLI(C0CLM c0clm, long j, String str) {
        String str2;
        LinkMonitor.LIZ("LinkApiM", "notifyJoinRtc", null, null, null, false, 124);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        Single<AbstractC19783912Ly> singleNotifyJoinRtc = linkApi.notifyJoinRtc(j, str2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singleNotifyJoinRtc.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(c0clm, jElapsedRealtime, str, 28), 220), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(c0clm, jElapsedRealtime, 76), 220)), this.LIZ);
    }

    @Override // X.InterfaceC316030CKg
    public final void LJJIIJ(long j, Map map, C316130CKq c316130CKq) {
        LinkMonitor.LIZ("LinkApiM", "startJoinChannel", null, null, null, false, 124);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        RxUtilKt.LIZIZ(((LinkApi) LiveClient.get().getService(LinkApi.class)).joinChannel(j, map).subscribeOn(Schedulers.io()).flatMap(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(156), 23)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(c316130CKq, jElapsedRealtime, 72), 220), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(c316130CKq, jElapsedRealtime, 73), 220)), this.LIZ);
    }

    @Override // X.InterfaceC316030CKg
    public final void LJJIIZI(String str, long j, C0CL6 c0cl6) {
        String str2;
        LinkMonitor.LIZ("LinkApiM", "leaveChannel", String.valueOf(str), null, null, false, 120);
        InteractLinkFullLinkMonitor.LJIJJ(str);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        Single<C12M5<ILeaveChannelResponse>> singleLeaveChannel = linkApi.leaveChannel(j, str2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singleLeaveChannel.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(str, jElapsedRealtime, c0cl6, 26), 220), new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(str, jElapsedRealtime, c0cl6, 27), 220)), this.LIZ);
    }

    @Override // X.InterfaceC316030CKg
    public final void LJIL(long j, String str, String str2, C0C9Y c0c9y) {
        String str3 = str2;
        LinkMonitor.LIZ("LinkApiM", "kickOut", null, null, null, false, 124);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
        long j2 = KtExtFunsKt.parseLong(str);
        if (str3 == null) {
            str3 = "";
        }
        Single<AbstractC19783912Ly> singleKickOut = linkApi.kickOut(j, j2, str, str3, "anchor_stop_normal");
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singleKickOut.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(c0c9y, jElapsedRealtime, 74), 220), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(c0c9y, jElapsedRealtime, 75), 220)), this.LIZ);
    }

    @Override // X.InterfaceC316030CKg
    public final void LJJI(long j, String str, String str2, C0C9U c0c9u) {
        String str3 = str2;
        LinkMonitor.LIZ("LinkApiM", "permit", null, null, null, false, 124);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
        long j2 = KtExtFunsKt.parseLong(str);
        if (str3 == null) {
            str3 = "";
        }
        Single<C12M5<PermitResponse>> singlePermit = linkApi.permit(j, j2, str, str3);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singlePermit.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(c0c9u, jElapsedRealtime, 77), 220), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(c0c9u, jElapsedRealtime, 78), 220)), this.LIZ);
    }

    @Override // X.InterfaceC316030CKg
    public final void LJJIFFI(long j, String anchorIdStr, Map map, C316160CKt c316160CKt) {
        Intrinsics.checkNotNullParameter(anchorIdStr, "anchorIdStr");
        LinkMonitor.LIZ("LinkApiM", "startApply", null, null, null, false, 124);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Single<C12M5<IApplyResult>> singleApply = ((LinkApi) LiveClient.get().getService(LinkApi.class)).apply(j, KtExtFunsKt.parseLong(anchorIdStr), anchorIdStr, map);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singleApply.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(c316160CKt, jElapsedRealtime, 68), 220), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(c316160CKt, jElapsedRealtime, 69), 220)), this.LIZ);
    }

    @Override // X.InterfaceC316030CKg
    public final void LJJIII(long j, String str, Map map, C0CL5 c0cl5) {
        LinkMonitor.LIZ("LinkApiM", "startFinish", null, null, null, false, 124);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
        if (str == null) {
            str = "";
        }
        Single<C12M5<LinkFinishResult>> singleFinish = linkApi.finish(j, str, map);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singleFinish.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(c0cl5, jElapsedRealtime, 70), 220), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(c0cl5, jElapsedRealtime, 71), 220)), this.LIZ);
    }

    @Override // X.InterfaceC316030CKg
    public final void LJJIIZ(long j, String str, String toUserIdString, int i, int i2, Map map, C316150CKs c316150CKs) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(toUserIdString, "toUserIdString");
        LinkMonitor.LIZ("LinkApiM", "startReply", null, null, null, false, 124);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
        if (str2 == null) {
            str2 = "";
        }
        Single<C12M5<IAudienceLinkReplyResult>> singleReply = linkApi.reply(j, str2, toUserIdString, toUserIdString, i, i2, map);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singleReply.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(c316150CKs, jElapsedRealtime, 79), 220), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(c316150CKs, jElapsedRealtime, 80), 220)), this.LIZ);
    }
}
