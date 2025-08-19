package com.byted.cast.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.bean.DeviceInfo;
import com.byted.cast.common.bean.SinkDeviceInfo;
import com.byted.cast.common.bean.SourceDeviceInfo;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.utils.FIFOMap;
import com.byted.cast.common.utils.GsonUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes43.dex */
public class DeviceInfoManager {
    public static volatile DeviceInfoManager sInstance;
    public DeviceInfo localDeviceInfo;
    public final ContextManager.CastContext mCastContext;
    public final FIFOMap<String, SourceDeviceInfo> sourceDeviceInfoMap = new FIFOMap<>(5);
    public SinkDeviceInfo tempSinkDeviceInfo;

    public static String com_byted_cast_common_DeviceInfoManager_224516692_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(224516692);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = packageInfo.packageName;
        heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
        return str;
    }

    public void resetSinkDeviceInfo() {
        this.tempSinkDeviceInfo = null;
    }

    public SinkDeviceInfo getSinkDeviceInfo() {
        return this.tempSinkDeviceInfo;
    }

    public static DeviceInfoManager getInstance() {
        if (sInstance == null) {
            synchronized (DeviceInfoManager.class) {
                if (sInstance == null) {
                    sInstance = new DeviceInfoManager(null);
                }
            }
        }
        return sInstance;
    }

    public DeviceInfo getLocalDeviceInfo() {
        DeviceInfo deviceInfo = this.localDeviceInfo;
        if (deviceInfo != null && (deviceInfo instanceof SourceDeviceInfo)) {
            TeaEventTrack teaEventTrack = ContextManager.getTeaEventTrack(this.mCastContext);
            DeviceInfo deviceInfo2 = this.localDeviceInfo;
            ((SourceDeviceInfo) deviceInfo2).browseId = teaEventTrack.browseId;
            deviceInfo2.connectId = teaEventTrack.connectId;
        }
        return this.localDeviceInfo;
    }

    public List<SourceDeviceInfo> getSourceDeviceInfo() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, SourceDeviceInfo>> it = this.sourceDeviceInfoMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        return arrayList;
    }

    public DeviceInfoManager(ContextManager.CastContext castContext) {
        this.mCastContext = castContext;
    }

    public static DeviceInfoManager createInstance(ContextManager.CastContext castContext) {
        if (castContext == null) {
            return getInstance();
        }
        return new DeviceInfoManager(castContext);
    }

    public boolean isSinkDeviceInfoExist(ServiceInfo serviceInfo) {
        if (serviceInfo != null && this.tempSinkDeviceInfo != null) {
            return true;
        }
        return false;
    }

    public void saveSinkDeviceInfo(SinkDeviceInfo sinkDeviceInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sinkDeviceInfo:");
        sb.append(sinkDeviceInfo);
        Logger.i("DeviceInfoManager", StringBuilderCache.release(sb));
        if (sinkDeviceInfo == null) {
            Logger.e("DeviceInfoManager", "sinkDeviceInfo is null");
            return;
        }
        this.tempSinkDeviceInfo = sinkDeviceInfo;
        TeaEventTrack teaEventTrack = ContextManager.getTeaEventTrack(this.mCastContext);
        TeaEventTrack.DeviceTrackInfo deviceTrackInfo = new TeaEventTrack.DeviceTrackInfo();
        deviceTrackInfo.did = sinkDeviceInfo.deviceId;
        deviceTrackInfo.userId = sinkDeviceInfo.userId;
        deviceTrackInfo.os = sinkDeviceInfo.platform;
        deviceTrackInfo.deviceModel = sinkDeviceInfo.deviceModel;
        deviceTrackInfo.deviceBrand = sinkDeviceInfo.deviceBrand;
        deviceTrackInfo.deviceName = sinkDeviceInfo.name;
        teaEventTrack.setDeviceTrackInfo(deviceTrackInfo);
    }

    public void saveLocalSourceDeviceInfo(Context context, SourceDeviceInfo sourceDeviceInfo) {
        fillSystemInfo(context, sourceDeviceInfo);
        this.localDeviceInfo = sourceDeviceInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("localDeviceInfo:");
        sb.append(this.localDeviceInfo);
        Logger.i("DeviceInfoManager", StringBuilderCache.release(sb));
    }

    public void fillSystemInfo(Context context, DeviceInfo deviceInfo) {
        if (deviceInfo != null) {
            deviceInfo.platform = "android";
            deviceInfo.osVersion = Build.VERSION.RELEASE;
            deviceInfo.deviceModel = Build.MODEL;
            deviceInfo.deviceBrand = Build.BRAND;
            deviceInfo.supportGetDeviceInfo = true;
            try {
                deviceInfo.appName = (String) context.getPackageManager().getApplicationLabel(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 0));
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0);
                deviceInfo.appVersion = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName;
                deviceInfo.packageName = com_byted_cast_common_DeviceInfoManager_224516692_android_content_pm_PackageInfo_packageName(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void saveLocalSinkDeviceInfo(Context context, SinkDeviceInfo sinkDeviceInfo) {
        fillSystemInfo(context, sinkDeviceInfo);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            sinkDeviceInfo.width = displayMetrics.widthPixels;
            sinkDeviceInfo.height = displayMetrics.heightPixels;
            sinkDeviceInfo.fps = (int) windowManager.getDefaultDisplay().getRefreshRate();
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDefaultDisplay error:");
            sb.append(e.getMessage());
            Logger.e("DeviceInfoManager", StringBuilderCache.release(sb));
        }
        sinkDeviceInfo.ping = 1;
        sinkDeviceInfo.googleSinkInfo = "Sink Application";
        this.localDeviceInfo = sinkDeviceInfo;
        Logger.i("DeviceInfoManager", "localDeviceInfo:" + this.localDeviceInfo);
    }

    public void saveSourceDeviceInfo(String str, SourceDeviceInfo sourceDeviceInfo) {
        if (sourceDeviceInfo == null) {
            return;
        }
        this.sourceDeviceInfoMap.put(str, sourceDeviceInfo);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, SourceDeviceInfo> entry : this.sourceDeviceInfoMap.entrySet()) {
            TeaEventTrack.DeviceTrackInfo deviceTrackInfo = new TeaEventTrack.DeviceTrackInfo();
            deviceTrackInfo.did = entry.getValue().deviceId;
            deviceTrackInfo.userId = entry.getValue().userId;
            deviceTrackInfo.os = entry.getValue().platform;
            deviceTrackInfo.deviceModel = entry.getValue().deviceModel;
            deviceTrackInfo.deviceBrand = entry.getValue().deviceBrand;
            deviceTrackInfo.deviceName = entry.getValue().name;
            arrayList.add(deviceTrackInfo);
        }
        ContextManager.getTeaEventTrack(this.mCastContext).setSourceDeviceTrackInfoListStr(GsonUtils.toJsonIgnoreException(arrayList));
    }
}
