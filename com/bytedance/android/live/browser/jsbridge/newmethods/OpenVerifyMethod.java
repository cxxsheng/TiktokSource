package com.bytedance.android.live.browser.jsbridge.newmethods;

import X.C1295704vQ;
import X.C1414110mnG;
import X.C345301Fo;
import Y.AConsumerS117S0100000_30;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenVerifyMethod extends BaseStatefulMethod<Object, Object> {
    public Disposable a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activityLIZ = C1295704vQ.LIZ(context.getContext());
        if (activityLIZ == null) {
            finishWithFailure();
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activityLIZ, ((IHostVerify) ServiceManager.LJIIJ(IHostVerify.class)).getVerifyActivityIntent(activityLIZ));
        this.a = RxBus.LIZJ().LIZIZ(C345301Fo.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(context, 761), 327));
        RxBus.LIZJ().LIZ(C1414110mnG.class);
    }
}
