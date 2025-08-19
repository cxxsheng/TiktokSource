package com.bytedance.android.live.network.impl.interceptor;

import X.C1430760nE7;
import X.C1456850nuC;
import X.C1456860nuD;
import X.C1621630sBy;
import X.C929680aBv;
import X.InterfaceC1415590mpe;
import X.InterfaceC19783512Lu;
import X.InterfaceC307870BvK;
import Y.ACListenerS65S0101000_30;
import Y.ACListenerS8S0401000_30;
import Y.AConsumerS117S0100000_30;
import android.app.Activity;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.recharge.model.RechargeVerifyTraceStep;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes25.dex */
public final class LiveRechargeInterceptor implements InterfaceC307870BvK {
    public static final LiveRechargeInterceptor LIZ = new LiveRechargeInterceptor();
    public static RoomCenterDialog LIZIZ;

    @Override // X.InterfaceC307870BvK
    public final void LIZ(String str, ExtraResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC307870BvK
    public final boolean LIZJ(int i, InterfaceC19783512Lu response, RequestError requestError) {
        Intrinsics.checkNotNullParameter(response, "response");
        return LIZLLL(i, requestError, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZLLL(final int i, RequestError requestError, final InterfaceC1415590mpe interfaceC1415590mpe) {
        String str;
        switch (i) {
            case 4005177:
            case 4005178:
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = "";
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = "";
                if (i == 4005178) {
                    objectRef.element = "coin_exchange_two_element";
                    objectRef2.element = "verify_two_element";
                } else {
                    objectRef.element = "coin_exchange_face";
                    objectRef2.element = "webcast_risk_auth";
                }
                final Activity currentActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getCurrentActivity();
                if (currentActivity != null) {
                    if (requestError != null) {
                        requestError.setBlockNotice(true);
                    }
                    RoomCenterDialog roomCenterDialog = LIZIZ;
                    if (roomCenterDialog == null || !roomCenterDialog.isShowing()) {
                        RechargeVerifyTraceStep rechargeVerifyTraceStep = RechargeVerifyTraceStep.STEP_RECHARGE_COMMON_VERIFY_START;
                        String str2 = (String) objectRef.element;
                        String str3 = (String) objectRef2.element;
                        if (requestError != null) {
                            str = requestError.url;
                        } else {
                            str = null;
                        }
                        C929680aBv.LIZ(rechargeVerifyTraceStep, i, str2, str3, str, MapsKt__MapsKt.emptyMap());
                        Observable.just(0).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new Function1<Integer, Unit>() { // from class: com.bytedance.android.live.network.impl.interceptor.LiveRechargeInterceptor$handleExchangeIntercept$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11967e);
                                C1456850nuC c1456850nuC = new C1456850nuC(currentActivity, 2);
                                String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b35a);
                                C1456860nuD c1456860nuD = c1456850nuC.LIZ;
                                c1456860nuD.LJFF = strLJJIII2;
                                c1456860nuD.LJI = strLJJIII;
                                c1456860nuD.LJII = 17;
                                c1456850nuC.LIZLLL(C1621630sBy.LJJIII(R.string.__res_0x7f11921e), new ACListenerS65S0101000_30(i, interfaceC1415590mpe, 0));
                                String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11a77b);
                                Activity activity = currentActivity;
                                c1456850nuC.LJFF(strLJJIII3, new ACListenerS8S0401000_30(objectRef, i, objectRef2, activity, interfaceC1415590mpe, 0));
                                C1456860nuD c1456860nuD2 = c1456850nuC.LIZ;
                                c1456860nuD2.LJIJI = false;
                                c1456860nuD2.LJIJJ = false;
                                LiveRechargeInterceptor.LIZIZ = c1456850nuC.LJIIIZ();
                                return Unit.INSTANCE;
                            }
                        }, 377), new AConsumerS117S0100000_30((Function1) AFLambdaS356S0000000_4.get$arr$(71), 377));
                        break;
                    }
                }
                break;
        }
        return false;
    }

    @Override // X.InterfaceC307870BvK
    public final boolean LIZIZ(String str, int i, C1430760nE7<?, ?> response, String requestPage, RequestError requestError) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        return LIZLLL(i, requestError, null);
    }
}
