package X;

import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.buffer.stream.BufferOutputStream;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.net.Response;
import com.bytedance.geckox.utils.CloseableUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedInputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;

/* renamed from: X.0jdv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293000jdv implements INetWork {
    public final OkHttpClient LIZ;
    public final OkHttpClient LIZIZ;

    public C1293000jdv() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(10L, timeUnit);
        builder.readTimeout(10L, timeUnit);
        builder.writeTimeout(10L, timeUnit);
        this.LIZ = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder);
        OkHttpClient.Builder builder2 = new OkHttpClient.Builder();
        builder2.connectTimeout(10L, timeUnit);
        builder2.readTimeout(30L, timeUnit);
        builder2.writeTimeout(30L, timeUnit);
        this.LIZIZ = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder2);
    }

    public static Map LIZIZ(Headers headers) {
        if (headers == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str : headers.names()) {
            map.put(str, headers.get(str));
        }
        return map;
    }

    @Override // com.bytedance.geckox.net.INetWork
    public final Response doGet(String str) {
        String strString;
        Request.Builder builder = new Request.Builder();
        builder.get();
        builder.url(str);
        okhttp3.Response responseExecute = this.LIZ.newCall(builder.build()).execute();
        Map mapLIZIZ = LIZIZ(responseExecute.headers());
        if (responseExecute.code() == 200) {
            strString = responseExecute.body().string();
        } else {
            strString = null;
        }
        return new Response(mapLIZIZ, strString, responseExecute.code(), responseExecute.message());
    }

    @Override // com.bytedance.geckox.net.INetWork
    public final Response doPost(String str, String str2) {
        String strString;
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), str2);
        Request.Builder builder = new Request.Builder();
        builder.url(str);
        builder.post(requestBodyCreate);
        okhttp3.Response responseExecute = this.LIZ.newCall(builder.build()).execute();
        Map mapLIZIZ = LIZIZ(responseExecute.headers());
        if (responseExecute.code() == 200) {
            strString = responseExecute.body().string();
        } else {
            strString = null;
        }
        return new Response(mapLIZIZ, strString, responseExecute.code(), responseExecute.message());
    }

    @Override // com.bytedance.geckox.net.INetWork
    public final Response doPost(String str, List<Pair<String, String>> list) {
        String strString;
        FormBody.Builder builder = new FormBody.Builder();
        if (list != null) {
            for (Pair<String, String> pair : list) {
                builder.add((String) pair.first, (String) pair.second);
            }
        }
        Request.Builder builder2 = new Request.Builder();
        builder2.url(str);
        builder2.post(builder.build());
        okhttp3.Response responseExecute = this.LIZ.newCall(builder2.build()).execute();
        Map mapLIZIZ = LIZIZ(responseExecute.headers());
        if (responseExecute.code() == 200) {
            strString = responseExecute.body().string();
        } else {
            strString = null;
        }
        return new Response(mapLIZIZ, strString, responseExecute.code(), responseExecute.message());
    }

    @Override // com.bytedance.geckox.net.INetWork
    public final void downloadFile(String str, long j, BufferOutputStream bufferOutputStream) throws Throwable {
        BufferedInputStream bufferedInputStream = null;
        int i = 0;
        try {
            try {
                Request.Builder builder = new Request.Builder();
                builder.get();
                builder.url(str);
                okhttp3.Response responseExecute = this.LIZIZ.newCall(builder.build()).execute();
                int iCode = responseExecute.code();
                try {
                    if (iCode == 200) {
                        BufferedInputStream bufferedInputStream2 = new BufferedInputStream(responseExecute.body().byteStream());
                        try {
                            byte[] bArr = new byte[2048];
                            while (true) {
                                int i2 = bufferedInputStream2.read(bArr, 0, 2048);
                                if (i2 != -1) {
                                    bufferOutputStream.write(bArr, 0, i2);
                                } else {
                                    CloseableUtils.close(bufferedInputStream2);
                                    return;
                                }
                            }
                        } catch (Exception e) {
                            e = e;
                            i = iCode;
                            CatcherTrace.reportThrowable(e, "c.b.gec5.ne.DefaultNetWork", "dowfi", "java/lang/Exception", ProfileManager.VERSION);
                            throw new RuntimeException("downloadFile failed, code: " + i + ", caused by:" + e.getMessage(), e);
                        } catch (Throwable th) {
                            th = th;
                            bufferedInputStream = bufferedInputStream2;
                            CloseableUtils.close(bufferedInputStream);
                            throw th;
                        }
                    } else {
                        throw new RuntimeException("response code error: " + iCode);
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
