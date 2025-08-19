package X;

import android.util.Pair;
import com.GlobalProxyLancet;
import com.benchmark.netUtils.BytebenchAPI;
import com.benchmark.network.ByteBenchRequest;
import com.benchmark.network.ByteBenchResponse;
import com.benchmark.network.HTTP_METHOD;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.utils.RetrofitUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.LinkedHashMap;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* renamed from: X.1Em8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295331Em8 implements InterfaceC2295341Em9 {
    public final HashMap<String, String> LIZ = new HashMap<>();

    public final ByteArrayOutputStream LIZ(ByteBenchRequest byteBenchRequest, ByteBenchResponse byteBenchResponse) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        SsResponse<TypedInput> ssResponseExecute;
        int i;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap map = new HashMap();
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            Pair<String, String> url = UrlUtils.parseUrl(byteBenchRequest.mUrl, linkedHashMap);
            String str = C2268001Dj9.LJIJI.LJIIZILJ;
            String str2 = (String) url.second;
            boolean z = byteBenchRequest.mUseCommonParams;
            BytebenchAPI bytebenchAPI = (BytebenchAPI) RetrofitUtils.getSsRetrofit(str).create(BytebenchAPI.class);
            if (z) {
                linkedHashMap.putAll(this.LIZ);
            }
            HashMap<String, String> map2 = byteBenchRequest.mHeaders;
            if (map2 != null) {
                map.putAll(map2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request headers: ");
            sb.append(map.size());
            StringBuilderCache.release(sb);
            C1784050wPw.LIZ("ByteBenchNetWorkImp");
            if (HTTP_METHOD.POST.ordinal() == byteBenchRequest.mHttpMethod) {
                ssResponseExecute = bytebenchAPI.doPost(str2, linkedHashMap, map, RequestBody.create(MediaType.parse(byteBenchRequest.mContentType), byteBenchRequest.mRequestBody)).execute();
                for (Header header : ssResponseExecute.headers()) {
                    if (header.getName().equalsIgnoreCase("X-Tt-Logid")) {
                        byteBenchResponse.mLogid = header.getValue();
                        header.toString();
                        C1784050wPw.LIZ("ByteBenchNetWorkImp");
                    }
                }
            } else {
                ssResponseExecute = bytebenchAPI.doGet(str2, linkedHashMap).execute();
            }
            if (ssResponseExecute.isSuccessful()) {
                InputStream inputStreamIn = ssResponseExecute.body().in();
                byte[] bArr = new byte[4096];
                byteArrayOutputStream = new ByteArrayOutputStream();
                do {
                    try {
                        i = inputStreamIn.read(bArr, 0, 4096);
                        if (i > 0) {
                            byteArrayOutputStream.write(bArr, 0, i);
                        }
                    } catch (IOException e) {
                        e = e;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        byteBenchResponse.mMessage = e.getMessage();
                        return byteArrayOutputStream;
                    } catch (Exception e2) {
                        e = e2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        byteBenchResponse.mMessage = e.getMessage();
                        return byteArrayOutputStream;
                    }
                } while (i > 0);
                byteBenchResponse.mResponseLength = ssResponseExecute.body().length();
                byteArrayOutputStream2 = byteArrayOutputStream;
            }
            byteBenchResponse.mHttpCode = ssResponseExecute.code();
            return byteArrayOutputStream2;
        } catch (IOException e3) {
            e = e3;
            byteArrayOutputStream = byteArrayOutputStream2;
        } catch (Exception e4) {
            e = e4;
            byteArrayOutputStream = byteArrayOutputStream2;
        }
    }
}
