package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer;

import X.AbstractC1452790nne;
import X.C04YG;
import X.C08UQ;
import X.C1452940nnt;
import X.C1456350ntO;
import X.C1457080nuZ;
import X.C1621630sBy;
import X.C21049917Iw;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import X.InterfaceC21052417Jv;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S2101200_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LinkMicMessageObserver extends AbstractC1452790nne implements InterfaceC21052417Jv {
    public C21049917Iw b;
    public int c;

    @Override // X.InterfaceC21052417Jv
    public final void onClear() {
    }

    @Override // X.InterfaceC21052417Jv
    public final void LJIIJJI() {
        FloatWindowDebugLog.LIZIZ("LinkMicMessageReceiver", "onInvitedCancel");
        C1452940nnt.LIZIZ(MessageSource.VOICE_LINK);
    }

    @Override // X.AbstractC1452790nne
    public final void LIZ() {
        this.a.clear();
        ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).setOnInvitedListener(null);
    }

    @Override // X.AbstractC1452790nne
    public final void LIZJ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDm1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDm12;
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtDm12 = roomContextLIZLLL.dm1()) != null && interfaceC1162204ZtDm12.getValue().booleanValue()) {
            ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).setOnInvitedListener(this);
            return;
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 == null || (interfaceC1162204ZtDm1 = roomContextLIZLLL2.dm1()) == null || (observableOnValueChanged = interfaceC1162204ZtDm1.onValueChanged()) == null || (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 35), 33))) == null) {
            return;
        }
        RxUtilKt.LIZIZ(disposableSubscribe, this.a);
    }

    public LinkMicMessageObserver(C1457080nuZ dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.c = -1;
    }

    @Override // X.InterfaceC21052417Jv
    public final void LJIIIIZZ(long j, int i, String inviteUserId) {
        Intrinsics.checkNotNullParameter(inviteUserId, "inviteUserId");
        FloatWindowDebugLog.LIZIZ("LinkMicMessageReceiver", "onAskDone");
        if (i != 1) {
            if (i != 2) {
                if (i != 5) {
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1197ef);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    ToastUtil.centerToastBySdk(strLJJIII, 1);
                } else {
                    String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1197ee);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                    ToastUtil.centerToastBySdk(strLJJIII2, 1);
                }
            } else {
                String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f1197ee);
                Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
                ToastUtil.centerToastBySdk(strLJJIII3, 1);
            }
        } else {
            String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f1197eb);
            Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
            ToastUtil.centerToastBySdk(strLJJIII4, 1);
        }
        C1452940nnt.LIZIZ(MessageSource.VOICE_LINK);
    }

    @Override // X.InterfaceC21052417Jv
    public final void LJ(String inviteUserId, String str, long j, long j2, int i) {
        Intrinsics.checkNotNullParameter(inviteUserId, "inviteUserId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTimeDownUpdate ");
        sb.append(i);
        FloatWindowDebugLog.LIZIZ("LinkMicMessageReceiver", StringBuilderCache.release(sb));
        if (i == 0) {
            ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).reply("entrance_game_floating_window", this.c, 14, true, j, j2, 5, inviteUserId, str, this.b);
        }
    }

    @Override // X.InterfaceC21052417Jv
    public final void LIZLLL(boolean z, int i, long j, long j2, int i2, String inviteUserId, String str, C21049917Iw c21049917Iw) {
        Intrinsics.checkNotNullParameter(inviteUserId, "inviteUserId");
        FloatWindowDebugLog.LIZIZ("LinkMicMessageReceiver", "onInvited");
        if (z) {
            this.c = i2;
            this.b = c21049917Iw;
        }
        if (c21049917Iw != null) {
            FloatWindowDebugLog.LIZIZ("LinkMicMessageReceiver", "showVoiceLinkMessage");
            String callUserId = String.valueOf(inviteUserId);
            Intrinsics.checkNotNullParameter(callUserId, "callUserId");
            Map<String, String> mapLJ = C1456350ntO.LJ();
            mapLJ.put("call_user_id", callUserId);
            C2359291HGy.LIZLLL().sendLog("livesdk_interact_call_info_show", mapLJ, new Object[0]);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showVoiceLinkMessage:");
            sb.append(mapLJ);
            FloatWindowDebugLog.LIZIZ("FloatWindowTeaLog", StringBuilderCache.release(sb));
            MessageSource messageSource = MessageSource.VOICE_LINK;
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1197f0);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            C1452940nnt.LIZJ(new C08UQ(messageSource, c21049917Iw, strLJJIII, new ALambdaS0S2101200_30(inviteUserId, i2, j, j2, str, c21049917Iw, 0), new ALambdaS0S2101200_30(inviteUserId, i2, j, j2, str, c21049917Iw, 1)));
        }
    }
}
