package X;

import X.C2359291HGy;
import X.C647360PKp;
import X.C647380PKr;
import X.C647410PKu;
import X.C941030aUE;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.browser.jsbridge.base.UrgeGiftSendResultModel;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.recharge.IRechargeServiceExternal;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.urge.UrgeApi;
import com.bytedance.android.livesdk.urge.UrgeSendGiftEventCode;
import com.bytedance.android.livesdkapi.bytecast.ILiveByteCastService;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PKp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C647360PKp extends AbstractC667640Q0p<C647370PKq, UrgeGiftSendResultModel> {
    public final InterfaceC21148917im a = ((IRechargeServiceExternal) ServiceManager.LJIIJ(IRechargeServiceExternal.class)).rechargeCenter();

    public static void LJIIIIZZ(Context context) {
        RxBus.LIZJ().LIZ(new C647380PKr(UrgeSendGiftEventCode.INSUFFICIENTFUND));
        ToastUtil.centerToast(R.string.__res_0x7f11af05);
        ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).handleSchema(context, "sslocal://wallet_coin?charge_reason=urge_update", new Bundle());
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        final int iIntValue;
        final long jLongValue;
        final String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        C647370PKq params = (C647370PKq) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Integer numLIZIZ = params.LIZIZ();
        if (numLIZIZ != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = 0;
        }
        Long lLIZJ = params.LIZJ();
        long jLongValue2 = 0;
        if (lLIZJ != null) {
            jLongValue = lLIZJ.longValue();
        } else {
            jLongValue = 0;
        }
        Number numberLIZ = params.LIZ();
        if (numberLIZ == null) {
            numberLIZ = 0L;
        }
        Long lLJ = params.LJ();
        if (lLJ != null) {
            jLongValue2 = lLJ.longValue();
        }
        final String strValueOf = String.valueOf(jLongValue2);
        final String strLIZLLL = params.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        final long jLongValue3 = numberLIZ.longValue();
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        final CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.a.sync("urge_gift_panel");
        Observable<Long> observableObserveWallet = this.a.observeWallet();
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableObserveWallet.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new Function1<Long, Unit>() { // from class: com.bytedance.android.livesdk.urge.methods.UrgeGiftSendMethod$sendGift$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                if (!this.this$0.a.isDiamondAvailable(iIntValue)) {
                    Context context2 = this.this$0.getCallContext().getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    C647360PKp.LJIIIIZZ(context2);
                    C647360PKp c647360PKp = this.this$0;
                    UrgeGiftSendResultModel urgeGiftSendResultModel = new UrgeGiftSendResultModel();
                    urgeGiftSendResultModel.LIZIZ(Boolean.TRUE);
                    urgeGiftSendResultModel.LIZ(UrgeGiftSendResultModel.Code.Success);
                    c647360PKp.finishWithResult(urgeGiftSendResultModel);
                    compositeDisposable.clear();
                } else {
                    Observable observableLJ = RxUtilKt.LJ(UrgeApi.CC.sendGift$default((UrgeApi) LiveClient.get().getService(UrgeApi.class), strValueOf, strLIZLLL, jLongValue, jLongValue3, 0, 16, null));
                    final C647360PKp c647360PKp2 = this.this$0;
                    final long j = jLongValue;
                    final int i = iIntValue;
                    final String str = currentUserIdStr;
                    final String str2 = strValueOf;
                    final CompositeDisposable compositeDisposable2 = compositeDisposable;
                    RxUtilKt.LIZIZ(observableLJ.subscribe(new AConsumerS102S0100000_15((Function1) new Function1<C941030aUE<C647410PKu>, Unit>() { // from class: com.bytedance.android.livesdk.urge.methods.UrgeGiftSendMethod$sendGift$1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(C941030aUE<C647410PKu> c941030aUE) {
                            RxBus.LIZJ().LIZ(new C647380PKr(UrgeSendGiftEventCode.SUCCESS));
                            c647360PKp2.a.setAvailableDiamonds(c941030aUE.data.LIZ());
                            long j2 = j;
                            int i2 = i;
                            String userId = str;
                            String toUserId = str2;
                            Intrinsics.checkNotNullParameter(userId, "userId");
                            Intrinsics.checkNotNullParameter(toUserId, "toUserId");
                            userId.toString();
                            toUserId.toString();
                            C2359291HGy.LIZLLL().sendLog("livesdk_update_reward_send_gift_success", MapsKt__MapsKt.mapOf(TuplesKt.to("user_id", userId), TuplesKt.to("anchor_id", toUserId), TuplesKt.to("author_id", toUserId), TuplesKt.to("gift_id", String.valueOf(j2)), TuplesKt.to("money", String.valueOf(i2))), new Object[0]);
                            HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("user_id", userId), TuplesKt.to("anchor_id", toUserId), TuplesKt.to("author_id", toUserId), TuplesKt.to("gift_id", String.valueOf(j2)), TuplesKt.to("money", String.valueOf(i2)), TuplesKt.to("gift_scene", "live_out"), TuplesKt.to("gift_source", "urge_update"), TuplesKt.to("vr_type", VrUtils.LJIIJ()), TuplesKt.to("is_vr_machine", VrUtils.LJIIJJI(null)));
                            if (ServiceManager.getService(ILiveByteCastService.class) != null) {
                                ((ILiveByteCastService) ServiceManager.LJIIJ(ILiveByteCastService.class)).LJJJZ(mapHashMapOf);
                            }
                            C2359291HGy.LIZLLL().sendLog("livesdk_send_gift", mapHashMapOf, new Object[0]);
                            C647360PKp c647360PKp3 = c647360PKp2;
                            UrgeGiftSendResultModel urgeGiftSendResultModel2 = new UrgeGiftSendResultModel();
                            urgeGiftSendResultModel2.LIZIZ(Boolean.FALSE);
                            urgeGiftSendResultModel2.LIZ(UrgeGiftSendResultModel.Code.Success);
                            c647360PKp3.finishWithResult(urgeGiftSendResultModel2);
                            compositeDisposable2.clear();
                            return Unit.INSTANCE;
                        }
                    }, 319), new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(this.this$0, compositeDisposable, 118), 319)), compositeDisposable);
                }
                return Unit.INSTANCE;
            }
        }, 319)), compositeDisposable);
    }
}
