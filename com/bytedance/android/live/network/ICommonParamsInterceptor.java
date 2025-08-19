package com.bytedance.android.live.network;

import android.util.Pair;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Request;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes25.dex */
public interface ICommonParamsInterceptor {
    HttpRequest intercept(HttpRequest httpRequest);

    String interceptForRoom(boolean z, String str, String str2, byte[] bArr);

    String interceptV2(Request request);

    Map<String, String> interceptV2();

    void putCommonParams(Map<String, String> map);

    public static class HttpRequest {
        public String LIZ;
        public final List<NameValuePair> LIZIZ;

        public List<NameValuePair> getHeaders() {
            return this.LIZIZ;
        }

        public String getUrl() {
            return this.LIZ;
        }

        public void setUrl(String str) {
            this.LIZ = str;
        }

        public HttpRequest(String str, List<NameValuePair> list) {
            this.LIZ = str;
            this.LIZIZ = list == null ? new ArrayList<>() : list;
        }
    }

    /* renamed from: com.bytedance.android.live.network.ICommonParamsInterceptor$-CC, reason: invalid class name */
    /* loaded from: classes.dex */
    public final /* synthetic */ class CC {
        public static String encode(String str, String str2) {
            if (str2 == null) {
                str2 = "ISO-8859-1";
            }
            try {
                return URLEncoder.encode(str, str2);
            } catch (UnsupportedEncodingException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.n.ico6", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                throw new IllegalArgumentException(e);
            }
        }

        public static Map<String, String> formatV2(Map<String, String> map, String str) {
            String strEncode;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String strEncode2 = encode(entry.getKey(), str);
                String value = entry.getValue();
                if (value != null) {
                    strEncode = encode(value, str);
                } else {
                    strEncode = "";
                }
                linkedHashMap.put(strEncode2, strEncode);
            }
            return linkedHashMap;
        }

        public static String format(List<Pair<String, String>> list, String str) {
            String strEncode;
            StringBuilder sb = new StringBuilder();
            for (Pair<String, String> pair : list) {
                String strEncode2 = encode((String) pair.first, str);
                String str2 = (String) pair.second;
                if (str2 != null) {
                    strEncode = encode(str2, str);
                } else {
                    strEncode = "";
                }
                if (sb.length() > 0) {
                    sb.append("&");
                }
                sb.append(strEncode2);
                sb.append("=");
                sb.append(strEncode);
            }
            return sb.toString();
        }
    }
}
