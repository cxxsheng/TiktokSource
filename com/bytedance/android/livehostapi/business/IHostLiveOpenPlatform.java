package com.bytedance.android.livehostapi.business;

import X.InterfaceC1460000nzH;
import X.InterfaceC2350331Gse;
import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.business.depend.openplatform.dux.DuxPopupNoticeConfig;
import com.bytedance.android.livehostapi.business.depend.openplatform.dux.ILiveDuxPopupNotice;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public interface IHostLiveOpenPlatform extends IService {
    void dispatchHostEvent(String str, String str2, JSONObject jSONObject);

    void dispatchMiniGameEvent(String str, JSONObject jSONObject);

    void dispatchStaticCommand(String str, String str2, Bundle bundle);

    Typeface getDuxFontSync(Context context);

    void openMiniApp(String str, InterfaceC2350331Gse interfaceC2350331Gse);

    void openMiniGame(String str, InterfaceC2350331Gse interfaceC2350331Gse);

    void preloadMiniApp(String str);

    void preloadMiniGame(String str);

    void registerLiveMethod(String str, InterfaceC1460000nzH interfaceC1460000nzH);

    ILiveDuxPopupNotice showDuxPopupNotice(Activity activity, DuxPopupNoticeConfig duxPopupNoticeConfig);

    void unregisterLiveMethod(String str);
}
