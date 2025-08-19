package X;

import com.bytedance.timon.network.hook.api.AbsNetworkHookApi;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* renamed from: X.0ig6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255910ig6 extends AbstractC1242980iLF {
    public HashMap<String, ArrayList<String>> LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final Response LJ;

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getBody() {
        return null;
    }

    @Override // X.InterfaceC1242990iLG
    public final String getTTNetLog() {
        return null;
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String name() {
        return "okhttp_response";
    }

    @Override // X.InterfaceC1242990iLG
    public final int getStatusCode() {
        return this.LJ.code();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final boolean isModify() {
        if (this.LIZIZ != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getSchema() {
        return this.LJ.request().url().scheme();
    }

    @Override // X.InterfaceC1242990iLG
    public final String getStatusMessage() {
        String strMessage = this.LJ.message();
        Intrinsics.checkExpressionValueIsNotNull(strMessage, "response.message()");
        return strMessage;
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getUrl() {
        return String.valueOf(this.LJ.request().url());
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getHost() {
        String str = this.LIZJ;
        if (str == null) {
            String strHost = this.LJ.request().url().host();
            this.LIZJ = strHost;
            return strHost;
        }
        return str;
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getPath() {
        String str = this.LIZLLL;
        if (str == null) {
            String strEncodedPath = this.LJ.request().url().encodedPath();
            this.LIZLLL = strEncodedPath;
            return strEncodedPath;
        }
        return str;
    }

    @Override // X.AbstractC1242980iLF
    public final String responseContentType() {
        MediaType mediaTypeContentType;
        ResponseBody responseBodyBody = this.LJ.body();
        if (responseBodyBody != null && (mediaTypeContentType = responseBodyBody.contentType()) != null) {
            return mediaTypeContentType.toString();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final Map<String, List<String>> getHeaders() {
        Map<String, List<String>> multimap;
        HashMap<String, ArrayList<String>> map = this.LIZ;
        HashMap<String, ArrayList<String>> map2 = map;
        if (map == null) {
            HashMap<String, ArrayList<String>> map3 = new HashMap<>();
            Headers headers = this.LJ.headers();
            if (headers != null && (multimap = headers.toMultimap()) != null) {
                for (Map.Entry<String, List<String>> entry : multimap.entrySet()) {
                    String key = entry.getKey();
                    Intrinsics.checkExpressionValueIsNotNull(key, "header.key");
                    String str = key;
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
                    if (str != null) {
                        String lowerCase = str.toLowerCase(locale);
                        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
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
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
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

    public C1255910ig6(Response response, AbsNetworkHookApi.Stage stage) {
        super(stage);
        this.LJ = response;
    }
}
