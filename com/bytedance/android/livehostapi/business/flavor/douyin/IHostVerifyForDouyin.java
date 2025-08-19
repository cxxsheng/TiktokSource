package com.bytedance.android.livehostapi.business.flavor.douyin;

import X.InterfaceC1408930meu;
import X.InterfaceC1417500msj;
import X.InterfaceC1420710mxu;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.eventbus.LiveRealStartEvent;
import io.reactivex.Single;

/* loaded from: classes25.dex */
public interface IHostVerifyForDouyin extends IService, InterfaceC1408930meu {
    void dismissCaptcha();

    int getResultCode();

    String getReturnUrl();

    Intent getVerifyActivityIntent(Context context);

    void showCaptcha(Activity activity, int i, InterfaceC1420710mxu interfaceC1420710mxu);

    void showCaptchaV2(Activity activity, String str, InterfaceC1420710mxu interfaceC1420710mxu);

    Single<String> startTwiceVerify(Activity activity, String str);

    Single<String> startTwiceVerifyWithDialog(Activity activity, String str);

    void syncVerifyResult(LiveRealStartEvent liveRealStartEvent);

    void verifyForStartLive(Activity activity, int i, String str, Bundle bundle, InterfaceC1417500msj interfaceC1417500msj);

    void verifyForStartLive(Context context, int i, String str, Bundle bundle, InterfaceC1417500msj interfaceC1417500msj);
}
