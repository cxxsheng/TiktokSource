package X;

import com.GlobalProxyLancet;
import com.bytedance.timon.network.hook.api.AbsNetworkHookApi;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0iWc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1250030iWc extends AbstractC1242980iLF {
    public HashMap<String, ArrayList<String>> LIZ;
    public String LIZIZ;
    public InputStream LIZJ;
    public final URLConnection LIZLLL;

    @Override // X.InterfaceC1242990iLG
    public final String getTTNetLog() {
        return null;
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String name() {
        return "url_connection_response";
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final boolean isModify() {
        if (this.LIZIZ != null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1242980iLF
    public final String responseContentType() {
        return this.LIZLLL.getContentType();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getHost() {
        URL url = this.LIZLLL.getURL();
        Intrinsics.checkExpressionValueIsNotNull(url, "response.url");
        return url.getHost();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getPath() {
        URL url = this.LIZLLL.getURL();
        Intrinsics.checkExpressionValueIsNotNull(url, "response.url");
        return url.getPath();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getSchema() {
        URL url = this.LIZLLL.getURL();
        Intrinsics.checkExpressionValueIsNotNull(url, "response.url");
        return url.getProtocol();
    }

    @Override // X.InterfaceC1242990iLG
    public final int getStatusCode() {
        URLConnection uRLConnection = this.LIZLLL;
        if (uRLConnection instanceof HttpURLConnection) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode((HttpURLConnection) uRLConnection);
        }
        return 0;
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getUrl() {
        return String.valueOf(this.LIZLLL.getURL().toURI());
    }

    public final InputStream LJI() {
        String str;
        if (!isModify() || (str = this.LIZIZ) == null) {
            return null;
        }
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        return new ByteArrayInputStream(bytes);
    }

    @Override // X.InterfaceC1242990iLG
    public final String getStatusMessage() throws IOException {
        URLConnection uRLConnection = this.LIZLLL;
        if (uRLConnection instanceof HttpURLConnection) {
            String responseMessage = ((HttpURLConnection) uRLConnection).getResponseMessage();
            Intrinsics.checkExpressionValueIsNotNull(responseMessage, "response.responseMessage");
            return responseMessage;
        }
        return "";
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getBody() {
        InputStream inputStream;
        Pattern pattern = C1250020iWb.LIZLLL;
        Throwable th = null;
        if (!C1250010iWa.LIZ(C1250290iX2.LIZ(responseContentType())) || (inputStream = this.LIZJ) == null) {
            return null;
        }
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        try {
            String text = TextStreamsKt.readText(inputStreamReader);
            CloseableKt.closeFinally(inputStreamReader, null);
            return text;
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final Map<String, List<String>> getHeaders() {
        String lowerCase;
        HashMap<String, ArrayList<String>> map = this.LIZ;
        HashMap<String, ArrayList<String>> map2 = map;
        if (map == null) {
            HashMap<String, ArrayList<String>> map3 = new HashMap<>();
            Map<String, List<String>> headerFields = this.LIZLLL.getHeaderFields();
            if (headerFields != null) {
                for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        Locale locale = Locale.getDefault();
                        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
                        lowerCase = key.toLowerCase(locale);
                        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    } else {
                        lowerCase = "null";
                    }
                    ArrayList arrayList = (ArrayList) map3.get(lowerCase);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    List<String> value = entry.getValue();
                    if (value != null) {
                        Iterator<T> it = value.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next());
                        }
                    }
                    map3.put(lowerCase, arrayList);
                }
            }
            this.LIZ = map3;
            map2 = map3;
        }
        return map2;
    }

    @Override // X.InterfaceC1243000iLH
    public final void replaceResponseBody(String str) {
        this.LIZIZ = str;
    }

    public C1250030iWc(URLConnection uRLConnection, AbsNetworkHookApi.Stage stage) {
        super(stage);
        this.LIZLLL = uRLConnection;
    }
}
