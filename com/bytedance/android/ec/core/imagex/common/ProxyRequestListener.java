package com.bytedance.android.ec.core.imagex.common;

import X.C022U;
import X.C022V;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.producers.ProducerListener;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS16S1210000_37;
import kotlin.jvm.internal.ALambdaS21S1110000_37;
import kotlin.jvm.internal.ALambdaS28S2200000_37;
import kotlin.jvm.internal.ALambdaS33S2000000_37;
import kotlin.jvm.internal.ALambdaS51S2100000_37;
import kotlin.jvm.internal.ALambdaS7S3000000_37;
import kotlin.jvm.internal.ALambdaS88S1000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public abstract class ProxyRequestListener extends BaseRequestListener implements C022U<RequestListener> {
    public static final /* synthetic */ int LIZJ = 0;
    public final /* synthetic */ C022V<RequestListener> LIZ = new C022V<>(null);
    public final Map<String, Object> LIZIZ = new LinkedHashMap();

    @Override // X.C022U
    public final void LIZ(Function1<? super RequestListener, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZ.LIZ(block);
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestCancellation(String str) {
        LIZ(new ALambdaS88S1000000_37(str, 1));
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    public final boolean requiresExtraMap(String str) {
        ProducerListener producerListener = (ProducerListener) CollectionsKt___CollectionsKt.firstOrNull(this.LIZ.LIZIZ);
        if (producerListener == null || !producerListener.requiresExtraMap(str)) {
            return false;
        }
        return true;
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    public final void onProducerStart(String str, String str2) {
        LIZ(new ALambdaS33S2000000_37(str, str2, 0));
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    public void onProducerEvent(String str, String str2, String str3) {
        LIZ(new ALambdaS7S3000000_37(str, str2, str3, 0));
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    public final void onProducerFinishWithCancellation(String str, String str2, Map<String, String> map) {
        LIZ(new ALambdaS51S2100000_37(str, str2, (String) map, (Map<String, String>) 0));
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    public final void onProducerFinishWithSuccess(String str, String str2, Map<String, String> map) {
        LIZ(new ALambdaS51S2100000_37(str, str2, (String) map, (Map<String, String>) 1));
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener
    public final void onRequestIntermediateResult(ImageRequest imageRequest, String str, boolean z) {
        LIZ(new ALambdaS21S1110000_37(imageRequest, str, z, 0));
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
        LIZ(new ALambdaS21S1110000_37(imageRequest, str, z, 1));
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    public final void onUltimateProducerReached(final String str, final String str2, final boolean z) {
        LIZ(new Function1<RequestListener, Unit>() { // from class: com.bytedance.android.ec.core.imagex.common.ProxyRequestListener.onUltimateProducerReached.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RequestListener requestListener) {
                RequestListener withEach = requestListener;
                Intrinsics.checkNotNullParameter(withEach, "$this$withEach");
                withEach.onUltimateProducerReached(str, str2, z);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    public final void onProducerFinishWithFailure(String str, String str2, Throwable th, Map<String, String> map) {
        LIZ(new ALambdaS28S2200000_37(str, str2, (String) th, (Throwable) map, (Map<String, String>) 0));
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z) {
        LIZ(new ALambdaS16S1210000_37(imageRequest, str, th, z, 0));
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z) {
        LIZ(new ALambdaS16S1210000_37(imageRequest, obj, str, z, 1));
    }
}
