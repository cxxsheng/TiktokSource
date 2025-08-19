package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* renamed from: X.0HQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445170HQy implements InterfaceC445180HQz {
    public static boolean LIZ(String str, String str2) throws IOException {
        FileOutputStream fileOutputStream;
        HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(20000);
        httpURLConnection.setUseCaches(true);
        int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection);
        if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode < 300) {
            InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
            if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream == null) {
                return false;
            }
            if (httpURLConnection.getHeaderFieldInt("Content-Length", -1) != 0) {
                try {
                    File file = new File(str2);
                    if (!file.exists() && !file.createNewFile()) {
                        IOUtils.close(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                        return false;
                    }
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[2048];
                        while (true) {
                            int i = inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.read(bArr);
                            if (i != -1) {
                                fileOutputStream.write(bArr, 0, i);
                            } else {
                                fileOutputStream.flush();
                                fileOutputStream.close();
                                IOUtils.close(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                                IOUtils.close(fileOutputStream);
                                return true;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.pus.sound.UrlConnectionSoundDownloader", "downloadInternal", "java/lang/Throwable", ProfileManager.VERSION);
                            return false;
                        } finally {
                            IOUtils.close(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                            if (fileOutputStream != null) {
                                IOUtils.close(fileOutputStream);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = null;
                }
            } else {
                IOUtils.close(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                throw new IOException("Received response with 0 content-length header.");
            }
        } else {
            httpURLConnection.disconnect();
            throw new IOException(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode + " " + httpURLConnection.getResponseMessage());
        }
    }
}
