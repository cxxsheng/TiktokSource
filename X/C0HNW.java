package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.impl.DefaultTTNetImpl;
import com.bytedance.apm.impl.RetrofitMonitorService;
import com.bytedance.apm.util.ListUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.retrofit2.mime.TypedString;
import com.bytedance.services.apm.api.HttpResponse;
import com.bytedance.services.apm.api.IMultipartUploader;
import com.bytedance.ttnet.utils.RetrofitUtils;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HNW, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HNW implements IMultipartUploader {
    public final String LIZ;
    public final Map<String, String> LIZIZ;
    public final Map<String, TypedOutput> LIZJ = new HashMap();

    @Override // com.bytedance.services.apm.api.IMultipartUploader
    public final HttpResponse finish() {
        int statusCode;
        String str = this.LIZ;
        Map<String, TypedOutput> map = this.LIZJ;
        Map<String, String> map2 = this.LIZIZ;
        RetrofitMonitorService retrofitMonitorService = (RetrofitMonitorService) RetrofitUtils.createSsService(str, RetrofitMonitorService.class);
        HashMap map3 = new HashMap();
        byte[] byteArray = null;
        try {
            SsResponse<TypedInput> ssResponseExecute = retrofitMonitorService.uploadFiles(str, map, DefaultTTNetImpl.convertHeaderMap(map2)).execute();
            byteArray = DefaultTTNetImpl.toByteArray(ssResponseExecute.body().in());
            List<Header> listHeaders = ssResponseExecute.headers();
            if (!ListUtils.isEmpty(listHeaders)) {
                for (Header header : listHeaders) {
                    map3.put(header.getName(), header.getValue());
                }
            }
            statusCode = ssResponseExecute.code();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.im.TTNetMultipartUploader", "uploadMultiPartFiles", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            if (th instanceof HttpResponseException) {
                statusCode = ((HttpResponseException) th).getStatusCode();
            } else {
                statusCode = 0;
            }
            if (th instanceof CronetIOException) {
                statusCode = ((CronetIOException) th).getStatusCode();
            }
        }
        return new HttpResponse(statusCode, map3, byteArray);
    }

    public C0HNW(String str, Map map) {
        this.LIZ = str;
        this.LIZIZ = map;
    }

    @Override // com.bytedance.services.apm.api.IMultipartUploader
    public final void addFormField(String str, String str2) {
        ((HashMap) this.LIZJ).put(str, new TypedString(str2));
    }

    @Override // com.bytedance.services.apm.api.IMultipartUploader
    public final void addFilePart(final String str, final String str2, String str3, final Map<String, String> map) {
        ((HashMap) this.LIZJ).put(str, new TypedOutput(str, str2, map) { // from class: X.0H1U
            public final String LIZ;
            public final Map<String, String> LIZIZ;
            public final String LIZJ;

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public final String md5Stub() {
                return null;
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput, com.bytedance.retrofit2.mime.TypedInput
            public final String mimeType() {
                return "text/plain";
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public final long length() {
                return this.LIZJ.getBytes().length;
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public final String fileName() {
                String str4 = this.LIZ;
                Map<String, String> map2 = this.LIZIZ;
                StringBuilder sb = new StringBuilder(str4);
                sb.append("\"");
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    sb.append("; ");
                    sb.append(key);
                    sb.append("=\"");
                    sb.append(value);
                    sb.append("\"");
                }
                sb.deleteCharAt(sb.length() - 1);
                return sb.toString();
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public final void writeTo(OutputStream outputStream) throws IOException {
                outputStream.write(this.LIZJ.getBytes());
            }

            {
                this.LIZ = str;
                this.LIZIZ = map;
                if (TextUtils.isEmpty(str2)) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("defaultData", "none commonParams");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.apm.im.MonitorAdditionalPart", "<i", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    return;
                }
                this.LIZJ = str2;
            }
        });
    }

    @Override // com.bytedance.services.apm.api.IMultipartUploader
    public final void addFilePart(String str, File file, String str2, final Map<String, String> map) {
        Map<String, TypedOutput> map2 = this.LIZJ;
        final TypedFile typedFile = new TypedFile(null, file);
        ((HashMap) map2).put(str, new TypedOutput(map, typedFile) { // from class: X.0HNY
            public final TypedFile LIZ;
            public final Map<String, String> LIZIZ;

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public final long length() {
                return this.LIZ.length();
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public final String md5Stub() {
                return this.LIZ.md5Stub();
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput, com.bytedance.retrofit2.mime.TypedInput
            public final String mimeType() {
                return this.LIZ.mimeType();
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public final String fileName() {
                StringBuilder sb = new StringBuilder(this.LIZ.fileName());
                sb.append("\"");
                for (Map.Entry<String, String> entry : this.LIZIZ.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    sb.append("; ");
                    sb.append(key);
                    sb.append("=\"");
                    sb.append(value);
                    sb.append("\"");
                }
                sb.deleteCharAt(sb.length() - 1);
                return sb.toString();
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public final void writeTo(OutputStream outputStream) throws IOException {
                this.LIZ.writeTo(outputStream);
            }

            {
                this.LIZIZ = map;
                this.LIZ = typedFile;
            }
        });
    }
}
