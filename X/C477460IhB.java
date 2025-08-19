package X;

import Y.ACallableS3S1000000_11;
import android.webkit.WebResourceResponse;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.autotest.contextservice.AutoTestManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.report.TimeLogger;
import com.minigame.merge.miniapp.util.MimeTypeUtil;
import com.tt.miniapphost.AppBrandLogger;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0IhB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477460IhB extends AbstractC477520IhH {
    public final BdpAppContext LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C477460IhB(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
    }

    @Override // X.AbstractC477520IhH
    public final boolean LIZ(String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        C483410Iqm.LIZ().getClass();
        return StringsKt__StringsJVMKt.startsWith$default(urlString, "https://tmaservice.developer.toutiao.com", false, 2, null);
    }

    @Override // X.AbstractC477520IhH
    public final WebResourceResponse LIZIZ(String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        try {
            StringBuilder sb = StringBuilderCache.get();
            C483410Iqm.LIZ().getClass();
            sb.append("https://tmaservice.developer.toutiao.com");
            sb.append('/');
            String strRelease = StringBuilderCache.release(sb);
            String realUrl = URI.create(strRelease).relativize(URI.create(urlString)).getPath();
            AppBrandLogger.i("AppbrandWebviewClient", urlString, strRelease, realUrl);
            String strLIZ = MimeTypeUtil.LIZ(realUrl);
            Intrinsics.checkNotNullExpressionValue(realUrl, "realUrl");
            return new WebResourceResponse(strLIZ, "UTF-8", LIZJ(realUrl));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.v.web8.int2.str51", "ointre", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("AppbrandWebviewClient", e);
            ((TimeLogger) this.LIZ.getService(TimeLogger.class)).logTimeDuration("AppbrandWebviewClient_illegalUrl", urlString);
            return new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(new byte[0]));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InputStream LIZJ(final String str) {
        final boolean z;
        ByteArrayInputStream byteArrayInputStream;
        ByteArrayInputStream byteArrayInputStream2 = null;
        if (!StringsKt__StringsJVMKt.endsWith$default(str, ".json", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(str, ".js", false, 2, null)) {
            z = false;
        } else {
            z = true;
        }
        final MpTimeLineReporterService mpTimeLineReporterService = (MpTimeLineReporterService) this.LIZ.getService(MpTimeLineReporterService.class);
        if (z) {
            ((TimeLogger) this.LIZ.getService(TimeLogger.class)).logTimeDuration("AppbrandWebviewClient_beforeGetStream", str);
        }
        byte[] orThrow = ((PkgSources) this.LIZ.getService(PkgSources.class)).loadPkgFileData(str).getOrThrow();
        if (orThrow != null) {
            byteArrayInputStream2 = new ByteArrayInputStream(orThrow);
        }
        if (byteArrayInputStream2 != null) {
            if (z) {
                ((TimeLogger) this.LIZ.getService(TimeLogger.class)).logTimeDuration("AppbrandWebviewClient_stream_open", str);
                mpTimeLineReporterService.addPoint("get_file_content_from_ttpkg_begin", new ACallableS3S1000000_11(str, 7));
            }
            C492360JCl c492360JCl = new C492360JCl() { // from class: X.0IhC
                @Override // X.C492360JCl, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public final void close() throws IOException {
                    super.close();
                    AppBrandLogger.i("AppbrandWebviewClient", "stream_close", str);
                    AutoTestManager.addEventWithValue$default((AutoTestManager) this.LIZ.getService(AutoTestManager.class), "stopReadFrame", str, 0L, 4, null);
                    if (z) {
                        ((TimeLogger) this.LIZ.getService(TimeLogger.class)).logTimeDuration("AppbrandWebviewClient_stream_close", str);
                        mpTimeLineReporterService.addPoint("get_file_content_from_ttpkg_end", new ACallableS3S1000000_11(str, 8));
                    }
                }
            };
            c492360JCl.a = byteArrayInputStream2;
            synchronized (c492360JCl) {
                c492360JCl.notifyAll();
            }
            byteArrayInputStream = c492360JCl;
        } else {
            ((TimeLogger) this.LIZ.getService(TimeLogger.class)).logTimeDuration("AppbrandWebviewClientinterceptLoader_originStream_is_null", str);
            byteArrayInputStream = new ByteArrayInputStream(new byte[0]);
        }
        AutoTestManager.addEventWithValue$default((AutoTestManager) this.LIZ.getService(AutoTestManager.class), "startReadFrame", str, 0L, 4, null);
        return byteArrayInputStream;
    }
}
