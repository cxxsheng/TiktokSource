package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecom.pigeon.base.PigeonLogger;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.http.BizResponse;
import com.ss.android.ecom.pigeon.base.http.BizResponseRequestSender;
import com.ss.android.ecom.pigeon.depend.http.dto.PigeonHttpRequest;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ec6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1099670ec6 {
    public final String LIZ;
    public final InterfaceC1100100ecn LIZIZ;
    public final Lazy LIZJ;

    public static JSONObject LIZLLL(Map extend) throws JSONException {
        Intrinsics.checkNotNullParameter(extend, "extend");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : extend.entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    public C1099670ec6(InterfaceC1100100ecn dep, String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(dep, "dep");
        this.LIZ = host;
        this.LIZIZ = dep;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 99));
    }

    public final String LIZ(String path, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(path);
        Uri.Builder builderBuildUpon = Uri.parse(StringBuilderCache.release(sb)).buildUpon();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "uriBuilder.build().toString()");
        return string;
    }

    public final C1099700ec9<BizResponse> LIZJ(String path, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(path, "path");
        String strLIZ = LIZ(path, map);
        PigeonHttpRequest.Builder builder = new PigeonHttpRequest.Builder();
        builder.setMethod("GET");
        builder.setUrl(strLIZ);
        PigeonHttpRequest request = builder.build();
        BizResponseRequestSender bizResponseRequestSender = (BizResponseRequestSender) this.LIZJ.getValue();
        bizResponseRequestSender.getClass();
        Intrinsics.checkNotNullParameter(request, "request");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request ");
        sb.append(request);
        PigeonLogger.ii("BizResponseRequestSender#sendSync", StringBuilderCache.release(sb));
        return bizResponseRequestSender.LIZLLL(path, request);
    }

    public final void LIZIZ(String path, Map<String, String> map, IOperationCallback<? super BizResponse> httpCallback) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(httpCallback, "httpCallback");
        String strLIZ = LIZ(path, map);
        PigeonHttpRequest.Builder builder = new PigeonHttpRequest.Builder();
        builder.setMethod("GET");
        builder.setUrl(strLIZ);
        ((BizResponseRequestSender) this.LIZJ.getValue()).LIZIZ(path, builder.build(), httpCallback);
    }

    public final void LJFF(String path, Map<String, String> map, JSONObject body, IOperationCallback<? super BizResponse> httpCallback) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(httpCallback, "httpCallback");
        String strLIZ = LIZ(path, map);
        PigeonHttpRequest.Builder builder = new PigeonHttpRequest.Builder();
        builder.setMethod("POST");
        builder.setUrl(strLIZ);
        builder.setContentType("application/json");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(body);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "body.toString()");
        byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        builder.setBody(bytes);
        ((BizResponseRequestSender) this.LIZJ.getValue()).LIZIZ(path, builder.build(), httpCallback);
    }

    public final void LJ(String path, List formParams, Map map, IOperationCallback httpCallback) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(formParams, "formParams");
        Intrinsics.checkNotNullParameter(httpCallback, "httpCallback");
        String strLIZ = LIZ(path, map);
        PigeonHttpRequest.Builder builder = new PigeonHttpRequest.Builder();
        builder.setMethod("POST");
        builder.setUrl(strLIZ);
        builder.setContentType("application/x-www-form-urlencoded");
        StringBuilder sb = new StringBuilder();
        Iterator it = formParams.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            sb.append((String) pair.getFirst());
            sb.append('=');
            sb.append((String) pair.getSecond());
            sb.append("&");
        }
        sb.append("1=1");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "strBuilder.toString()");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        builder.setBody(bytes);
        ((BizResponseRequestSender) this.LIZJ.getValue()).LIZIZ(path, builder.build(), httpCallback);
    }
}
