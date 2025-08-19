package com.amap.api.col.s;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class i {
    public static String a(List<LatLonPoint> list) {
        return a(list, ";");
    }

    public static boolean a(String str) {
        if (str != null && str.trim().length() != 0) {
            return false;
        }
        return true;
    }

    public static String a(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm");
        if (date != null) {
            return simpleDateFormat.format(date);
        }
        return "";
    }

    public static String a(LatLonPoint latLonPoint) {
        if (latLonPoint == null) {
            return "";
        }
        double dA = a(latLonPoint.getLongitude());
        double dA2 = a(latLonPoint.getLatitude());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(dA);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(dA2);
        return StringBuilderCache.release(sb);
    }

    public static Date d(String str) throws ParseException {
        Date date = null;
        if (str != null && !str.trim().equals("")) {
            try {
                date = new SimpleDateFormat("HHmm").parse(str);
                return date;
            } catch (ParseException e) {
                a(e, "CoreUtil", "parseString2Time");
            }
        }
        return date;
    }

    public static Date e(String str) throws ParseException {
        Date date = null;
        if (str != null && !str.trim().equals("")) {
            try {
                date = new SimpleDateFormat("HH:mm").parse(str);
                return date;
            } catch (ParseException e) {
                a(e, "CoreUtil", "parseTime");
            }
        }
        return date;
    }

    public static double b(List<LatLonPoint> list) {
        double latitude = 0.0d;
        if (list == null || list.size() < 3) {
            return 0.0d;
        }
        int size = list.size();
        int i = 0;
        while (i < size) {
            LatLonPoint latLonPoint = list.get(i);
            i++;
            LatLonPoint latLonPoint2 = list.get(i % size);
            double longitude = latLonPoint.getLongitude() * 111319.49079327357d * Math.cos(latLonPoint.getLatitude() * 0.017453292519943295d);
            double latitude2 = latLonPoint.getLatitude() * 111319.49079327357d;
            latitude += (longitude * (latLonPoint2.getLatitude() * 111319.49079327357d)) - (((latLonPoint2.getLongitude() * 111319.49079327357d) * Math.cos(latLonPoint2.getLatitude() * 0.017453292519943295d)) * latitude2);
        }
        return Math.abs(latitude / 2.0d);
    }

    public static void c(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("errcode")) {
                a(JSONObjectProtectorUtils.getInt(jSONObject, "errcode"), JSONObjectProtectorUtils.getString(jSONObject, "errmsg"));
                return;
            }
            if (!jSONObject.has("status")) {
                return;
            }
            if (jSONObject.optInt("status") == 0) {
                if (jSONObject.has("infocode")) {
                    a(JSONObjectProtectorUtils.getInt(jSONObject, "infocode"), JSONObjectProtectorUtils.getString(jSONObject, "info"));
                } else {
                    throw new AMapException("未知错误");
                }
            }
            int iOptInt = jSONObject.optInt("code");
            if (iOptInt == 0) {
                return;
            }
            String strOptString = jSONObject.optString("message");
            throw new AMapException(strOptString, 2, strOptString, Integer.parseInt(ProfileManager.VERSION.concat(String.valueOf(iOptInt))));
        } catch (JSONException e) {
            a(e, "CoreUtil", "paseAuthFailurJson");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static void b(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("errcode")) {
                a(JSONObjectProtectorUtils.getInt(jSONObject, "errcode"), JSONObjectProtectorUtils.getString(jSONObject, "errmsg"));
                return;
            }
            if (!jSONObject.has("status")) {
                return;
            }
            String string = JSONObjectProtectorUtils.getString(jSONObject, "status");
            if (string.equals(ProfileManager.VERSION)) {
                return;
            }
            if (string.equals("0") && !jSONObject.has("infocode")) {
                throw new AMapException("未知错误");
            }
            int i = JSONObjectProtectorUtils.getInt(jSONObject, "infocode");
            if (string.equals("0")) {
                a(i, JSONObjectProtectorUtils.getString(jSONObject, "info"));
            }
        } catch (JSONException e) {
            a(e, "CoreUtil", "paseAuthFailurJson");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static double a(double d) {
        return Double.parseDouble(new DecimalFormat("0.000000", new DecimalFormatSymbols(Locale.US)).format(d));
    }

    public static float a(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
        if (latLonPoint != null && latLonPoint2 != null) {
            try {
                double longitude = latLonPoint.getLongitude();
                double d = longitude * 0.01745329251994329d;
                double latitude = latLonPoint.getLatitude() * 0.01745329251994329d;
                double longitude2 = latLonPoint2.getLongitude() * 0.01745329251994329d;
                double latitude2 = latLonPoint2.getLatitude() * 0.01745329251994329d;
                double dSin = Math.sin(d);
                double dSin2 = Math.sin(latitude);
                double dCos = Math.cos(d);
                double dCos2 = Math.cos(latitude);
                double dSin3 = Math.sin(longitude2);
                double dSin4 = Math.sin(latitude2);
                double dCos3 = Math.cos(longitude2);
                double dCos4 = Math.cos(latitude2);
                double[] dArr = {dCos * dCos2, dCos2 * dSin, dSin2};
                double d2 = dCos3 * dCos4;
                double d3 = dCos4 * dSin3;
                double d4 = dArr[0];
                double d5 = dArr[1];
                double d6 = ((d4 - d2) * (d4 - d2)) + ((d5 - d3) * (d5 - d3));
                double d7 = dArr[2];
                return (float) (Math.asin(Math.sqrt(d6 + ((d7 - dSin4) * (d7 - dSin4))) / 2.0d) * 1.27420015798544E7d);
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return 0.0f;
    }

    public static String a(List<LatLonPoint> list, String str) {
        if (list == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < list.size(); i++) {
            LatLonPoint latLonPoint = list.get(i);
            if (latLonPoint != null) {
                double dA = a(latLonPoint.getLongitude());
                double dA2 = a(latLonPoint.getLatitude());
                stringBuffer.append(dA);
                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                stringBuffer.append(dA2);
                stringBuffer.append(str);
            }
        }
        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        return stringBuffer.toString();
    }

    public static void a(int i, String str) throws AMapException {
        if (i != 0) {
            if (i != 22000) {
                if (i != 32200) {
                    if (i == 32201) {
                        throw new AMapException("App key未开通“附近”功能,请注册附近KEY", 2, str);
                    }
                    switch (i) {
                        case 10000:
                            return;
                        case 10001:
                            throw new AMapException("用户key不正确或过期", 2, str);
                        case BuildConfig.VERSION_CODE /* 10002 */:
                            throw new AMapException("请求服务不存在", 2, str);
                        case 10003:
                            throw new AMapException("访问已超出日访问量", 2, str);
                        case 10004:
                            throw new AMapException("用户访问过于频繁", 2, str);
                        case 10005:
                            throw new AMapException("用户IP无效", 2, str);
                        case 10006:
                            throw new AMapException("用户域名无效", 2, str);
                        case 10007:
                            throw new AMapException("用户签名未通过", 2, str);
                        case 10008:
                            throw new AMapException("用户MD5安全码未通过", 2, str);
                        case 10009:
                            throw new AMapException("请求key与绑定平台不符", 2, str);
                        case 10010:
                            throw new AMapException("IP访问超限", 2, str);
                        case 10011:
                            throw new AMapException("服务不支持https请求", 2, str);
                        case 10012:
                            throw new AMapException("权限不足，服务请求被拒绝", 2, str);
                        case 10013:
                            throw new AMapException("开发者删除了key，key被删除后无法正常使用", 2, str);
                        default:
                            switch (i) {
                                case 20000:
                                    throw new AMapException("请求参数非法", 2, str);
                                case 20001:
                                    throw new AMapException("缺少必填参数", 2, str);
                                case 20002:
                                    throw new AMapException("请求协议非法", 2, str);
                                case 20003:
                                    throw new AMapException("其他未知错误", 2, str);
                                default:
                                    switch (i) {
                                        case 20800:
                                            throw new AMapException("规划点（包括起点、终点、途经点）不在中国陆地范围内", 2, str);
                                        case 20801:
                                            throw new AMapException("规划点（起点、终点、途经点）附近搜不到路", 2, str);
                                        case 20802:
                                            throw new AMapException("路线计算失败，通常是由于道路连通关系导致", 2, str);
                                        case 20803:
                                            throw new AMapException("起点终点距离过长", 2, str);
                                        default:
                                            switch (i) {
                                                case 30000:
                                                    throw new AMapException("请求服务响应错误", 2, str);
                                                case 30001:
                                                    throw new AMapException("引擎返回数据异常", 2, str);
                                                case 30002:
                                                    throw new AMapException("服务端请求链接超时", 2, str);
                                                case 30003:
                                                    throw new AMapException("读取服务结果超时", 2, str);
                                                default:
                                                    switch (i) {
                                                        case 32000:
                                                            throw new AMapException("key对应的tableID不存在", 2, str);
                                                        case 32001:
                                                            throw new AMapException("ID不存在", 2, str);
                                                        case 32002:
                                                            throw new AMapException("服务器维护中", 2, str);
                                                        default:
                                                            if (!TextUtils.isEmpty(str) && i > 0) {
                                                                throw new AMapException(str, 2, str, i);
                                                            }
                                                            throw new AMapException(str, 2, str);
                                                    }
                                            }
                                    }
                            }
                    }
                }
                throw new AMapException("找不到对应的userid信息,请检查您提供的userid是否存在", 2, str);
            }
            throw new AMapException("tableID格式不正确不存在", 2, str);
        }
    }

    public static void a(Throwable th, String str, String str2) {
        try {
            cl clVarC = cl.c();
            if (clVarC != null) {
                clVarC.b(th, str, str2);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        } catch (Throwable th2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }
}
