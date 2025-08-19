package X;

import com.facebook.common.logging.FLog;
import com.facebook.imagepipeline.listener.AbsDiskWriteReadListener;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.producers.ProducerListener;
import com.facebook.imagepipeline.request.ImageRequest;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0z2y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1885130z2y extends BaseRequestListener {
    public final List<RequestListener> LIZ;

    public void addRequestListener(RequestListener requestListener) {
        this.LIZ.add(requestListener);
    }

    public C1885130z2y(RequestListener... requestListenerArr) {
        this.LIZ = new ArrayList(requestListenerArr.length);
        for (RequestListener requestListener : requestListenerArr) {
            if (requestListener != null) {
                this.LIZ.add(requestListener);
            }
        }
    }

    public C1885130z2y(Set<RequestListener> set) {
        this.LIZ = new ArrayList(set.size());
        for (RequestListener requestListener : set) {
            if (requestListener != null) {
                this.LIZ.add(requestListener);
            }
        }
    }

    public byte[] decrypt(InputStream inputStream) {
        int size = ((ArrayList) this.LIZ).size();
        for (int i = 0; i < size; i++) {
            if (((ArrayList) this.LIZ).get(i) instanceof AbsDiskWriteReadListener) {
                return ((AbsDiskWriteReadListener) ((ArrayList) this.LIZ).get(i)).decrypt(inputStream);
            }
        }
        return null;
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
    public void onRequestCancellation(String str) {
        int size = ((ArrayList) this.LIZ).size();
        for (int i = 0; i < size; i++) {
            try {
                ((RequestListener) ((ArrayList) this.LIZ).get(i)).onRequestCancellation(str);
            } catch (Exception e) {
                LIZIZ("InternalListener exception in onRequestCancellation", e);
            }
        }
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    public boolean requiresExtraMap(String str) {
        int size = ((ArrayList) this.LIZ).size();
        for (int i = 0; i < size; i++) {
            if (((ProducerListener) ((ArrayList) this.LIZ).get(i)).requiresExtraMap(str)) {
                return true;
            }
        }
        return false;
    }

    public final void LIZIZ(String str, Throwable th) {
        FLog.e("ForwardingRequestListener", str, th);
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    public void onProducerStart(String str, String str2) {
        int size = ((ArrayList) this.LIZ).size();
        for (int i = 0; i < size; i++) {
            try {
                ((ProducerListener) ((ArrayList) this.LIZ).get(i)).onProducerStart(str, str2);
            } catch (Exception e) {
                LIZIZ("InternalListener exception in onProducerStart", e);
            }
        }
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    public void onProducerEvent(String str, String str2, String str3) {
        int size = ((ArrayList) this.LIZ).size();
        for (int i = 0; i < size; i++) {
            try {
                ((ProducerListener) ((ArrayList) this.LIZ).get(i)).onProducerEvent(str, str2, str3);
            } catch (Exception e) {
                LIZIZ("InternalListener exception in onIntermediateChunkStart", e);
            }
        }
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    public void onProducerFinishWithCancellation(String str, String str2, Map<String, String> map) {
        int size = ((ArrayList) this.LIZ).size();
        for (int i = 0; i < size; i++) {
            try {
                ((ProducerListener) ((ArrayList) this.LIZ).get(i)).onProducerFinishWithCancellation(str, str2, map);
            } catch (Exception e) {
                LIZIZ("InternalListener exception in onProducerFinishWithCancellation", e);
            }
        }
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    public void onProducerFinishWithSuccess(String str, String str2, Map<String, String> map) {
        int size = ((ArrayList) this.LIZ).size();
        for (int i = 0; i < size; i++) {
            try {
                ((ProducerListener) ((ArrayList) this.LIZ).get(i)).onProducerFinishWithSuccess(str, str2, map);
            } catch (Exception e) {
                LIZIZ("InternalListener exception in onProducerFinishWithSuccess", e);
            }
        }
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener
    public void onRequestIntermediateResult(ImageRequest imageRequest, String str, boolean z) {
        int size = ((ArrayList) this.LIZ).size();
        for (int i = 0; i < size; i++) {
            RequestListener requestListener = (RequestListener) ((ArrayList) this.LIZ).get(i);
            try {
                if (requestListener instanceof BaseRequestListener) {
                    ((BaseRequestListener) requestListener).onRequestIntermediateResult(imageRequest, str, z);
                }
            } catch (Exception e) {
                LIZIZ("InternalListener exception in onRequestIntermediateResult", e);
            }
        }
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
    public void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
        int size = ((ArrayList) this.LIZ).size();
        for (int i = 0; i < size; i++) {
            try {
                ((RequestListener) ((ArrayList) this.LIZ).get(i)).onRequestSuccess(imageRequest, str, z);
            } catch (Exception e) {
                LIZIZ("InternalListener exception in onRequestSuccess", e);
            }
        }
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    public void onUltimateProducerReached(String str, String str2, boolean z) {
        int size = ((ArrayList) this.LIZ).size();
        for (int i = 0; i < size; i++) {
            try {
                ((ProducerListener) ((ArrayList) this.LIZ).get(i)).onUltimateProducerReached(str, str2, z);
            } catch (Exception e) {
                LIZIZ("InternalListener exception in onProducerFinishWithSuccess", e);
            }
        }
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    public void onProducerFinishWithFailure(String str, String str2, Throwable th, Map<String, String> map) {
        int size = ((ArrayList) this.LIZ).size();
        for (int i = 0; i < size; i++) {
            try {
                ((ProducerListener) ((ArrayList) this.LIZ).get(i)).onProducerFinishWithFailure(str, str2, th, map);
            } catch (Exception e) {
                LIZIZ("InternalListener exception in onProducerFinishWithFailure", e);
            }
        }
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
    public void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z) {
        int size = ((ArrayList) this.LIZ).size();
        for (int i = 0; i < size; i++) {
            try {
                ((RequestListener) ((ArrayList) this.LIZ).get(i)).onRequestFailure(imageRequest, str, th, z);
            } catch (Exception e) {
                LIZIZ("InternalListener exception in onRequestFailure", e);
            }
        }
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
    public void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z) {
        int size = ((ArrayList) this.LIZ).size();
        for (int i = 0; i < size; i++) {
            try {
                ((RequestListener) ((ArrayList) this.LIZ).get(i)).onRequestStart(imageRequest, obj, str, z);
            } catch (Exception e) {
                LIZIZ("InternalListener exception in onRequestStart", e);
            }
        }
    }
}
