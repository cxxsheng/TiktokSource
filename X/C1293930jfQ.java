package X;

import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.ies.android.base.runtime.depend.IMonitorDepend;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.INetworkApi;
import com.bytedance.ttnet.utils.RetrofitUtils;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0jfQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293930jfQ {
    public static boolean LIZ(String str, String localPath) throws Throwable {
        Closeable closeable;
        FileOutputStream fileOutputStream;
        InputStream inputStreamIn;
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        boolean z = true;
        if (str == null || str.length() == 0 || localPath.length() == 0) {
            return false;
        }
        File file = new File(localPath);
        if (file.exists()) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(localPath);
        sb.append(".tmp");
        File file2 = new File(StringBuilderCache.release(sb));
        InputStream inputStream = null;
        try {
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Pair<String, String> url = UrlUtils.parseUrl(str, linkedHashMap);
                SsResponse<TypedInput> ssResponseExecute = ((INetworkApi) RetrofitUtils.createSsService((String) url.first, INetworkApi.class)).downloadFile(false, -1, (String) url.second, linkedHashMap).execute();
                if (!ssResponseExecute.isSuccessful()) {
                    IOUtils.close((Closeable) null);
                    IOUtils.close((Closeable) null);
                    return false;
                }
                inputStreamIn = ssResponseExecute.body().in();
                try {
                    fileOutputStream = new FileOutputStream(file2);
                    try {
                        byte[] bArr = new byte[4096];
                        new Ref.IntRef();
                        while (true) {
                            int i = inputStreamIn.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i);
                        }
                        fileOutputStream.flush();
                        if (!file2.renameTo(file)) {
                            if (file2.exists()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                            }
                            z = false;
                        }
                        IOUtils.close(inputStreamIn);
                        IOUtils.close(fileOutputStream);
                        return z;
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.pre1.do.SplashAdDownloadUtil", "dowfi", "java/lang/Exception", ProfileManager.VERSION);
                        if (file2.exists()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        }
                        IMonitorDepend iMonitorDepend = C1544500qBZ.LIZJ;
                        if (iMonitorDepend != null) {
                            iMonitorDepend.ensureNotReachHere(e, "splash inner downloadFile", null);
                        }
                        IOUtils.close(inputStreamIn);
                        IOUtils.close(fileOutputStream);
                        return false;
                    }
                } catch (Exception e2) {
                    e = e2;
                    fileOutputStream = null;
                } catch (Throwable th) {
                    th = th;
                    closeable = null;
                    inputStream = inputStreamIn;
                    IOUtils.close(inputStream);
                    IOUtils.close(closeable);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
            fileOutputStream = null;
            inputStreamIn = null;
        } catch (Throwable th3) {
            th = th3;
            closeable = null;
            IOUtils.close(inputStream);
            IOUtils.close(closeable);
            throw th;
        }
    }
}
