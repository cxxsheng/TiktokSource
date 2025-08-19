package Y;

import X.C1438310nQI;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.service.network.AnnieResponse;
import com.bytedance.android.annie.service.network.IAnnieNetworkService;
import com.bytedance.android.annie.service.prefetch.PrefetchNetworkExecutorImpl;
import com.bytedance.android.annie.service.protobuf.IExternalProtobufDecoder;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ACallableS1S1500000_30 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS1S1500000_30 aCallableS1S1500000_30) throws IOException {
        boolean z;
        byte[] byteArray;
        PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl = (PrefetchNetworkExecutorImpl) aCallableS1S1500000_30.l1;
        IAnnieNetworkService iAnnieNetworkService = (IAnnieNetworkService) Annie.LJIIIZ(IAnnieNetworkService.class, "host");
        String str = aCallableS1S1500000_30.s0;
        PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl2 = (PrefetchNetworkExecutorImpl) aCallableS1S1500000_30.l1;
        Map map = (Map) aCallableS1S1500000_30.l2;
        Map map2 = (Map) aCallableS1S1500000_30.l3;
        if (((IExternalProtobufDecoder) aCallableS1S1500000_30.l4) == null) {
            z = true;
        } else {
            z = false;
        }
        List<Pair<String, String>> listLIZIZ = PrefetchNetworkExecutorImpl.LIZIZ(prefetchNetworkExecutorImpl2.LIZ(map, z, map2));
        if (Intrinsics.areEqual(((Map) aCallableS1S1500000_30.l2).get("Content-Type"), "application/json")) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aCallableS1S1500000_30.l5);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "body.toString()");
            byteArray = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(byteArray, "getBytes(...)");
        } else {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            JSONObject jSONObject = (JSONObject) aCallableS1S1500000_30.l5;
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "body.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String string = JSONObjectProtectorUtils.getString(jSONObject, next);
                if (byteArrayOutputStream.size() > 0) {
                    byteArrayOutputStream.write(38);
                }
                String strEncode = URLEncoder.encode(next, "UTF-8");
                Intrinsics.checkNotNullExpressionValue(strEncode, "encode(key, \"UTF-8\")");
                Charset charset = Charsets.UTF_8;
                byte[] bytes = strEncode.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byteArrayOutputStream.write(bytes);
                byteArrayOutputStream.write(61);
                String strEncode2 = URLEncoder.encode(string, "UTF-8");
                Intrinsics.checkNotNullExpressionValue(strEncode2, "encode(value, \"UTF-8\")");
                byte[] bytes2 = strEncode2.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                byteArrayOutputStream.write(bytes2);
            }
            byteArray = byteArrayOutputStream.toByteArray();
        }
        AnnieResponse annieResponseExecute = iAnnieNetworkService.post(str, listLIZIZ, "application/x-www-form-urlencoded; charset=UTF-8", byteArray).execute();
        Intrinsics.checkNotNullExpressionValue(annieResponseExecute, "getService(IAnnieNetwork…               .execute()");
        String str2 = aCallableS1S1500000_30.s0;
        Map map3 = (Map) aCallableS1S1500000_30.l3;
        IExternalProtobufDecoder iExternalProtobufDecoder = (IExternalProtobufDecoder) aCallableS1S1500000_30.l4;
        prefetchNetworkExecutorImpl.getClass();
        return PrefetchNetworkExecutorImpl.LIZJ(annieResponseExecute, str2, map3, iExternalProtobufDecoder);
    }

    public static final Object call$1(ACallableS1S1500000_30 aCallableS1S1500000_30) throws IOException {
        boolean z;
        byte[] byteArray;
        com.bytedance.android.live.browser.jsbridge.prefetch.PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl = (com.bytedance.android.live.browser.jsbridge.prefetch.PrefetchNetworkExecutorImpl) aCallableS1S1500000_30.l1;
        INetworkService iNetworkService = (INetworkService) ServiceManager.LJIIJ(INetworkService.class);
        String str = aCallableS1S1500000_30.s0;
        com.bytedance.android.live.browser.jsbridge.prefetch.PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl2 = (com.bytedance.android.live.browser.jsbridge.prefetch.PrefetchNetworkExecutorImpl) aCallableS1S1500000_30.l1;
        Map map = (Map) aCallableS1S1500000_30.l2;
        Map map2 = (Map) aCallableS1S1500000_30.l3;
        if (((C1438310nQI) aCallableS1S1500000_30.l4) == null) {
            z = true;
        } else {
            z = false;
        }
        LinkedList linkedListLIZIZ = com.bytedance.android.live.browser.jsbridge.prefetch.PrefetchNetworkExecutorImpl.LIZIZ(prefetchNetworkExecutorImpl2.LIZ(map, z, map2));
        if (Intrinsics.areEqual(((Map) aCallableS1S1500000_30.l2).get("Content-Type"), "application/json")) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aCallableS1S1500000_30.l5);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            byteArray = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(byteArray, "getBytes(...)");
        } else {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            JSONObject jSONObject = (JSONObject) aCallableS1S1500000_30.l5;
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String string = JSONObjectProtectorUtils.getString(jSONObject, next);
                if (byteArrayOutputStream.size() > 0) {
                    byteArrayOutputStream.write(38);
                }
                String strEncode = URLEncoder.encode(next, "UTF-8");
                Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
                Charset charset = Charsets.UTF_8;
                byte[] bytes = strEncode.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byteArrayOutputStream.write(bytes);
                byteArrayOutputStream.write(61);
                String strEncode2 = URLEncoder.encode(string, "UTF-8");
                Intrinsics.checkNotNullExpressionValue(strEncode2, "encode(...)");
                byte[] bytes2 = strEncode2.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                byteArrayOutputStream.write(bytes2);
            }
            byteArray = byteArrayOutputStream.toByteArray();
        }
        HttpResponse httpResponseLIZ = iNetworkService.post(str, linkedListLIZIZ, "application/x-www-form-urlencoded; charset=UTF-8", byteArray).LIZ();
        Intrinsics.checkNotNullExpressionValue(httpResponseLIZ, "execute(...)");
        String str2 = aCallableS1S1500000_30.s0;
        Map map3 = (Map) aCallableS1S1500000_30.l3;
        C1438310nQI c1438310nQI = (C1438310nQI) aCallableS1S1500000_30.l4;
        prefetchNetworkExecutorImpl.getClass();
        return com.bytedance.android.live.browser.jsbridge.prefetch.PrefetchNetworkExecutorImpl.LIZJ(httpResponseLIZ, str2, map3, c1438310nQI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS1S1500000_30(Object obj, PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl, String str, Map<String, String> map, Map<String, String> map2, IExternalProtobufDecoder iExternalProtobufDecoder, JSONObject jSONObject) {
        this.$t = jSONObject;
        this.l1 = obj;
        this.s0 = prefetchNetworkExecutorImpl;
        this.l2 = str;
        this.l3 = map;
        this.l4 = map2;
        this.l5 = iExternalProtobufDecoder;
    }
}
