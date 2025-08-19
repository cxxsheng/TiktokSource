package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.producers.FetchState;
import com.facebook.imagepipeline.producers.NetworkFetcher;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* renamed from: X.0z8c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888630z8c implements InterfaceC1888650z8e {
    public final NetworkFetcher.Callback LIZ;
    public final FetchState LIZIZ;

    public C1888630z8c(FetchState fetchState, NetworkFetcher.Callback callback) {
        this.LIZ = callback;
        this.LIZIZ = fetchState;
    }

    public final void LIZ(String str, String str2) {
        FetchState fetchState;
        try {
            if (TextUtils.isEmpty(str) || (fetchState = this.LIZIZ) == null) {
                return;
            }
            C1884810z2S blurHashOptions = fetchState.getContext().getImageRequest().getBlurHashOptions();
            WeakReference<InterfaceC1885680z3r> listener = C787800UoZ.getListener(this.LIZIZ.getUri());
            try {
                Long.parseLong(str2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lig21.loa.FrescoCallbackAdapter", "onReceiveBlurHash", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (this.LIZIZ.getListener() != null && listener != null && listener.get() != null) {
                int i = AbstractC1891610zDQ.LIZ;
                this.LIZIZ.getUri();
                long jOnBlurHashReady = listener.get().onBlurHashReady(str, blurHashOptions);
                if (this.LIZIZ.getListener() != null) {
                    HashMap map = new HashMap(1);
                    map.put("blurhash_decode_duration", String.valueOf(jOnBlurHashReady));
                    this.LIZIZ.getListener().onProducerFinishWithSuccess(this.LIZIZ.getId(), "BlurhashProducer", map);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lig21.loa.FrescoCallbackAdapter", "onReceiveBlurHash", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
