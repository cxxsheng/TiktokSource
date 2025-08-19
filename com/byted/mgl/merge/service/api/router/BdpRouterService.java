package com.byted.mgl.merge.service.api.router;

import android.app.Activity;
import android.content.Context;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpGetAddressCallback;
import com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpOpenMarketCallback;
import com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpScanCodeCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public interface BdpRouterService extends IBdpService {
    void jumpToWebView(Context context, String str, String str2, boolean z);

    void openChooseAddress(Activity activity, BdpGetAddressCallback bdpGetAddressCallback);

    void openChooseAddress(Activity activity, String str, BdpGetAddressCallback bdpGetAddressCallback);

    boolean openCustomerService(Context context, String str);

    void openMarket(Context context, String str, BdpOpenMarketCallback bdpOpenMarketCallback);

    boolean openProfile(Activity activity, String str, String str2, String str3);

    void openScanCode(Activity activity, BdpScanCodeCallback bdpScanCodeCallback);

    void openSchema(Activity activity, String str, String str2, String str3, String str4, Function2<Boolean, String, Unit> function2);

    void openSchema(Context context, String str, Function2<Boolean, String, Unit> function2);

    boolean openVideoView(Activity activity, String str);

    boolean openWebBrowser(Context context, String str, boolean z);

    boolean supportCustomerService();
}
