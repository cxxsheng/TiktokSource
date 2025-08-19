package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.base.Reflect;
import com.ttnet.org.chromium.net.TTAppInfoProvider;
import com.xiaomi.mipush.sdk.Constants;
import java.net.CookieHandler;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.chromium.CronetAppProviderManager;
import org.chromium.CronetDependManager;

/* renamed from: X.1Hw1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2377901Hw1 extends TTAppInfoProvider {
    public static C2377901Hw1 LIZIZ;
    public TTAppInfoProvider.AppInfo LIZ;

    @Override // com.ttnet.org.chromium.net.TTAppInfoProvider
    public final TTAppInfoProvider.AppInfo getAppInfo() {
        String str;
        String str2;
        Map mapEmptyMap;
        Map map;
        Map map2;
        Object obj;
        Object obj2;
        try {
            synchronized (C2377901Hw1.class) {
                if (this.LIZ == null) {
                    this.LIZ = new TTAppInfoProvider.AppInfo();
                }
            }
            this.LIZ.setAppId(CronetAppProviderManager.inst().LIZ("getAppId"));
            this.LIZ.setAppName(CronetAppProviderManager.inst().LIZ("getAppName"));
            this.LIZ.setSdkAppID(CronetAppProviderManager.inst().LIZ("getSdkAppId"));
            this.LIZ.setSdkVersion(CronetAppProviderManager.inst().LIZ("getSdkVersion"));
            this.LIZ.setChannel(CronetAppProviderManager.inst().LIZ("getChannel"));
            this.LIZ.setDeviceId(CronetAppProviderManager.inst().LIZ("getDeviceId"));
            TTAppInfoProvider.AppInfo appInfo = this.LIZ;
            CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
            cronetAppProviderManagerInst.getClass();
            List<String> list = null;
            try {
                Object obj3 = cronetAppProviderManagerInst.LIZ;
                if (obj3 == null) {
                    str = null;
                } else {
                    str = (String) Reflect.on(obj3).call("getIsDropFirstTnc").get();
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                str = "";
            }
            appInfo.setIsDropFirstTnc(str);
            this.LIZ.setAbi(CronetAppProviderManager.inst().LIZ("getAbi"));
            this.LIZ.setDevicePlatform(CronetAppProviderManager.inst().LIZ("getDevicePlatform"));
            this.LIZ.setDeviceType(CronetAppProviderManager.inst().LIZ("getDeviceType"));
            this.LIZ.setDeviceBrand(CronetAppProviderManager.inst().LIZ("getDeviceBrand"));
            this.LIZ.setDeviceModel(CronetAppProviderManager.inst().LIZ("getDeviceModel"));
            this.LIZ.setNetAccessType(CronetAppProviderManager.inst().LIZ("getNetAccessType"));
            this.LIZ.setOSApi(CronetAppProviderManager.inst().LIZ("getOSApi"));
            this.LIZ.setOSVersion(CronetAppProviderManager.inst().LIZ("getOSVersion"));
            this.LIZ.setUserId(CronetAppProviderManager.inst().LIZ("getUserId"));
            this.LIZ.setVersionCode(CronetAppProviderManager.inst().LIZ("getVersionCode"));
            this.LIZ.setVersionName(CronetAppProviderManager.inst().LIZ("getVersionName"));
            this.LIZ.setUpdateVersionCode(CronetAppProviderManager.inst().LIZ("getUpdateVersionCode"));
            this.LIZ.setManifestVersionCode(CronetAppProviderManager.inst().LIZ("getManifestVersionCode"));
            this.LIZ.setStoreIdc(CronetAppProviderManager.inst().LIZ("getStoreIdc"));
            TTAppInfoProvider.AppInfo appInfo2 = this.LIZ;
            String strLIZ = CronetAppProviderManager.inst().LIZ("getRegion");
            if (!TextUtils.isEmpty(strLIZ)) {
                strLIZ = strLIZ.toLowerCase();
            }
            appInfo2.setRegion(strLIZ);
            TTAppInfoProvider.AppInfo appInfo3 = this.LIZ;
            String strLIZ2 = CronetAppProviderManager.inst().LIZ("getSysRegion");
            if (!TextUtils.isEmpty(strLIZ2)) {
                strLIZ2 = strLIZ2.toLowerCase();
            }
            appInfo3.setSysRegion(strLIZ2);
            TTAppInfoProvider.AppInfo appInfo4 = this.LIZ;
            String strLIZ3 = CronetAppProviderManager.inst().LIZ("getCarrierRegion");
            if (!TextUtils.isEmpty(strLIZ3)) {
                strLIZ3 = strLIZ3.toLowerCase();
            }
            appInfo4.setCarrierRegion(strLIZ3);
            this.LIZ.setInitRegion(CronetAppProviderManager.inst().LIZ("getAppInitialRegionInfo"));
            this.LIZ.setTNCRequestFlags(CronetAppProviderManager.inst().LIZ("getTNCRequestFlags"));
            this.LIZ.setHttpDnsRequestFlags(CronetAppProviderManager.inst().LIZ("getHttpDnsRequestFlags"));
            TTAppInfoProvider.AppInfo appInfo5 = this.LIZ;
            if (StoreRegionManager.LJIILJJIL) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            appInfo5.setIsDomestic(str2);
            CronetAppProviderManager cronetAppProviderManagerInst2 = CronetAppProviderManager.inst();
            cronetAppProviderManagerInst2.getClass();
            try {
                Object obj4 = cronetAppProviderManagerInst2.LIZ;
                if (obj4 == null) {
                    mapEmptyMap = Collections.emptyMap();
                } else {
                    mapEmptyMap = (Map) Reflect.on(obj4).call("getGetDomainDependHostMap").get();
                }
            } catch (Throwable th2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                mapEmptyMap = Collections.emptyMap();
            }
            if (mapEmptyMap != null && !mapEmptyMap.isEmpty()) {
                this.LIZ.setHostFirst((String) mapEmptyMap.get("first"));
                this.LIZ.setHostSecond((String) mapEmptyMap.get("second"));
                this.LIZ.setHostThird((String) mapEmptyMap.get("third"));
                this.LIZ.setDomainHttpDns((String) mapEmptyMap.get("httpdns"));
                this.LIZ.setDomainBoe((String) mapEmptyMap.get("boe"));
                this.LIZ.setDomainBoeHttps((String) mapEmptyMap.get("boe_https"));
            }
            CronetAppProviderManager cronetAppProviderManagerInst3 = CronetAppProviderManager.inst();
            cronetAppProviderManagerInst3.getClass();
            try {
                obj2 = cronetAppProviderManagerInst3.LIZ;
            } catch (Throwable th3) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
            }
            if (obj2 != null) {
                map = (Map) Reflect.on(obj2).call("getTNCRequestHeader").get();
            } else {
                map = null;
            }
            String strRelease = "";
            if (map != null && !map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((String) entry.getKey());
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append((String) entry.getValue());
                    sb.append("\r\n");
                    sb.append(strRelease);
                    strRelease = StringBuilderCache.release(sb);
                }
            }
            String strLIZ4 = "";
            if (mapEmptyMap != null && !mapEmptyMap.isEmpty()) {
                strLIZ4 = LIZ((String) mapEmptyMap.get("first"));
            }
            if (!TextUtils.isEmpty(strLIZ4)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Cookie:");
                sb2.append(strLIZ4);
                sb2.append("\r\n");
                sb2.append(strRelease);
                strRelease = StringBuilderCache.release(sb2);
            }
            this.LIZ.setTNCRequestHeader(strRelease);
            CronetAppProviderManager cronetAppProviderManagerInst4 = CronetAppProviderManager.inst();
            cronetAppProviderManagerInst4.getClass();
            try {
                obj = cronetAppProviderManagerInst4.LIZ;
            } catch (Throwable th4) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
            }
            if (obj != null) {
                map2 = (Map) Reflect.on(obj).call("getTNCRequestQuery").get();
            } else {
                map2 = null;
            }
            String strRelease2 = "";
            if (map2 != null && !map2.isEmpty()) {
                for (Map.Entry entry2 : map2.entrySet()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append((String) entry2.getKey());
                    sb3.append(Constants.COLON_SEPARATOR);
                    sb3.append((String) entry2.getValue());
                    sb3.append("\r\n");
                    sb3.append(strRelease2);
                    strRelease2 = StringBuilderCache.release(sb3);
                }
            }
            this.LIZ.setTNCRequestQuery(strRelease2);
            CronetAppProviderManager cronetAppProviderManagerInst5 = CronetAppProviderManager.inst();
            cronetAppProviderManagerInst5.getClass();
            try {
                Object obj5 = cronetAppProviderManagerInst5.LIZ;
                if (obj5 != null) {
                    list = (List) Reflect.on(obj5).call("getAbSdkVersion").get();
                }
            } catch (Throwable th5) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
            }
            String strRelease3 = "";
            if (list != null) {
                if (list.size() > 5 && CronetDependManager.inst().loggerDebug()) {
                    CronetDependManager.inst().loggerD("CronetAppInfoProvider", "ab sdk version count must less than 5");
                }
                int i = 0;
                for (String str3 : list) {
                    i++;
                    if (i > 5) {
                        break;
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strRelease3);
                        sb4.append(str3);
                        sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        strRelease3 = StringBuilderCache.release(sb4);
                    }
                }
            }
            this.LIZ.setAbSdkVersion(strRelease3);
            if (CronetDependManager.inst().loggerDebug()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("AppInfo{, mUserId='");
                sb5.append(this.LIZ.getUserId());
                sb5.append('\'');
                sb5.append(", mAppId='");
                sb5.append(this.LIZ.getAppId());
                sb5.append('\'');
                sb5.append(", mOSApi='");
                sb5.append(this.LIZ.getOSApi());
                sb5.append('\'');
                sb5.append(", mDeviceId='");
                sb5.append(this.LIZ.getDeviceId());
                sb5.append('\'');
                sb5.append(", mNetAccessType='");
                sb5.append(this.LIZ.getNetAccessType());
                sb5.append('\'');
                sb5.append(", mVersionCode='");
                sb5.append(this.LIZ.getVersionCode());
                sb5.append('\'');
                sb5.append(", mDeviceType='");
                sb5.append(this.LIZ.getDeviceType());
                sb5.append('\'');
                sb5.append(", mAppName='");
                sb5.append(this.LIZ.getAppName());
                sb5.append('\'');
                sb5.append(", mSdkAppID='");
                sb5.append(this.LIZ.getSdkAppID());
                sb5.append('\'');
                sb5.append(", mSdkVersion='");
                sb5.append(this.LIZ.getSdkVersion());
                sb5.append('\'');
                sb5.append(", mChannel='");
                sb5.append(this.LIZ.getChannel());
                sb5.append('\'');
                sb5.append(", mOSVersion='");
                sb5.append(this.LIZ.getOSVersion());
                sb5.append('\'');
                sb5.append(", mAbi='");
                sb5.append(this.LIZ.getAbi());
                sb5.append('\'');
                sb5.append(", mDevicePlatform='");
                sb5.append(this.LIZ.getDevicePlatform());
                sb5.append('\'');
                sb5.append(", mDeviceBrand='");
                sb5.append(this.LIZ.getDeviceBrand());
                sb5.append('\'');
                sb5.append(", mDeviceModel='");
                sb5.append(this.LIZ.getDeviceModel());
                sb5.append('\'');
                sb5.append(", mVersionName='");
                sb5.append(this.LIZ.getVersionName());
                sb5.append('\'');
                sb5.append(", mUpdateVersionCode='");
                sb5.append(this.LIZ.getUpdateVersionCode());
                sb5.append('\'');
                sb5.append(", mManifestVersionCode='");
                sb5.append(this.LIZ.getManifestVersionCode());
                sb5.append('\'');
                sb5.append('}');
                String strRelease4 = StringBuilderCache.release(sb5);
                CronetDependManager cronetDependManagerInst = CronetDependManager.inst();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("get appinfo = ");
                sb6.append(strRelease4);
                cronetDependManagerInst.loggerD("CronetAppInfoProvider", StringBuilderCache.release(sb6));
            }
        } catch (Throwable th6) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th6);
        }
        return this.LIZ;
    }

    public C2377901Hw1(Context context) {
        context.getApplicationContext();
    }

    public static C2377901Hw1 LIZIZ(Context context) {
        if (LIZIZ == null) {
            synchronized (C2377901Hw1.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C2377901Hw1(context);
                }
            }
        }
        return LIZIZ;
    }

    public static String LIZ(String str) {
        CookieHandler cookieHandler = CookieHandler.getDefault();
        if (!TextUtils.isEmpty(str) && cookieHandler != null) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append(str);
                Map<String, List<String>> map = cookieHandler.get(C443340HJx.LIZ(StringBuilderCache.release(sb)), null);
                if (map != null && map.size() > 0) {
                    for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                        if ("Cookie".equalsIgnoreCase(entry.getKey()) && !entry.getValue().isEmpty()) {
                            StringBuilder sb2 = new StringBuilder();
                            int i = 0;
                            for (String str2 : entry.getValue()) {
                                if (i > 0) {
                                    sb2.append("; ");
                                }
                                sb2.append(str2);
                                i++;
                            }
                            return sb2.toString();
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
