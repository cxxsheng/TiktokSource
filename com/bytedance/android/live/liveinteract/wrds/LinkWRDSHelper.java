package com.bytedance.android.live.liveinteract.wrds;

import X.C0C62;
import X.C0PZH;
import X.C0Q6W;
import X.C12M5;
import X.C1579260r5d;
import X.C309360Bxj;
import X.InterfaceC1702406ep;
import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.liveinteract.IMultiCommonService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse;
import com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge;
import com.bytedance.android.livesdk.link.model.bridge.IUnSilenceResponseBridge;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS23S0200100_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LinkWRDSHelper {
    public static final Set<Integer> LIZ = SetsKt__SetsKt.setOf((Object[]) new Integer[]{6, 7, 11, 12, 33, 41});
    public static final Set<Integer> LIZIZ;

    @JvmStatic
    public static final long LIZJ() {
        return ((Number) C0Q6W.l4.getValue(null, C0Q6W.LIZ[502])).longValue();
    }

    public static boolean LIZ() {
        if (!((IMultiCommonService) ServiceManager.LJIIJ(IMultiCommonService.class)).checkCommonSetting(LIZIZ) || !((Boolean) C0Q6W.j4.getValue(null, C0Q6W.LIZ[500])).booleanValue()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final C0PZH LIZIZ() {
        WRDSManager value;
        C0PZH value2;
        C0C62 c0c62LJFF = C309360Bxj.LJFF();
        C0PZH c0pzh = null;
        if (c0c62LJFF == null) {
            return null;
        }
        InterfaceC1702406ep<C0PZH> interfaceC1702406epLJIILL = c0c62LJFF.LJIILL();
        if (interfaceC1702406epLJIILL == null || (value2 = interfaceC1702406epLJIILL.getValue()) == null) {
            InterfaceC1702406ep<WRDSManager> interfaceC1702406epGa = C309360Bxj.LJIIJ().Ga();
            if (interfaceC1702406epGa != null && (value = interfaceC1702406epGa.getValue()) != null) {
                c0pzh = (C0PZH) C1579260r5d.LIZ(value, AFLambdaS302S0000000_6.get$arr$(BalanceExecutionNormalLow.ID));
            }
            InterfaceC1702406ep<C0PZH> interfaceC1702406epLJIILL2 = c0c62LJFF.LJIILL();
            if (interfaceC1702406epLJIILL2 != null) {
                interfaceC1702406epLJIILL2.LIZLLL(c0pzh);
            }
            return c0pzh;
        }
        return value2;
    }

    static {
        Set<Integer> of;
        if (((Boolean) C0Q6W.i4.getValue(null, C0Q6W.LIZ[499])).booleanValue()) {
            of = SetsKt__SetsKt.setOf((Object[]) new Integer[]{8, 12, 5, 9, 16});
        } else {
            of = SetsKt__SetsKt.setOf((Object[]) new Integer[]{8, 12, 5, 9});
        }
        LIZIZ = of;
    }

    public static Single LIZLLL(final C12M5 response) {
        final C0PZH c0pzhLIZIZ = LIZIZ();
        Intrinsics.checkNotNullParameter(response, "response");
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.live.liveinteract.wrds.LinkWRDSHelper$getWrdsObservableForSilence$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<C12M5<ISilenceResponseBridge>> singleEmitter) {
                Intrinsics.checkNotNullParameter(singleEmitter, "singleEmitter");
                if (LinkWRDSHelper.LIZ() && c0pzhLIZIZ != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    c0pzhLIZIZ.al1().LIZLLL(response.LIZJ.getVersion(), LinkWRDSHelper.LIZJ()).take(1L).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(jCurrentTimeMillis, (long) response, (C12M5<IJoinChannelResultBridge>) singleEmitter, (SingleEmitter<C12M5<IJoinChannelResultBridge>>) 25), 217), new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(jCurrentTimeMillis, (long) response, (C12M5<IJoinChannelResultBridge>) singleEmitter, (SingleEmitter<C12M5<IJoinChannelResultBridge>>) 26), 217));
                } else {
                    singleEmitter.onSuccess(response);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    public static Single LJFF(final C12M5 response) {
        final C0PZH c0pzhLIZIZ = LIZIZ();
        Intrinsics.checkNotNullParameter(response, "response");
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.live.liveinteract.wrds.LinkWRDSHelper$getWrdsObservableForUnSilence$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<C12M5<IUnSilenceResponseBridge>> singleEmitter) {
                Intrinsics.checkNotNullParameter(singleEmitter, "singleEmitter");
                if (LinkWRDSHelper.LIZ() && c0pzhLIZIZ != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    c0pzhLIZIZ.al1().LIZLLL(response.LIZJ.getVersion(), LinkWRDSHelper.LIZJ()).take(1L).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(jCurrentTimeMillis, (long) response, (C12M5<IJoinChannelResultBridge>) singleEmitter, (SingleEmitter<C12M5<IJoinChannelResultBridge>>) 29), 217), new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(jCurrentTimeMillis, (long) response, (C12M5<IJoinChannelResultBridge>) singleEmitter, (SingleEmitter<C12M5<IJoinChannelResultBridge>>) 30), 217));
                } else {
                    singleEmitter.onSuccess(response);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    @JvmStatic
    public static final Single<C12M5<ISwitchSceneResponse>> LJ(final C12M5<ISwitchSceneResponse> response, final C0PZH c0pzh) {
        Intrinsics.checkNotNullParameter(response, "response");
        Single<C12M5<ISwitchSceneResponse>> singleCreate = Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.live.liveinteract.wrds.LinkWRDSHelper$getWrdsObservableForSwitchScene$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<C12M5<ISwitchSceneResponse>> singleEmitter) {
                Intrinsics.checkNotNullParameter(singleEmitter, "singleEmitter");
                if (LinkWRDSHelper.LIZ() && c0pzh != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    c0pzh.al1().LIZLLL(response.LIZJ.getVersion(), LinkWRDSHelper.LIZJ()).take(1L).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(jCurrentTimeMillis, (long) response, (C12M5<IJoinChannelResultBridge>) singleEmitter, (SingleEmitter<C12M5<IJoinChannelResultBridge>>) 27), 217), new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(jCurrentTimeMillis, (long) response, (C12M5<IJoinChannelResultBridge>) singleEmitter, (SingleEmitter<C12M5<IJoinChannelResultBridge>>) 28), 217));
                } else {
                    singleEmitter.onSuccess(response);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }
}
