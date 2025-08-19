package com.bytedance.android.ec.sdk.helper;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.ec.base.ECBaseContext;
import com.bytedance.android.ec.host.api.info.IECHostAppInfo;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class ECAppInfoService implements IECHostAppInfo {
    public static final ECAppInfoService INSTANCE = new ECAppInfoService();
    public static final Lazy _isDouyinAndDefault$delegate = LazyKt__LazyJVMKt.lazy((ECAppInfoService$_isDouyinAndDefault$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.sdk.helper.ECAppInfoService$_isDouyinAndDefault$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zBooleanValue;
            if (ECAppInfoService.INSTANCE.isSaas()) {
                zBooleanValue = false;
            } else {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.TRUE;
                }
                zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });
    public static final Lazy _isDyLite$delegate = LazyKt__LazyJVMKt.lazy((ECAppInfoService$_isDyLite$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.sdk.helper.ECAppInfoService$_isDyLite$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            return (Boolean) callScope.getCallResult().value;
        }
    });
    public static final Lazy _isHuoshan$delegate = LazyKt__LazyJVMKt.lazy((ECAppInfoService$_isHuoshan$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.sdk.helper.ECAppInfoService$_isHuoshan$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            return (Boolean) callScope.getCallResult().value;
        }
    });
    public static final Lazy _isLegou$delegate = LazyKt__LazyJVMKt.lazy((ECAppInfoService$_isLegou$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.sdk.helper.ECAppInfoService$_isLegou$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            return (Boolean) callScope.getCallResult().value;
        }
    });

    private final IECHostAppInfo getService() {
        return ECBaseHostService.INSTANCE.getIECHostAppInfo();
    }

    public final boolean isDouyinAndDefault() {
        return get_isDouyinAndDefault();
    }

    public final boolean isDyLite() {
        return get_isDyLite();
    }

    public final boolean isHuoshan() {
        return get_isHuoshan();
    }

    public final boolean isLegou() {
        return get_isLegou();
    }

    public final boolean isSaas() {
        ECBaseContext.INSTANCE.getClass();
        return false;
    }

    private final boolean get_isDouyinAndDefault() {
        return ((Boolean) _isDouyinAndDefault$delegate.getValue()).booleanValue();
    }

    private final boolean get_isDyLite() {
        return ((Boolean) _isDyLite$delegate.getValue()).booleanValue();
    }

    private final boolean get_isHuoshan() {
        return ((Boolean) _isHuoshan$delegate.getValue()).booleanValue();
    }

    private final boolean get_isLegou() {
        return ((Boolean) _isLegou$delegate.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public boolean fontLargeScale() {
        return getService().fontLargeScale();
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public String getAppId() {
        String appId = getService().getAppId();
        if (appId == null) {
            return null;
        }
        return appId;
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public String getAppName() {
        String appName = getService().getAppName();
        if (appName == null) {
            return null;
        }
        return appName;
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public String getAppVersion() {
        return getService().getAppVersion();
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public String getAppVersionName() {
        return getService().getAppVersionName();
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public Context getApplicationContext() {
        return getService().getApplicationContext();
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public String getBussinessVersionName() {
        return getService().getBussinessVersionName();
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public String getChannel() {
        return getService().getChannel();
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public Activity getCurrentActivity() {
        return getService().getCurrentActivity();
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public Float getCurrentFontScale() {
        return getService().getCurrentFontScale();
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public String getECAppHostId() {
        return getService().getECAppHostId();
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public String getInstallId() {
        return getService().getInstallId();
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public String getServerDeviceId() {
        return getService().getServerDeviceId();
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public String getSessionID() {
        return getService().getSessionID();
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public String getSessionKey() {
        return getService().getSessionKey();
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public String getUpdateVersionCode() {
        return getService().getUpdateVersionCode();
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public boolean isDebug() {
        return getService().isDebug();
    }

    public final boolean isDebugOrLocalTest() {
        if (!isDebug() && !isLocalTest()) {
            return false;
        }
        return true;
    }

    public final boolean isDyLiteOrHuoshan() {
        if (!isDyLite() && !isHuoshan()) {
            return false;
        }
        return true;
    }

    public final boolean isFanQieChangTing() {
        return Intrinsics.areEqual(getAppId(), "3040");
    }

    public final boolean isFanQieXiaoShuo() {
        return Intrinsics.areEqual(getAppId(), "1967");
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public boolean isLocalTest() {
        return getService().isLocalTest();
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public boolean isNightMode() {
        return getService().isNightMode();
    }

    public final boolean isTobSaas() {
        if (getECAppHostId() != null) {
            return true;
        }
        return false;
    }

    public final boolean isToutiao() {
        return Intrinsics.areEqual(getAppId(), "13");
    }

    public final boolean isToutiaoLite() {
        return Intrinsics.areEqual(getAppId(), "35");
    }

    public final boolean isXiGua() {
        return Intrinsics.areEqual(getAppId(), "32");
    }

    public final boolean isAweme() {
        if (!isDouyinAndDefault() && !isDyLite() && !isHuoshan()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public void notifyRnAndH5(JSONObject jSONObject) {
        getService().notifyRnAndH5(jSONObject);
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public boolean checkPluginLoaded(String str) {
        return getService().checkPluginLoaded(str);
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public Activity getActivityByLevel(int i) {
        return getService().getActivityByLevel(i);
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public boolean isHostMainPage(Activity activity) {
        return getService().isHostMainPage(activity);
    }

    @Override // com.bytedance.android.ec.host.api.info.IECHostAppInfo
    public Activity chooseContext(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getService().chooseContext(context, z);
    }
}
