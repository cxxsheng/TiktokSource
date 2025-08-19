package X;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.falconx.statistic.InterceptorModel;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.logger.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* renamed from: X.0qSB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554800qSB implements InterfaceC1510450pIe {
    public final C1540590q5G LIZ;
    public final List<InterfaceC1540550q5C> LIZIZ = new ArrayList();
    public final TransmitHandler LIZJ;

    public C1554800qSB(C1540590q5G c1540590q5G) {
        String lowerCase;
        this.LIZ = c1540590q5G;
        TransmitHandler transmitHandler = new TransmitHandler(c1540590q5G.LIZ.getMainLooper());
        QmiHandler.setName2(transmitHandler, "FalconRequestIntercept_<init>_mHandler");
        this.LIZJ = transmitHandler;
        for (Uri uri : c1540590q5G.LIZLLL) {
            String scheme = uri.getScheme();
            if (scheme == null) {
                lowerCase = "";
            } else {
                lowerCase = scheme.toLowerCase();
            }
            if (!"".equals(lowerCase) && !"file".equals(lowerCase)) {
                if ("asset".equals(lowerCase)) {
                    String path = uri.getPath();
                    path = path.startsWith("/") ? path.substring(1) : path;
                    final Context context = c1540590q5G.LIZ;
                    final File file = new File(path);
                    ((ArrayList) this.LIZIZ).add(new InterfaceC1540550q5C(context, file) { // from class: X.0j2D
                        public final File LIZ;
                        public final AssetManager LIZIZ;
                        public final AtomicBoolean LIZJ = new AtomicBoolean(false);

                        @Override // X.InterfaceC1540550q5C
                        public final Map<String, Long> getChannelVersion() {
                            return Collections.emptyMap();
                        }

                        @Override // X.InterfaceC1540550q5C
                        public final void release() {
                            this.LIZJ.getAndSet(true);
                        }

                        @Override // X.InterfaceC1540550q5C
                        public final String LIZIZ() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("asset:///");
                            sb.append(this.LIZ);
                            return StringBuilderCache.release(sb);
                        }

                        @Override // X.InterfaceC1540550q5C
                        public final InputStream LIZ(String str) {
                            if (!this.LIZJ.get()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("AssetResLoader ready to load, file:");
                                sb.append(str);
                                GeckoLogger.LIZIZ("WebOffline-falcon", StringBuilderCache.release(sb));
                                return this.LIZIZ.open(new File(this.LIZ, str).getPath());
                            }
                            throw new RuntimeException("released!");
                        }

                        {
                            this.LIZ = file;
                            this.LIZIZ = context.getAssets();
                        }
                    });
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unknown scheme:");
                    sb.append(uri);
                    String strRelease = StringBuilderCache.release(sb);
                    CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) GeckoLogger.LIZ;
                    if (copyOnWriteArrayList.size() == 0) {
                        GeckoLogger.LIZIZ.w("WebOffline-falcon", strRelease);
                    } else {
                        Iterator it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            ((Logger) it.next()).w("WebOffline-falcon", strRelease);
                        }
                    }
                }
            } else {
                ((ArrayList) this.LIZIZ).add(new C1540650q5M(c1540590q5G.LIZ, new File(uri.getPath()), c1540590q5G.LIZIZ));
            }
        }
    }

    @Override // X.InterfaceC1510450pIe
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        try {
            List<Pattern> list = this.LIZ.LIZJ;
            if (list == null || list.isEmpty() || TextUtils.isEmpty(str)) {
                return null;
            }
            InterceptorModel interceptorModel = new InterceptorModel();
            interceptorModel.url = str;
            WebResourceResponse webResourceResponseLIZ = LIZ(webView, str, interceptorModel);
            if (webResourceResponseLIZ == null && interceptorModel.offlineRule != null) {
                this.LIZJ.post(new RunnableC1554850qSG(webView, interceptorModel));
            }
            return webResourceResponseLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.falconx.FalconRequestIntercept", "shointre", "java/lang/Exception", ProfileManager.VERSION);
            GeckoLogger.LJI("WebOffline-falcon", "shouldInterceptRequest:", e);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010c A[EDGE_INSN: B:100:0x010c->B:34:0x010c BREAK  A[LOOP:1: B:17:0x008e->B:21:0x00ad], EDGE_INSN: B:34:0x010c->B:36:0x011d BREAK  A[LOOP:2: B:23:0x00b7->B:33:0x0104], PHI: r3
      0x010c: PHI (r3v2 ??) = (r3v12 boolean), (r3v13 boolean), (r3v15 boolean), (r3v9 boolean), (r3v1 boolean) binds: [B:11:0x0050, B:13:0x005c, B:15:0x0075, B:101:0x010c, B:100:0x010c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011f A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.webkit.WebResourceResponse LIZ(final android.webkit.WebView r20, java.lang.String r21, final com.bytedance.falconx.statistic.InterceptorModel r22) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1554800qSB.LIZ(android.webkit.WebView, java.lang.String, com.bytedance.falconx.statistic.InterceptorModel):android.webkit.WebResourceResponse");
    }
}
