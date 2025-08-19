package com.bytedance.android.livesdk.interactivity.enteranim.interceptor;

import X.C1604100rjh;
import X.InterfaceC1593240rSB;
import X.InterfaceC1604230rju;
import Y.AConsumerS119S0100000_32;
import android.text.TextUtils;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PrivilegeEnterPendingInterceptor implements InterfaceC1604230rju {
    public static final long LJ;
    public final InterfaceC1593240rSB LIZ;
    public final List<BaseEnterUserMessage> LIZIZ;
    public int LIZJ;
    public final CompositeDisposable LIZLLL;

    static {
        long jLongValue;
        Long value = new SettingKey<Long>() { // from class: X.04Vd
            {
                Long.valueOf(PageSessionHandleDelay.DEFAULT);
            }
        }.getValue();
        if (value != null) {
            jLongValue = value.longValue();
        } else {
            jLongValue = PageSessionHandleDelay.DEFAULT;
        }
        LJ = jLongValue;
    }

    public final void LIZIZ() {
        this.LIZLLL.clear();
        ((ArrayList) this.LIZIZ).clear();
        this.LIZJ = 1;
        Observable<Long> observableTimer = Observable.timer(LJ, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
        RxUtilKt.LIZIZ(RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 719), 333)), this.LIZLLL);
    }

    public PrivilegeEnterPendingInterceptor(InterfaceC1593240rSB controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = controller;
        this.LIZIZ = new ArrayList();
        this.LIZLLL = new CompositeDisposable();
    }

    @Override // X.InterfaceC1604230rju
    public final boolean LIZ(C1604100rjh chain, BaseEnterUserMessage baseEnterUserMessage) {
        IMemberMessage.IEffectConfigBean iEffectConfigBean;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (baseEnterUserMessage != null) {
            String currentUserIdStr = null;
            if (this.LIZJ == 1 && (iEffectConfigBean = baseEnterUserMessage.LJIIJ) != null && (iEffectConfigBean.getType() == 8 || iEffectConfigBean.getType() == 9 || iEffectConfigBean.getType() == 3)) {
                String str = baseEnterUserMessage.LIZ;
                IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                    currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
                }
                if (!TextUtils.equals(str, currentUserIdStr)) {
                    ((ArrayList) this.LIZIZ).add(baseEnterUserMessage);
                    return true;
                }
            }
        }
        return chain.LIZ(baseEnterUserMessage);
    }
}
