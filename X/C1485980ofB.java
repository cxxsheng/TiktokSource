package X;

import Y.AObjectS316S0100000_25;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.live.network.ICommonParamsInterceptor;
import com.bytedance.android.live.network.impl.handler.RoomParamHandler;
import com.bytedance.android.live.network.impl.interceptor.business.MultiLinkCPInterceptor;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Request;
import com.google.gson.Gson;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.0ofB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485980ofB implements ICommonParamsInterceptor {
    public final C972580bJ7 LIZ;

    @Override // com.bytedance.android.live.network.ICommonParamsInterceptor
    public final Map<String, String> interceptV2() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        putCommonParams(linkedHashMap);
        return ICommonParamsInterceptor.CC.formatV2(linkedHashMap, "UTF-8");
    }

    public C1485980ofB() {
        C972580bJ7 c972580bJ7 = new C972580bJ7();
        c972580bJ7.LIZ.add(new MultiLinkCPInterceptor());
        this.LIZ = c972580bJ7;
    }

    @Override // com.bytedance.android.live.network.ICommonParamsInterceptor
    public final ICommonParamsInterceptor.HttpRequest intercept(ICommonParamsInterceptor.HttpRequest httpRequest) throws UnsupportedEncodingException {
        String url = httpRequest.getUrl();
        if (!TextUtils.isEmpty(url)) {
            StringBuilder sb = new StringBuilder(url);
            LIZ(sb);
            httpRequest.setUrl(sb.toString());
        }
        return httpRequest;
    }

    @Override // com.bytedance.android.live.network.ICommonParamsInterceptor
    public final String interceptV2(Request request) throws UnsupportedEncodingException {
        String url = request.getUrl();
        if (!TextUtils.isEmpty(url)) {
            StringBuilder sb = new StringBuilder(url);
            LIZ(sb);
            return sb.toString();
        }
        return "";
    }

    public final void LIZ(StringBuilder sb) throws UnsupportedEncodingException {
        String strEncode;
        String string = sb.toString();
        if (string.indexOf(63) < 0) {
            sb.append("?");
        } else {
            sb.append("&");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        putCommonParams(linkedHashMap);
        this.LIZ.LIZ(string, linkedHashMap);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new Pair(entry.getKey(), entry.getValue()));
        }
        if (new SSettingKey<Boolean>() { // from class: X.0OlO
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            StringBuilder sb2 = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                try {
                    String strEncode2 = URLEncoder.encode((String) pair.first, "UTF-8");
                    String str = (String) pair.second;
                    if (str != null) {
                        try {
                            strEncode = URLEncoder.encode(str, "UTF-8");
                        } catch (UnsupportedEncodingException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.n.im.int2.com257", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                            throw new IllegalArgumentException(e);
                        }
                    } else {
                        strEncode = "";
                    }
                    if (sb2.length() > 0) {
                        sb2.append("&");
                    }
                    sb2.append(strEncode2);
                    sb2.append("=");
                    sb2.append(strEncode);
                } catch (UnsupportedEncodingException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.n.im.int2.com257", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                    throw new IllegalArgumentException(e2);
                }
            }
            sb.append(sb2.toString());
            return;
        }
        sb.append(ICommonParamsInterceptor.CC.format(arrayList, "UTF-8"));
    }

    @Override // com.bytedance.android.live.network.ICommonParamsInterceptor
    public final void putCommonParams(Map<String, String> map) {
        String str;
        String str2;
        C1486130ofQ c1486130ofQ;
        IHostUser iHostUserUser;
        String strValueOf = String.valueOf(C468020IGv.LIZ);
        map.put("gamecp_sdk_version", strValueOf);
        map.put("webcast_sdk_version", strValueOf);
        map.put("webcast_language", Locale.CHINA.getLanguage());
        map.put("webcast_locale", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().locale.toString());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(C442590HHa.LIZIZ());
        map.put("webcast_gps_access", StringBuilderCache.release(sb));
        if (!map.containsKey("is_from_combine_")) {
            map.put("current_network_quality_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C909560ZfT.LIZ()));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(DeviceScoreHelper.getScore(false));
            sb2.append("");
            map.put("device_score", StringBuilderCache.release(sb2));
        }
        if (LiveFlavorUtils.isDouyin && (c1486130ofQ = C1606010rmm.LIZIZ) != null && (iHostUserUser = c1486130ofQ.user()) != null) {
            map.put("address_book_access", String.valueOf(iHostUserUser.getUidContactPermissionState()));
            map.put("user_id", iHostUserUser.getCurUserId());
        }
        Gson gson = C937190aO2.LIZ;
        boolean zLIZ = PadConfigUtils.LIZ();
        String str3 = "true";
        if (zLIZ) {
            str = "true";
        } else {
            str = "false";
        }
        map.put("is_pad", str);
        if (zLIZ) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_android_pad", str2);
        if (!OrientationUtils.LJIIL()) {
            str3 = "false";
        }
        map.put("is_landscape", str3);
        map.put("carrier_region", Locale.CHINA.getCountry());
        AwemePaasTargetUtilsKt.call(new AObjectS316S0100000_25(map, 0));
    }

    @Override // com.bytedance.android.live.network.ICommonParamsInterceptor
    public final String interceptForRoom(boolean z, String str, String str2, byte[] bArr) {
        if (!TextUtils.isEmpty(str) && new SSettingKey<Boolean>() { // from class: X.0OmF
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            Uri uri = Uri.parse(str);
            if (!uri.isOpaque() && uri.getQueryParameter("r_signature") != null) {
                return str;
            }
            String path = Uri.parse(str).getPath();
            if (z) {
                return RoomParamHandler.handleGetRequest(str, path);
            }
            return RoomParamHandler.handlePostRequest(null, bArr, str, path, str2);
        }
        return str;
    }
}
