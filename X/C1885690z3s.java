package X;

import Y.ARunnableS160S0200000_27;
import android.net.Uri;
import android.text.TextUtils;
import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0z3s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1885690z3s extends BaseRequestListener {
    public static ExecutorService LIZLLL;
    public int LIZIZ;
    public final RenamedArrayMap LIZ = new RenamedArrayMap();
    public long LIZJ = -1;

    public static void LIZIZ() {
        if (LIZLLL == null) {
            synchronized (C1885690z3s.class) {
                if (LIZLLL == null) {
                    LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1, new ThreadFactory() { // from class: X.0z3v
                        @Override // java.util.concurrent.ThreadFactory
                        public final Thread newThread(Runnable runnable) {
                            return new TransmitThread(runnable, "image-net-requests-monitor");
                        }
                    });
                }
            }
        }
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestCancellation(String str) {
        super.onRequestCancellation(str);
        this.LIZ.remove(str);
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    public final void onProducerFinishWithSuccess(String str, String str2, Map<String, String> map) {
        super.onProducerFinishWithSuccess(str, str2, map);
        List list = (List) this.LIZ.get(str);
        if (list != null) {
            list.add(str2);
        }
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
        super.onRequestSuccess(imageRequest, str, z);
        List list = (List) this.LIZ.remove(str);
        if (list != null) {
            final boolean zContains = list.contains("NetworkFetchProducer");
            final Uri sourceUri = imageRequest.getSourceUri();
            final long j = -1;
            if (this.LIZJ > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZJ;
                this.LIZJ = -1L;
                j = jCurrentTimeMillis;
            }
            LIZIZ();
            LIZLLL.submit(new Runnable() { // from class: X.0csH
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    String string;
                    Uri uri = sourceUri;
                    long j2 = j;
                    boolean z2 = zContains;
                    if (uri != null) {
                        string = uri.toString();
                    } else {
                        string = null;
                    }
                    if (!TextUtils.isEmpty(string)) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("url", string);
                            jSONObject.put("fromNetwork", z2);
                            jSONObject.put("url_convert", false);
                            if (!TextUtils.isEmpty("")) {
                                jSONObject.put("caller_id", "");
                            }
                            jSONObject.put("duration", j2);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ImageMonitorHelper", "monitorSuccess", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        TerminalMonitor.monitorStatusRate("aweme_image_load_error_rate", 0, jSONObject);
                        if (j2 > 0) {
                            TerminalMonitor.monitorDirectOnTimer("aweme_image_load", "load_time", j2);
                        }
                    }
                }
            });
        }
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z) {
        super.onRequestFailure(imageRequest, str, th, z);
        this.LIZ.remove(str);
        int i = this.LIZIZ - 1;
        this.LIZIZ = i;
        if (i == 0) {
            LIZIZ();
            LIZLLL.submit(new ARunnableS160S0200000_27(imageRequest, th, 7));
        }
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z) {
        super.onRequestStart(imageRequest, obj, str, z);
        this.LIZ.put(str, new LinkedList());
        if (this.LIZJ == -1) {
            this.LIZJ = System.currentTimeMillis();
        }
    }
}
