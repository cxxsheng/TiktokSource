package com.byted.cast.common.utils;

import android.text.TextUtils;
import com.byted.cast.common.Logger;
import com.byted.cast.common.source.ServiceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes43.dex */
public class ServiceInfoUtils {
    public static boolean isSupportByteLink(ServiceInfo serviceInfo) {
        if (serviceInfo != null && serviceInfo.portMirror > 0) {
            return true;
        }
        return false;
    }

    public static String removeLastSeparator(String str) {
        int iLastIndexOf;
        if (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf(Constants.ACCEPT_TIME_SEPARATOR_SP)) < 0) {
            return str;
        }
        return str.substring(0, iLastIndexOf);
    }

    public static String getDeviceName(List<ServiceInfo> list) {
        String str;
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (ServiceInfo serviceInfo : list) {
                if (serviceInfo != null && (str = serviceInfo.name) != null) {
                    sb.append(str);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            return removeLastSeparator(sb.toString());
        }
        return "";
    }

    public static String getManufacture(List<ServiceInfo> list) {
        String str;
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (ServiceInfo serviceInfo : list) {
                if (serviceInfo != null && (str = serviceInfo.manufacture) != null) {
                    sb.append(str);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            return removeLastSeparator(sb.toString());
        }
        return "";
    }

    public static boolean hasBdLinkServiceInfo(List<ServiceInfo> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<ServiceInfo> it = list.iterator();
            while (it.hasNext()) {
                if (isSupportBdLink(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean hasByteLinkServiceInfo(List<ServiceInfo> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<ServiceInfo> it = list.iterator();
            while (it.hasNext()) {
                if (isSupportByteLink(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isSupportBdLink(ServiceInfo serviceInfo) {
        if (serviceInfo == null) {
            return false;
        }
        Map<String, String> map = serviceInfo.deviceParams;
        if (map != null && !map.isEmpty()) {
            String str = map.get("source_bdlink_has_device_info");
            if (TextUtils.isEmpty(str)) {
                Logger.w("ServiceInfoUtils", "isSupportBdLink , hasDeviceInfo is empty");
                return false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isSupportBdLink return :");
            sb.append(Boolean.parseBoolean(str));
            Logger.d("ServiceInfoUtils", StringBuilderCache.release(sb));
            return Boolean.parseBoolean(str);
        }
        Logger.w("ServiceInfoUtils", "isSupportBdLink , deviceParams is empty");
        return false;
    }
}
