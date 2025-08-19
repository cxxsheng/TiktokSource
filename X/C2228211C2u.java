package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.network.BdpAppNetService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1C2u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2228211C2u extends C1C39 {
    @Override // X.C1C39
    public final String LIZ(String str) {
        return SyncSampleEntry.TYPE;
    }

    public C2228211C2u(C1C36 c1c36) {
        super(CollectionsKt__CollectionsJVMKt.listOf("createRequestTask"), c1c36);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2228221C2v LJI(X.C1517130pTQ r12) {
        /*
            java.lang.String r0 = "url"
            java.lang.String r5 = r12.LIZLLL(r0)
            java.lang.String r0 = "usePrefetchCache"
            r2 = 0
            boolean r6 = r12.LIZJ(r0, r2)
            java.lang.String r1 = "method"
            java.lang.String r0 = "GET"
            java.lang.String r7 = r12.LJ(r1, r0)
            java.lang.String r0 = "data"
            java.lang.String r8 = r12.LIZLLL(r0)
            java.util.Map<java.lang.String, java.lang.Object> r1 = r12.LIZ
            r11 = 0
            if (r1 == 0) goto L61
            java.lang.String r0 = "header"
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof java.util.Map
            if (r0 != 0) goto L2b
            r1 = r11
        L2b:
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L61
        L2f:
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r1 == 0) goto L63
            java.util.Set r0 = r1.entrySet()
            if (r0 == 0) goto L63
            java.util.Iterator r4 = r0.iterator()
        L40:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r3 = r0.getKey()
            java.lang.Object r1 = r0.getValue()
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L5e
            if (r1 == 0) goto L5e
        L5a:
            r9.put(r3, r1)
            goto L40
        L5e:
            java.lang.String r1 = ""
            goto L5a
        L61:
            r1 = r11
            goto L2f
        L63:
            java.lang.String r1 = "responseType"
            java.lang.String r0 = "text"
            java.lang.String r10 = r12.LJ(r1, r0)
            java.util.Map<java.lang.String, java.lang.Object> r1 = r12.LIZ
            if (r1 == 0) goto Lc3
            java.lang.String r0 = "__nativeBuffers__"
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof java.util.List
            if (r0 != 0) goto L7a
            r1 = r11
        L7a:
            java.util.List r1 = (java.util.List) r1
        L7c:
            if (r1 == 0) goto Lb7
            java.lang.Object r3 = r1.get(r2)
            boolean r0 = r3 instanceof java.util.Map
            if (r0 != 0) goto L87
            r3 = r11
        L87:
            java.util.Map r3 = (java.util.Map) r3
            X.0pTQ r1 = new X.0pTQ
            r1.<init>(r3)
            if (r3 == 0) goto Lb7
            java.lang.String r0 = "key"
            java.lang.String r3 = r1.LIZLLL(r0)
            java.lang.String r0 = "base64"
            java.lang.String r1 = r1.LIZLLL(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto Lb7
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto Lb7
            java.nio.charset.Charset r0 = kotlin.text.Charsets.UTF_8
            byte[] r1 = r1.getBytes(r0)
            java.lang.String r0 = "(this as java.lang.String).getBytes(charset)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            byte[] r11 = android.util.Base64.decode(r1, r2)
        Lb7:
            java.lang.String r0 = "withCommonParams"
            boolean r12 = r12.LIZJ(r0, r2)
            X.1C2v r4 = new X.1C2v
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            return r4
        Lc3:
            r1 = r11
            goto L7c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2228211C2u.LJI(X.0pTQ):X.1C2v");
    }

    @Override // X.C1C39
    public final String LIZLLL(Map<String, ? extends Object> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (map == null) {
            C1C39.LIZIZ(0, "createRequestTask", "params is null", jSONObject);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "result.toString()");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        final C2228221C2v c2228221C2vLJI = LJI(new C1517130pTQ(map));
        Context contextLIZ = this.LIZIZ.LIZ();
        final int iIncrementAndGet = C2228251C2y.LIZ.incrementAndGet();
        BdpRequest bdpRequest = new BdpRequest();
        bdpRequest.setMethod(c2228221C2vLJI.LIZJ);
        bdpRequest.setUrl(c2228221C2vLJI.LIZ);
        bdpRequest.setHeaders(c2228221C2vLJI.LJ);
        bdpRequest.setNeedAddCommonParam(c2228221C2vLJI.LJII);
        byte[] bytes = c2228221C2vLJI.LJI;
        if (bytes == null) {
            String str = c2228221C2vLJI.LIZLLL;
            Charset charset = Charsets.UTF_8;
            if (str != null) {
                bytes = str.getBytes(charset);
                Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            } else {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
        }
        bdpRequest.setData(bytes);
        final C2228261C2z c2228261C2z = (C2228261C2z) this.LIZIZ.LIZIZ(C2228261C2z.class);
        c2228261C2z.LIZ.put(Integer.valueOf(iIncrementAndGet), bdpRequest);
        ((BdpAppNetService) BdpManager.getInst().getService(BdpAppNetService.class)).request(contextLIZ, bdpRequest, new BdpResponseListener() { // from class: X.1C2w
            @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener
            public final void onResponse(BdpResponse resp) throws JSONException {
                c2228261C2z.LIZ(iIncrementAndGet);
                C2228211C2u c2228211C2u = this.LIZ;
                Intrinsics.checkExpressionValueIsNotNull(resp, "resp");
                C2228221C2v c2228221C2v = c2228221C2vLJI;
                int i = iIncrementAndGet;
                c2228211C2u.getClass();
                C2228211C2u.LJII(c2228211C2u.LIZIZ, C2228211C2u.LJFF(resp, c2228221C2v, i));
            }
        });
        jSONObject.put("requestTaskId", iIncrementAndGet);
        C1C39.LJ("createRequestTask", jSONObject);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "result.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
    }

    public static void LJII(C1C36 c1c36, JSONObject jSONObject) {
        Object obj = ((LinkedHashMap) c1c36.LIZJ).get(InterfaceC2228241C2x.class);
        if (obj != null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "result.toString()");
            ((InterfaceC2228241C2x) ((C1C35) obj)).LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"onRequestTaskStateChange", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString}));
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type T");
    }

    public static JSONObject LJFF(BdpResponse bdpResponse, C2228221C2v c2228221C2v, int i) throws JSONException {
        String str;
        String message;
        JSONObject jSONObject = new JSONObject();
        if (bdpResponse.isSuccessful()) {
            str = "success";
        } else {
            str = "fail";
        }
        jSONObject.put("state", str);
        jSONObject.put("statusCode", bdpResponse.getCode());
        jSONObject.put("requestTaskId", i);
        if (Intrinsics.areEqual(c2228221C2v.LJFF, "text")) {
            jSONObject.put("data", bdpResponse.getStringBody());
        } else {
            try {
                byte[] rawData = bdpResponse.getRawData();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("key", "data");
                jSONObject2.put("value", rawData);
                JSONArray jSONArrayPut = new JSONArray().put(jSONObject2);
                Intrinsics.checkExpressionValueIsNotNull(jSONArrayPut, "JSONArray().put(nativeBuffersObject)");
                jSONObject.put("__nativeBuffers__", jSONArrayPut);
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.one1.extents.api.bui5.im.ht.CreateTaskApi", "buildBaseResult", "java/lang/RuntimeException", ProfileManager.VERSION);
            }
            jSONObject.put("isPrefetch", false);
        }
        for (Map.Entry<String, String> entry : c2228221C2v.LJ.entrySet()) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(entry.getKey(), entry.getValue());
            jSONObject.put("header", jSONObject3);
        }
        jSONObject.put("isPrefetch", c2228221C2v.LIZIZ);
        if (bdpResponse.getThrowable() != null) {
            Throwable throwable = bdpResponse.getThrowable();
            if (throwable == null) {
                message = "null throwable";
            } else {
                BdpLogger.e("onecard_api", "nativeException throwable", throwable);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("native exception ");
                sb.append(throwable);
                sb.append(" stack:");
                sb.append(StackUtil.getStackInfoFromThrowable(throwable, 0, 1));
                message = StringBuilderCache.release(sb);
            }
        } else {
            message = bdpResponse.getMessage();
        }
        jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, message);
        return jSONObject;
    }
}
