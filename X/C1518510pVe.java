package X;

import Y.ARunnableS163S0200000_31;
import com.bytedance.android.ad.bridges.utils.SifAdExecutors;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.DownloadNetworkFactory;
import com.ss.android.download.api.config.IHttpCallback;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pVe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1518510pVe implements DownloadNetworkFactory {
    public static final String LIZ;

    static {
        String simpleName = C1518510pVe.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "SifDownloadNetworkFactory::class.java.simpleName");
        LIZ = simpleName;
    }

    @Override // com.ss.android.download.api.config.DownloadNetworkFactory
    public final void execute(final String str, final String str2, final Map<String, Object> map, final IHttpCallback iHttpCallback) {
        if (str2 != null && str2.length() != 0) {
            try {
                SifAdExecutors.LIZIZ().execute(new Runnable() { // from class: X.0pVd
                    /* JADX WARN: Removed duplicated region for block: B:37:0x00f8  */
                    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instructions count: 275
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1518500pVd.run():void");
                    }
                });
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.do.dow.SifDownloadNetworkFactory", "exe", "java/lang/Exception", ProfileManager.VERSION);
                if (iHttpCallback != null) {
                    iHttpCallback.onError(e);
                    return;
                }
                return;
            }
        }
        if (iHttpCallback != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZ);
            sb.append(", url is empty");
            iHttpCallback.onError(new Throwable(StringBuilderCache.release(sb)));
        }
    }

    @Override // com.ss.android.download.api.config.DownloadNetworkFactory
    public final void postBody(String str, byte[] bArr, String str2, int i, IHttpCallback iHttpCallback) {
        if (str != null && str.length() != 0) {
            C1561650qdE c1561650qdE = new C1561650qdE(str);
            c1561650qdE.LJ = bArr;
            SifAdExecutors.LIZIZ().execute(new ARunnableS163S0200000_31(c1561650qdE, iHttpCallback, 9));
        } else if (iHttpCallback != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZ);
            sb.append(", url is empty");
            iHttpCallback.onError(new Throwable(StringBuilderCache.release(sb)));
        }
    }
}
