package com.bytedance.android.livehostapi.business;

import X.InterfaceC1408930meu;
import X.InterfaceC1415490mpU;
import X.InterfaceC1416530mrA;
import X.InterfaceC1417500msj;
import X.InterfaceC1420710mxu;
import X.InterfaceC497960JXz;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.eventbus.LiveRealStartEvent;
import io.reactivex.Single;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public interface IHostVerify extends IService, IMiddlewareHostVerify, InterfaceC1408930meu, IHostVerifyForSaas {
    void dismissCaptcha();

    void doFaceLive(Context context, HashMap<String, String> map, HashMap<String, String> map2, JSONObject jSONObject, boolean z, InterfaceC1416530mrA interfaceC1416530mrA);

    int getResultCode();

    String getReturnUrl();

    Intent getVerifyActivityIntent(Context context);

    HashMap<String, String> getVerifyParams();

    void safeRegisterOnCreate(Object obj, LifecycleOwner lifecycleOwner);

    void showCaptcha(Activity activity, int i, InterfaceC1420710mxu interfaceC1420710mxu);

    void showCaptchaV2(Activity activity, String str, InterfaceC1420710mxu interfaceC1420710mxu);

    void startCertOrVerify(Activity activity, int i, Bundle bundle, InterfaceC497960JXz interfaceC497960JXz);

    Single<String> startTwiceVerify(Activity activity, String str);

    Single<String> startTwiceVerifyWithDialog(Activity activity, String str);

    void syncVerifyResult(LiveRealStartEvent liveRealStartEvent);

    void verifyForStartLive(Activity activity, int i, String str, Bundle bundle, InterfaceC1417500msj interfaceC1417500msj);

    void verifyForStartLive(Context context, int i, String str, Bundle bundle, InterfaceC1417500msj interfaceC1417500msj);

    void verifyForStartLiveFromTakePage(Activity activity, int i, String str, Bundle bundle, InterfaceC1417500msj interfaceC1417500msj, InterfaceC1415490mpU interfaceC1415490mpU);
}
