package com.bytedance.android.livehostapi.business.flavor.xt;

import X.InterfaceC1408930meu;
import X.InterfaceC1417500msj;
import X.InterfaceC497960JXz;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import io.reactivex.Single;

/* loaded from: classes25.dex */
public interface IHostVerifyForXT extends IService, InterfaceC1408930meu {
    int getResultCode();

    String getReturnUrl();

    Intent getVerifyActivityIntent(Context context);

    void startCertOrVerify(Activity activity, int i, Bundle bundle, InterfaceC497960JXz interfaceC497960JXz);

    Single<String> startTwiceVerify(Activity activity, String str);

    void verifyForStartLive(Activity activity, int i, String str, Bundle bundle, InterfaceC1417500msj interfaceC1417500msj);
}
