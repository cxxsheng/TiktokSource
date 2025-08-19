package com.bytedance.android.livehostapi.foundation;

import X.C19RC;
import X.C933930aIm;
import X.InterfaceC462501kK;
import android.content.Context;
import android.util.Pair;
import com.bytedance.android.live.base.abtest.ClientABTestKey;
import com.bytedance.android.livehostapi.foundation.depend.HostLargeFontParam;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.effectmanager.EffectManager;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes25.dex */
public interface IHostContext extends IMiddleWareHostContext, IHostContextForSaas {
    /* synthetic */ int appIcon();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* synthetic */ int appId();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* synthetic */ String appName();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* synthetic */ Context context();

    /* synthetic */ Locale currentLocale();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* bridge */ /* synthetic */ String ecHostAppId();

    void formatEnterDetail(Context context, HashMap<String, String> map);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* synthetic */ String getChannel();

    /* synthetic */ <T> T getClientABTestValue(ClientABTestKey<T> clientABTestKey, boolean z);

    C933930aIm getCurrentLocation();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* synthetic */ String getDevicePlatform();

    /* synthetic */ EffectManager getEffectManager();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* bridge */ /* synthetic */ Map getFEParamExtra();

    /* synthetic */ Pair<String, String> getFreeFlowModel();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* synthetic */ <T> T getHostABValue(String str, String str2, T t2, T t3);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    C19RC getHostBoeParams();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    HostLargeFontParam getHostLargeFontModeParams();

    /* synthetic */ String getInstallId();

    C933930aIm getNearByLocation();

    String getNearbyCityCode();

    /* synthetic */ String getPackageName();

    Interceptor getSandboxInterceptor();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* synthetic */ String getServerDeviceId();

    /* synthetic */ <T> T getSetting(String str, T t2);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* bridge */ /* synthetic */ Map getSettings(List list);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* synthetic */ int getTopSpaceHeight();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* bridge */ /* synthetic */ Object getUgSettingsByKey(int i, String str);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* synthetic */ void getUgSettingsByKey(int i, List<String> list, InterfaceC462501kK interfaceC462501kK);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* synthetic */ int getUpdateVersionCode();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* synthetic */ String getVersionCode();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* synthetic */ String getVersionName();

    /* synthetic */ String getXTTToken();

    boolean hasSandboxRecord();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* bridge */ /* synthetic */ int hostAppId();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* bridge */ /* synthetic */ void initHostJsbRegister();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* bridge */ /* synthetic */ Boolean isDarkMode();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* synthetic */ boolean isLocalTest();

    boolean isMpInSandboxMode(String str);

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* synthetic */ boolean isNeedProtectUnderage();

    boolean isOpSandboxDevMode();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* synthetic */ boolean isOscarRun(Context context);

    boolean isPpe();

    /* synthetic */ boolean isStrictMode();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* synthetic */ boolean isTransparentStatusBar();

    @Override // com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext
    /* synthetic */ int liveId();

    Observable<C933930aIm> locationChangedForHS();

    /* synthetic */ void refreshClientABTestValues();

    void refreshLocationForHS(Context context);

    void refreshLocationForHS(Context context, boolean z, boolean z2);

    boolean userFirstLaunch();
}
