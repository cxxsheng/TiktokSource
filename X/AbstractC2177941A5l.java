package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.mime.AbsTypedOutput;
import com.bytedance.retrofit2.mime.TTRequestCompressManager;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.retrofit2.ttnet.TTNetExceptionStorage;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1A5l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public abstract class AbstractC2177941A5l extends AbstractC2177981A5p {
    public static volatile boolean i = true;
    public static volatile boolean j = false;
    public volatile int g;
    public volatile long h;

    @Override // X.InterfaceC2178011A5s
    public final boolean LIZ() {
        return false;
    }

    @Override // X.InterfaceC2178011A5s
    public final boolean LIZLLL() {
        return false;
    }

    public abstract HttpURLConnection LJJIJIIJIL();

    public void LJJIL(HttpURLConnection httpURLConnection) {
    }

    @Override // X.InterfaceC2178011A5s
    public final int LIZIZ() {
        return this.g;
    }

    @Override // X.AbstractC2177981A5p
    public final Context LJIILLIIL() {
        return C1A5E.LIZIZ;
    }

    @Override // X.InterfaceC2178011A5s
    public final String contentType() {
        return LJI("Content-Type");
    }

    @Override // X.InterfaceC2178011A5s
    public final void LJII() {
        if (LJJIJIIJIL() != null) {
            LJJIJIIJIL().disconnect();
        }
    }

    @Override // X.AbstractC2177981A5p
    public final boolean LJIIIZ() {
        if (!this.c && !C1A5E.LJ) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2178011A5s
    public final String LIZJ() {
        if (LJJIJIIJIL() != null) {
            return LJJIJIIJIL().getResponseMessage();
        }
        return "";
    }

    @Override // X.InterfaceC2178011A5s
    public final InputStream LJ() {
        if (LJJIJIIJIL() != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream(LJJIJIIJIL());
        }
        return null;
    }

    @Override // X.InterfaceC2178011A5s
    public final Map<String, List<String>> LJFF() {
        if (LJJIJIIJIL() != null) {
            return LJJIJIIJIL().getHeaderFields();
        }
        return null;
    }

    @Override // X.InterfaceC2178011A5s
    public final long LJIIIIZZ() {
        if (LJJIJIIJIL() != null) {
            return LJJIJIIJIL().getContentLength();
        }
        return 0L;
    }

    @Override // X.InterfaceC2178011A5s
    public final InputStream inputStream() {
        if (LJJIJIIJIL() != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(LJJIJIIJIL());
        }
        return null;
    }

    @Override // com.bytedance.retrofit2.client.SsCall
    public boolean setThrottleNetSpeed(long j2) {
        this.h = j2;
        return true;
    }

    public AbstractC2177941A5l(Request request) throws JSONException {
        super(request);
        try {
            BaseHttpRequestInfo baseHttpRequestInfo = this.b;
            baseHttpRequestInfo.httpClientType = 0;
            baseHttpRequestInfo.extraInfo.put("hc", "SsCronetHttpClient");
            JSONObject jSONObject = this.b.extraInfo;
            C1A5E.LIZ();
            jSONObject.put("hcv", C1A5E.LIZJ.getCronetVersion());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.cro.im.BaseCronetSsCall", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC2178011A5s
    public final String LJI(String str) {
        if (LJJIJIIJIL() == null) {
            return null;
        }
        String headerField = LJJIJIIJIL().getHeaderField(str);
        if (TextUtils.isEmpty(headerField)) {
            return LJJIJIIJIL().getHeaderField(str.toLowerCase());
        }
        return headerField;
    }

    @Override // X.AbstractC2177981A5p
    public final void LJIILJJIL(RetrofitMetrics retrofitMetrics) {
        long jExecuteConnectionStart = retrofitMetrics.executeConnectionStart();
        try {
            HttpURLConnection httpURLConnectionLJJIJIIJIL = LJJIJIIJIL();
            TypedOutput body = this.a.getBody();
            if (body != null) {
                body.writeTo(httpURLConnectionLJJIJIIJIL.getOutputStream());
            }
            this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnectionLJJIJIIJIL);
        } finally {
            retrofitMetrics.executeConnectionEnd(jExecuteConnectionStart);
        }
    }

    @Override // X.AbstractC2177981A5p
    public final void LJJ(TypedInput typedInput) {
        if (!this.a.isResponseStreaming() && (typedInput instanceof TypedByteArray)) {
            this.b.metrics.postProcessBodyStart();
            try {
                StoreRegionManager.inst().LJIIIIZZ(LJJIJIIJIL(), ((TypedByteArray) typedInput).getBytes(), new C935030aKY());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.cro.im.BaseCronetSsCall", "onResponseBodyProcessed", "java/lang/Throwable", ProfileManager.VERSION);
            }
            this.b.metrics.postProcessBodyEnd();
        }
    }

    public final void LJJIJ(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null && !this.d) {
            httpURLConnection.disconnect();
            this.d = true;
            if (this.a.isResponseStreaming()) {
                C20341414bp c20341414bpLIZ = C20341414bp.LIZ();
                String url = this.a.getUrl();
                BaseHttpRequestInfo baseHttpRequestInfo = this.b;
                c20341414bpLIZ.LIZIZ(baseHttpRequestInfo.sentByteCount, baseHttpRequestInfo.receivedByteCount, url, baseHttpRequestInfo.contentType, baseHttpRequestInfo.requestLog);
            }
        }
    }

    public static void LJJIJL(Request request) throws JSONException {
        Header firstHeader;
        JSONObject jSONObject;
        if (request.getMetrics() == null || (firstHeader = request.getFirstHeader("x-bd-content-encoding")) == null || TextUtils.isEmpty(firstHeader.getValue()) || (jSONObject = request.getMetrics().requestCompressInfo) == null) {
            return;
        }
        try {
            jSONObject.put("encode", firstHeader.getValue());
            jSONObject.put("disableReason", TTRequestCompressManager.DisableCompress.REMOVE_ENCODING.getReason());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.cro.im.BaseCronetSsCall", "recordContentEncodingError", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractC2177981A5p
    public final void LJIIJ(Exception exc) {
        String message = exc.getMessage();
        if (C1A5E.LJ && !TextUtils.isEmpty(message) && message.contains("net::ERR_INTERNET_DISCONNECTED")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("network not available for ");
            sb.append(this.a.getPath());
            sb.append(", message:");
            sb.append(message);
            new NetworkNotAvailabeException(StringBuilderCache.release(sb)).setInfo(false, true, this.a.getUrl(), "", this.b);
        }
    }

    public final int LJJIJIL(Request request) {
        T t2;
        Integer num;
        int iIntValue;
        String path = request.getPath();
        BaseHttpRequestInfo baseHttpRequestInfo = this.b;
        int i2 = C1A5E.LIZ;
        if (i2 >= 8192 && i2 <= 20971520) {
            return C1A5E.LIZ;
        }
        if (!TextUtils.isEmpty(path)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C1A5E.LJIIIIZZ;
            if (!concurrentHashMap.isEmpty() && concurrentHashMap.containsKey(path) && (num = (Integer) concurrentHashMap.get(path)) != null && (iIntValue = num.intValue()) >= 8192 && iIntValue <= 20971520) {
                return num.intValue();
            }
        }
        if (baseHttpRequestInfo == null || (t2 = baseHttpRequestInfo.reqContext) == 0) {
            return 0;
        }
        int i3 = t2.input_stream_buffer_size;
        if (i3 >= 8192 && i3 <= 20971520) {
            return i3;
        }
        if (!t2.ignoreCheckMinInputStreamBufferSize || i3 <= 0 || i3 > 20971520) {
            return 0;
        }
        return i3;
    }

    public static String LJJIZ(TypedOutput typedOutput, Request request) throws JSONException {
        boolean zEquals;
        if (!(typedOutput instanceof AbsTypedOutput) || request == null) {
            return null;
        }
        AbsTypedOutput absTypedOutput = (AbsTypedOutput) typedOutput;
        if (!TextUtils.isEmpty(absTypedOutput.bodyCompressType())) {
            return absTypedOutput.bodyCompressType();
        }
        long length = typedOutput.length();
        if (!"POST".equalsIgnoreCase(request.getMethod())) {
            LJJIJLIJ(length, 0L, TTRequestCompressManager.DisableCompress.NON_POST_METHOD.getReason(), 0L, request, null);
            return null;
        }
        Header firstHeader = request.getFirstHeader("content-encoding");
        if (firstHeader != null && !TextUtils.isEmpty(firstHeader.getValue())) {
            LJJIJLIJ(length, 0L, TTRequestCompressManager.DisableCompress.BODY_ENCODED.getReason(), 0L, request, null);
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (absTypedOutput.isBodyEncrypted() && TTRequestCompressManager.isBodyOptEnabled()) {
            LJJIJLIJ(length, 0L, TTRequestCompressManager.DisableCompress.BODY_ENCRYPTED.getReason(), jCurrentTimeMillis, request, null);
            return null;
        }
        String host = request.getHost();
        String path = request.getPath();
        Header firstHeader2 = request.getFirstHeader("x-metasec-content-encoding");
        if (firstHeader2 == null) {
            zEquals = false;
        } else {
            zEquals = ProfileManager.VERSION.equals(firstHeader2.getValue());
        }
        TTRequestCompressManager.CompressData compressDataCompressRequestBody = absTypedOutput.compressRequestBody(host, path, zEquals);
        if (compressDataCompressRequestBody == null) {
            LJJIJLIJ(length, 0L, TTRequestCompressManager.DisableCompress.DATA_NULL.getReason(), jCurrentTimeMillis, request, null);
            return null;
        }
        LJJIJLIJ(length, typedOutput.length(), 0, jCurrentTimeMillis, request, compressDataCompressRequestBody);
        return compressDataCompressRequestBody.contentEncoding;
    }

    @Override // X.AbstractC2177981A5p
    public final void LJJI(String str, Request request, BaseHttpRequestInfo baseHttpRequestInfo, Map<String, String> map) {
        boolean z;
        try {
            try {
                baseHttpRequestInfo.metrics.prepareConnectionStart();
                baseHttpRequestInfo.customInputStreamSize = LJJIJIL(request);
                if (i && j && baseHttpRequestInfo.customInputStreamSize <= 0 && !request.isResponseStreaming() && request.getMaxLength() <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                baseHttpRequestInfo.useCronetInputStreamWithTTBuffer = z;
                Logger.debug();
                long jConstructConnectionStart = -1;
                try {
                    jConstructConnectionStart = baseHttpRequestInfo.metrics.constructConnectionStart();
                    HttpURLConnection httpURLConnectionLIZJ = C1A5E.LIZJ(str, baseHttpRequestInfo);
                    baseHttpRequestInfo.metrics.constructConnectionEnd(jConstructConnectionStart);
                    LJJIJIIJI(request, baseHttpRequestInfo, httpURLConnectionLIZJ, map);
                    LJJIL(httpURLConnectionLIZJ);
                } catch (Throwable th) {
                    baseHttpRequestInfo.metrics.constructConnectionEnd(jConstructConnectionStart);
                    throw th;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.cro.im.BaseCronetSsCall", "prepareNetworkRequest", "java/lang/Exception", ProfileManager.VERSION);
                throw TTNetExceptionStorage.wrapIfNeeded(e, str, baseHttpRequestInfo.traceCode, baseHttpRequestInfo);
            }
        } finally {
            baseHttpRequestInfo.metrics.prepareConnectionEnd();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x02b3 A[Catch: all -> 0x043b, TRY_LEAVE, TryCatch #10 {all -> 0x043b, blocks: (B:67:0x0180, B:68:0x0186, B:70:0x018e, B:73:0x0194, B:75:0x0198, B:82:0x01b9, B:83:0x01bf, B:85:0x01c3, B:89:0x01e2, B:72:0x0192, B:90:0x01e8, B:92:0x01ec, B:110:0x02af, B:112:0x02b3, B:109:0x02a9, B:94:0x01f2, B:106:0x0284, B:87:0x01c7, B:96:0x020a, B:98:0x022e, B:99:0x0248, B:101:0x024c, B:102:0x0264, B:104:0x0268, B:107:0x028a), top: B:212:0x0180, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02f8 A[Catch: all -> 0x0437, TRY_ENTER, TryCatch #7 {all -> 0x0437, blocks: (B:121:0x02e4, B:122:0x02ee, B:125:0x02f8, B:127:0x0308, B:129:0x0312, B:131:0x0318, B:134:0x0323, B:136:0x032d, B:137:0x0331, B:138:0x033d, B:141:0x0345, B:143:0x034f, B:146:0x036b, B:145:0x0365, B:147:0x036e, B:150:0x037d, B:152:0x0383, B:154:0x0394, B:160:0x03b4, B:161:0x03b9, B:163:0x03c5, B:164:0x03c8, B:166:0x03d2, B:170:0x03ea, B:167:0x03e0, B:169:0x03e6, B:155:0x0399, B:157:0x03a6, B:158:0x03ab, B:172:0x03f1, B:174:0x03f7, B:175:0x03ff, B:177:0x0405, B:179:0x041d, B:181:0x0423, B:182:0x0427, B:149:0x0377, B:120:0x02de, B:113:0x02b6, B:118:0x02c3), top: B:206:0x02b6, inners: #5, #12, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0345 A[Catch: all -> 0x0437, TRY_ENTER, TryCatch #7 {all -> 0x0437, blocks: (B:121:0x02e4, B:122:0x02ee, B:125:0x02f8, B:127:0x0308, B:129:0x0312, B:131:0x0318, B:134:0x0323, B:136:0x032d, B:137:0x0331, B:138:0x033d, B:141:0x0345, B:143:0x034f, B:146:0x036b, B:145:0x0365, B:147:0x036e, B:150:0x037d, B:152:0x0383, B:154:0x0394, B:160:0x03b4, B:161:0x03b9, B:163:0x03c5, B:164:0x03c8, B:166:0x03d2, B:170:0x03ea, B:167:0x03e0, B:169:0x03e6, B:155:0x0399, B:157:0x03a6, B:158:0x03ab, B:172:0x03f1, B:174:0x03f7, B:175:0x03ff, B:177:0x0405, B:179:0x041d, B:181:0x0423, B:182:0x0427, B:149:0x0377, B:120:0x02de, B:113:0x02b6, B:118:0x02c3), top: B:206:0x02b6, inners: #5, #12, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0383 A[Catch: all -> 0x0437, TryCatch #7 {all -> 0x0437, blocks: (B:121:0x02e4, B:122:0x02ee, B:125:0x02f8, B:127:0x0308, B:129:0x0312, B:131:0x0318, B:134:0x0323, B:136:0x032d, B:137:0x0331, B:138:0x033d, B:141:0x0345, B:143:0x034f, B:146:0x036b, B:145:0x0365, B:147:0x036e, B:150:0x037d, B:152:0x0383, B:154:0x0394, B:160:0x03b4, B:161:0x03b9, B:163:0x03c5, B:164:0x03c8, B:166:0x03d2, B:170:0x03ea, B:167:0x03e0, B:169:0x03e6, B:155:0x0399, B:157:0x03a6, B:158:0x03ab, B:172:0x03f1, B:174:0x03f7, B:175:0x03ff, B:177:0x0405, B:179:0x041d, B:181:0x0423, B:182:0x0427, B:149:0x0377, B:120:0x02de, B:113:0x02b6, B:118:0x02c3), top: B:206:0x02b6, inners: #5, #12, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0405 A[Catch: all -> 0x0437, TryCatch #7 {all -> 0x0437, blocks: (B:121:0x02e4, B:122:0x02ee, B:125:0x02f8, B:127:0x0308, B:129:0x0312, B:131:0x0318, B:134:0x0323, B:136:0x032d, B:137:0x0331, B:138:0x033d, B:141:0x0345, B:143:0x034f, B:146:0x036b, B:145:0x0365, B:147:0x036e, B:150:0x037d, B:152:0x0383, B:154:0x0394, B:160:0x03b4, B:161:0x03b9, B:163:0x03c5, B:164:0x03c8, B:166:0x03d2, B:170:0x03ea, B:167:0x03e0, B:169:0x03e6, B:155:0x0399, B:157:0x03a6, B:158:0x03ab, B:172:0x03f1, B:174:0x03f7, B:175:0x03ff, B:177:0x0405, B:179:0x041d, B:181:0x0423, B:182:0x0427, B:149:0x0377, B:120:0x02de, B:113:0x02b6, B:118:0x02c3), top: B:206:0x02b6, inners: #5, #12, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x01c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x020a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x019c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0192 A[Catch: all -> 0x043b, TryCatch #10 {all -> 0x043b, blocks: (B:67:0x0180, B:68:0x0186, B:70:0x018e, B:73:0x0194, B:75:0x0198, B:82:0x01b9, B:83:0x01bf, B:85:0x01c3, B:89:0x01e2, B:72:0x0192, B:90:0x01e8, B:92:0x01ec, B:110:0x02af, B:112:0x02b3, B:109:0x02a9, B:94:0x01f2, B:106:0x0284, B:87:0x01c7, B:96:0x020a, B:98:0x022e, B:99:0x0248, B:101:0x024c, B:102:0x0264, B:104:0x0268, B:107:0x028a), top: B:212:0x0180, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0198 A[Catch: all -> 0x043b, TryCatch #10 {all -> 0x043b, blocks: (B:67:0x0180, B:68:0x0186, B:70:0x018e, B:73:0x0194, B:75:0x0198, B:82:0x01b9, B:83:0x01bf, B:85:0x01c3, B:89:0x01e2, B:72:0x0192, B:90:0x01e8, B:92:0x01ec, B:110:0x02af, B:112:0x02b3, B:109:0x02a9, B:94:0x01f2, B:106:0x0284, B:87:0x01c7, B:96:0x020a, B:98:0x022e, B:99:0x0248, B:101:0x024c, B:102:0x0264, B:104:0x0268, B:107:0x028a), top: B:212:0x0180, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c3 A[Catch: all -> 0x043b, TryCatch #10 {all -> 0x043b, blocks: (B:67:0x0180, B:68:0x0186, B:70:0x018e, B:73:0x0194, B:75:0x0198, B:82:0x01b9, B:83:0x01bf, B:85:0x01c3, B:89:0x01e2, B:72:0x0192, B:90:0x01e8, B:92:0x01ec, B:110:0x02af, B:112:0x02b3, B:109:0x02a9, B:94:0x01f2, B:106:0x0284, B:87:0x01c7, B:96:0x020a, B:98:0x022e, B:99:0x0248, B:101:0x024c, B:102:0x0264, B:104:0x0268, B:107:0x028a), top: B:212:0x0180, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ec A[Catch: all -> 0x043b, TryCatch #10 {all -> 0x043b, blocks: (B:67:0x0180, B:68:0x0186, B:70:0x018e, B:73:0x0194, B:75:0x0198, B:82:0x01b9, B:83:0x01bf, B:85:0x01c3, B:89:0x01e2, B:72:0x0192, B:90:0x01e8, B:92:0x01ec, B:110:0x02af, B:112:0x02b3, B:109:0x02a9, B:94:0x01f2, B:106:0x0284, B:87:0x01c7, B:96:0x020a, B:98:0x022e, B:99:0x0248, B:101:0x024c, B:102:0x0264, B:104:0x0268, B:107:0x028a), top: B:212:0x0180, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01f2 A[Catch: all -> 0x043b, TryCatch #10 {all -> 0x043b, blocks: (B:67:0x0180, B:68:0x0186, B:70:0x018e, B:73:0x0194, B:75:0x0198, B:82:0x01b9, B:83:0x01bf, B:85:0x01c3, B:89:0x01e2, B:72:0x0192, B:90:0x01e8, B:92:0x01ec, B:110:0x02af, B:112:0x02b3, B:109:0x02a9, B:94:0x01f2, B:106:0x0284, B:87:0x01c7, B:96:0x020a, B:98:0x022e, B:99:0x0248, B:101:0x024c, B:102:0x0264, B:104:0x0268, B:107:0x028a), top: B:212:0x0180, inners: #0, #2, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJI(com.bytedance.retrofit2.client.Request r26, com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo r27, java.net.HttpURLConnection r28, java.util.Map<java.lang.String, java.lang.String> r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1092
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2177941A5l.LJJIJIIJI(com.bytedance.retrofit2.client.Request, com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo, java.net.HttpURLConnection, java.util.Map):void");
    }

    public static void LJJIJLIJ(long j2, long j3, int i2, long j4, Request request, TTRequestCompressManager.CompressData compressData) throws JSONException {
        if (request.getMetrics() == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("beforeSize", j2);
            if (i2 != 0) {
                jSONObject.put("disableReason", i2);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.cro.im.BaseCronetSsCall", "recordRequestCompressInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (compressData == null) {
            request.getMetrics().requestCompressInfo = jSONObject;
            return;
        }
        try {
            if (!TextUtils.isEmpty(compressData.contentEncoding)) {
                jSONObject.put("type", compressData.contentEncoding);
                jSONObject.put("afterSize", j3);
            }
            int i3 = compressData.failedCode;
            if (i3 != 0) {
                jSONObject.put("disableReason", i3);
                if ((compressData.failedCode == TTRequestCompressManager.DisableCompress.GZIP_PREFIX_MISMATCH.getReason() || compressData.failedCode == TTRequestCompressManager.DisableCompress.ZSTD_PREFIX_MISMATCH.getReason()) && !TextUtils.isEmpty(compressData.failedPrefixData)) {
                    jSONObject.put("prefix", compressData.failedPrefixData);
                }
            }
            jSONObject.put("duration", System.currentTimeMillis() - j4);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.ht.cro.im.BaseCronetSsCall", "recordRequestCompressInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        request.getMetrics().requestCompressInfo = jSONObject;
    }
}
