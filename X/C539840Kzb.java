package X;

import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.ugc.aweme.effectplatform.EffectNetworkAPI;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.LinkedHashMap;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kzb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539840Kzb {
    public static void LIZ(String url, String filePath, InterfaceC539850Kzc listener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Pair<String, String> url2 = UrlUtils.parseUrl(url, linkedHashMap);
            Intrinsics.checkNotNullExpressionValue(url2, "parseUrl(...)");
            String str = (String) url2.first;
            String str2 = (String) url2.second;
            Intrinsics.checkNotNull(str);
            Throwable th = null;
            SsResponse<TypedInput> ssResponseExecute = ((EffectNetworkAPI) CreativeNetworkFactory.LIZ(str, EffectNetworkAPI.class, 1002, null)).doGet(true, UserPublishActiveness.INVALID_VALUE, str2, linkedHashMap).execute();
            InputStream inputStreamIn = ssResponseExecute.body().in();
            ssResponseExecute.body().length();
            FileOutputStream fileOutputStream = new FileOutputStream(new File(filePath));
            byte[] bArr = new byte[4096];
            while (true) {
                try {
                    try {
                        int i = inputStreamIn.read(bArr);
                        if (i != -1) {
                            listener.LIZIZ();
                            fileOutputStream.write(bArr, 0, i);
                        } else {
                            CloseableKt.closeFinally(fileOutputStream, null);
                            CloseableKt.closeFinally(inputStreamIn, null);
                            listener.onDownloadSuccess(url);
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.do.ttn7", "dow", "java/lang/Throwable", ProfileManager.VERSION);
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                th = th3;
                                CloseableKt.closeFinally(fileOutputStream, th);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            th = null;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.do.ttn7", "dow", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            th = th6;
                            th = th5;
                            CloseableKt.closeFinally(inputStreamIn, th);
                            throw th;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.do.ttn7", "dow", "java/lang/Exception", ProfileManager.VERSION);
            listener.LIZ(e, url);
        }
    }
}
