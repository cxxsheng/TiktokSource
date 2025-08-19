package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.upload.CrashUploader;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.frameworks.core.encrypt.TTEncryptUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import javax.net.ssl.SSLContext;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iwN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1266000iwN {
    public final String LIZ;
    public final HttpURLConnection LIZIZ;
    public final C1264420itp LIZJ;
    public final C1266010iwO LIZLLL;
    public final InterfaceC1264810iuS LJ;

    public final C0IPV LJI() {
        JSONObject jSONObject;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHeaderFields:");
        sb.append(this.LIZIZ.getHeaderFields());
        StringBuilderCache.release(sb);
        C1264610iu8.LIZ();
        int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(this.LIZIZ);
        C0IPV c0ipv = new C0IPV(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
        if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode == 200) {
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
        } else {
            c0ipv.LIZ = 207;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb2.append((String) it.next());
        }
        try {
            jSONObject = new JSONObject(sb2.toString());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.up.HttpMultipart", "gres1", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
            c0ipv.LIZ = 207;
        }
        c0ipv.LIZIZ(jSONObject);
        try {
            C1265320ivH.LJIJI(this.LIZIZ.getURL(), c0ipv);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.up.HttpMultipart", "gres1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        c0ipv.LIZLLL = sb2.toString().getBytes();
        return c0ipv;
    }

    public final void LIZ(File file) {
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[8192];
        while (true) {
            int i = fileInputStream.read(bArr);
            if (i != -1) {
                this.LIZLLL.LIZ.write(bArr, 0, i);
            } else {
                fileInputStream.close();
                this.LIZLLL.LIZ.write("\r\n".getBytes());
                return;
            }
        }
    }

    public final void LIZIZ(File file) {
        long j = this.LIZLLL.LIZIZ.a;
        LIZLLL("file", null);
        LIZ(file);
        C1264420itp c1264420itp = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file");
        sb.append("_size");
        C1265410ivQ.LIZ(c1264420itp.LIZIZ, StringBuilderCache.release(sb), Long.valueOf(this.LIZLLL.LIZIZ.a - j));
    }

    public final void LJFF(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\r\n--");
        sb.append(this.LIZ);
        sb.append("--");
        sb.append("\r\n");
        this.LIZLLL.LIZ.write(StringBuilderCache.release(sb).getBytes());
        C1266010iwO c1266010iwO = this.LIZLLL;
        if (c1266010iwO.LIZJ) {
            C1266020iwP c1266020iwP = (C1266020iwP) c1266010iwO.LIZ;
            c1266020iwP.LIZIZ();
            c1266020iwP.LIZ();
        } else {
            C1266320iwt c1266320iwt = (C1266320iwt) c1266010iwO.LIZ;
            c1266320iwt.flush();
            c1266320iwt.LIZ();
        }
        C1265410ivQ.LIZ(this.LIZJ.LIZ, "data_type", str);
        C1265410ivQ.LIZ(this.LIZJ.LIZIZ, "total_size", Long.valueOf(this.LIZLLL.LIZIZ.a));
        this.LIZJ.LIZ();
    }

    public final void LIZJ(List list) {
        ZipOutputStream zipOutputStream;
        File[] fileArrListFiles;
        long j = this.LIZLLL.LIZIZ.a;
        ZipOutputStream zipOutputStream2 = null;
        LIZLLL("file", null);
        OutputStream outputStream = this.LIZLLL.LIZ;
        if (list.size() != 0) {
            try {
                zipOutputStream = new ZipOutputStream(outputStream);
            } catch (Throwable th) {
                th = th;
            }
            try {
                zipOutputStream.putNextEntry(new ZipEntry("/"));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    File file = (File) it.next();
                    if (file != null && file.exists()) {
                        if (file.isDirectory()) {
                            fileArrListFiles = file.listFiles();
                            if (fileArrListFiles == null) {
                            }
                        } else {
                            fileArrListFiles = new File[]{file};
                        }
                        for (File file2 : fileArrListFiles) {
                            FileUtils.LJIIIZ(file2, zipOutputStream, file2.getName());
                        }
                    }
                }
                C1265480ivX.LIZ(zipOutputStream);
            } catch (Throwable th2) {
                th = th2;
                zipOutputStream2 = zipOutputStream;
                C1265480ivX.LIZ(zipOutputStream2);
                throw th;
            }
        }
        this.LIZLLL.LIZ.write("\r\n".getBytes());
        C1264420itp c1264420itp = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file");
        sb.append("_size");
        C1265410ivQ.LIZ(c1264420itp.LIZIZ, StringBuilderCache.release(sb), Long.valueOf(this.LIZLLL.LIZIZ.a - j));
    }

    public final void LIZLLL(String str, Map<String, String> map) {
        StringBuilder sb = new StringBuilder("--");
        sb.append(this.LIZ);
        sb.append("\r\nContent-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"; filename=\"");
        sb.append(str);
        sb.append("\"");
        if (map != null) {
            for (Map.Entry entry : ((HashMap) map).entrySet()) {
                sb.append("; ");
                sb.append((String) entry.getKey());
                sb.append("=\"");
                sb.append((String) entry.getValue());
                sb.append("\"");
            }
        }
        sb.append("\r\nContent-Transfer-Encoding: binary\r\n\r\n");
        C1266010iwO c1266010iwO = this.LIZLLL;
        c1266010iwO.LIZ.write(sb.toString().getBytes());
    }

    public C1266000iwN(String str, boolean z) throws ProtocolException, JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AAA");
        sb.append(System.currentTimeMillis());
        sb.append("AAA");
        this.LIZ = StringBuilderCache.release(sb);
        try {
            SSLContext.getInstance("TLS").init(null, null, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.up.HttpMultipart", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
        HttpURLConnection urlConnection = CrashUploader.getUrlConnection(new URL(str));
        this.LIZIZ = urlConnection;
        urlConnection.setUseCaches(false);
        urlConnection.setDoOutput(true);
        urlConnection.setDoInput(true);
        urlConnection.setRequestMethod("POST");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("multipart/form-data; boundary=");
        sb2.append(this.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(urlConnection, "Content-Type", StringBuilderCache.release(sb2));
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(urlConnection, "Content-Encoding", "gzip");
        }
        this.LIZLLL = new C1266010iwO(this.LIZIZ.getOutputStream(), z);
        this.LJ = C1264610iu8.LIZLLL;
        this.LIZJ = new C1264420itp("crash_upload_size");
    }

    public final void LJ(String str, String str2, boolean z) {
        long j = this.LIZLLL.LIZIZ.a;
        try {
            this.LIZLLL.LIZ.write(O.C("--", this.LIZ, "\r\nContent-Disposition: form-data; name=\"", str, "\"\r\nContent-Type: text/plain; charset=UTF-8\r\n\r\n").getBytes());
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.up.HttpMultipart", "afor4fie", "java/io/IOException", ProfileManager.VERSION);
        }
        byte[] bytes = str2.getBytes();
        if (z) {
            try {
                bytes = TTEncryptUtils.encrypt(bytes, bytes.length);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.up.HttpMultipart", "afor4fie", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            this.LIZLLL.LIZ.write(bytes);
            this.LIZLLL.LIZ.write("\r\n".getBytes());
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cr.up.HttpMultipart", "afor4fie", "java/io/IOException", ProfileManager.VERSION);
        }
        C1265410ivQ.LIZ(this.LIZJ.LIZIZ, str.concat("_size"), Long.valueOf(this.LIZLLL.LIZIZ.a - j));
    }
}
