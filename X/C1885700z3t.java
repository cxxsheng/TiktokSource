package X;

import Y.ARunnableS10S0200100_22;
import Y.ARunnableS82S0300000_22;
import android.net.Uri;
import android.os.SystemClock;
import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;

/* renamed from: X.0z3t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1885700z3t extends BaseRequestListener {
    public static final TokenCert LIZLLL = TokenCert.with("bpea-live_imagenetworkrequestmonitor_get_network_type");
    public static ExecutorService LJ = null;
    public int LIZIZ;
    public final RenamedArrayMap LIZ = new RenamedArrayMap();
    public long LIZJ = -1;

    public static void LIZIZ() {
        if (LJ == null) {
            synchronized (C1885700z3t.class) {
                if (LJ == null) {
                    LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1, new ThreadFactory() { // from class: X.0z3u
                        @Override // java.util.concurrent.ThreadFactory
                        public final Thread newThread(Runnable runnable) {
                            return new TransmitThread(runnable, "image-net-requests-monitor");
                        }
                    });
                }
            }
        }
    }

    public final void LIZJ(ImageRequestBuilder imageRequestBuilder) {
        this.LIZIZ++;
        imageRequestBuilder.setRequestListener(this);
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
        if (list != null && list.contains("NetworkFetchProducer")) {
            Uri sourceUri = imageRequest.getSourceUri();
            long j = -1;
            if (this.LIZJ > 0) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZJ;
                this.LIZJ = -1L;
                j = jElapsedRealtime;
            }
            LIZIZ();
            InterfaceC936920aNb interfaceC936920aNbLJIIIZ = C936980aNh.LJIIIZ();
            if (interfaceC936920aNbLJIIIZ == null) {
                return;
            }
            LJ.submit(new ARunnableS10S0200100_22(sourceUri, interfaceC936920aNbLJIIIZ, j, 0));
        }
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z) {
        super.onRequestStart(imageRequest, obj, str, z);
        this.LIZ.put(str, new LinkedList());
        if (this.LIZJ == -1) {
            this.LIZJ = SystemClock.elapsedRealtime();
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
            InterfaceC936920aNb interfaceC936920aNbLJIIIZ = C936980aNh.LJIIIZ();
            if (interfaceC936920aNbLJIIIZ == null) {
                return;
            }
            LJ.submit(new ARunnableS82S0300000_22(th, imageRequest, interfaceC936920aNbLJIIIZ, 1));
        }
    }
}
