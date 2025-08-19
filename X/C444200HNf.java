package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.HttpResponse;
import com.bytedance.services.apm.api.IMultipartUploader;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;

/* renamed from: X.0HNf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444200HNf implements IMultipartUploader {
    public final String LIZ;
    public final HttpURLConnection LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final Map<String, String> LJ;
    public final DataOutputStream LJFF;
    public final GZIPOutputStream LJI;

    @Override // com.bytedance.services.apm.api.IMultipartUploader
    public final HttpResponse finish() throws IOException {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\r\n--");
        sb.append(this.LIZ);
        sb.append("--");
        sb.append("\r\n");
        byte[] bytes = StringBuilderCache.release(sb).getBytes();
        if (this.LIZLLL) {
            this.LJI.write(bytes);
            this.LJI.finish();
            this.LJI.close();
        } else {
            this.LJFF.write(bytes);
            this.LJFF.flush();
            this.LJFF.close();
        }
        int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(this.LIZIZ);
        if (200 == iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(this.LIZIZ)));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                arrayList.add(line);
            }
            bufferedReader.close();
            this.LIZIZ.disconnect();
            StringBuilder sb2 = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb2.append((String) it.next());
            }
            return new HttpResponse(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode, sb2.toString().getBytes());
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("A non-OK status ");
        sb3.append(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
        sb3.append(" is returned by server");
        throw new IOException(StringBuilderCache.release(sb3));
    }

    @Override // com.bytedance.services.apm.api.IMultipartUploader
    public final void addFormField(String str, String str2) {
        StringBuilder sb = new StringBuilder(100);
        sb.append("--");
        sb.append(this.LIZ);
        sb.append("\r\nContent-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"\r\nContent-Type: text/plain; charset=");
        sb.append(this.LIZJ);
        sb.append("\r\n\r\n");
        sb.append(str2);
        sb.append("\r\n");
        try {
            if (this.LIZLLL) {
                this.LJI.write(sb.toString().getBytes());
            } else {
                this.LJFF.write(sb.toString().getBytes());
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.ne.MultipartUtility", "afor4fie", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C444200HNf(String str, String str2, Map map, boolean z) throws ProtocolException, JSONException {
        this.LIZJ = str2;
        this.LIZLLL = z;
        this.LJ = map;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AAA");
        sb.append(System.currentTimeMillis());
        sb.append("AAA");
        this.LIZ = StringBuilderCache.release(sb);
        HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
        this.LIZIZ = httpURLConnection;
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setRequestMethod("POST");
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(this.LIZIZ, (String) entry.getKey(), (String) entry.getValue());
            }
        }
        HttpURLConnection httpURLConnection2 = this.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("multipart/form-data; boundary=");
        sb2.append(this.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection2, "Content-Type", StringBuilderCache.release(sb2));
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(this.LIZIZ, "Content-Encoding", "gzip");
            this.LJI = new GZIPOutputStream(this.LIZIZ.getOutputStream());
        } else {
            this.LJFF = new DataOutputStream(this.LIZIZ.getOutputStream());
        }
    }

    @Override // com.bytedance.services.apm.api.IMultipartUploader
    public final void addFilePart(String str, String str2, String str3, Map<String, String> map) throws IOException {
        StringBuilder sb = new StringBuilder(100);
        sb.append("--");
        sb.append(this.LIZ);
        sb.append("\r\nContent-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"; filename=\"");
        sb.append(str);
        sb.append("\"");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append("; ");
            sb.append(entry.getKey());
            sb.append("=\"");
            sb.append(entry.getValue());
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append("\r\nContent-Type: ");
            sb.append(str3);
            sb.append("\r\n");
        }
        sb.append("\r\n");
        if (this.LIZLLL) {
            this.LJI.write(sb.toString().getBytes());
        } else {
            this.LJFF.write(sb.toString().getBytes());
        }
        if (str2 == null) {
            str2 = "";
        }
        if (this.LIZLLL) {
            this.LJI.write(str2.getBytes());
        } else {
            this.LJFF.write(str2.getBytes());
        }
        if (this.LIZLLL) {
            this.LJI.write("\r\n".getBytes());
        } else {
            this.LJFF.write("\r\n".getBytes());
            this.LJFF.flush();
        }
    }

    @Override // com.bytedance.services.apm.api.IMultipartUploader
    public final void addFilePart(String str, File file, String str2, Map<String, String> map) throws IOException {
        FileInputStream fileInputStream;
        String name = file.getName();
        StringBuilder sb = new StringBuilder(100);
        sb.append("--");
        sb.append(this.LIZ);
        sb.append("\r\nContent-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"; filename=\"");
        sb.append(name);
        sb.append("\"");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append("; ");
            sb.append(entry.getKey());
            sb.append("=\"");
            sb.append(entry.getValue());
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append("\r\nContent-Type: ");
            sb.append(str2);
            sb.append("\r\n");
        }
        sb.append("\r\nContent-Transfer-Encoding: binary\r\n\r\n");
        if (this.LIZLLL) {
            this.LJI.write(sb.toString().getBytes());
        } else {
            this.LJFF.write(sb.toString().getBytes());
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        } else if (this.LIZLLL) {
                            this.LJI.write(bArr, 0, i);
                        } else {
                            this.LJFF.write(bArr, 0, i);
                        }
                    }
                    fileInputStream.close();
                    if (this.LIZLLL) {
                        this.LJI.write("\r\n".getBytes());
                    } else {
                        this.LJFF.write("\r\n".getBytes());
                        this.LJFF.flush();
                    }
                } catch (IOException e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.b.apm.ne.MultipartUtility", "addFilePart", "java/io/IOException", ProfileManager.VERSION);
                    throw e;
                }
            } catch (Throwable th) {
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            fileInputStream = null;
        }
    }
}
