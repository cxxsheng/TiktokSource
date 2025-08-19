package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ri7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707360Ri7 implements RequestListener {
    public final /* synthetic */ boolean LIZ;
    public final /* synthetic */ InterfaceC707370Ri8 LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ boolean LIZLLL;

    @Override // com.facebook.imagepipeline.producers.ProducerListener
    public void onProducerEvent(String str, String str2, String str3) {
    }

    @Override // com.facebook.imagepipeline.producers.ProducerListener
    public final void onProducerFinishWithCancellation(String str, String str2, Map<String, String> map) {
    }

    @Override // com.facebook.imagepipeline.producers.ProducerListener
    public final void onProducerFinishWithFailure(String str, String str2, Throwable th, Map<String, String> map) {
    }

    @Override // com.facebook.imagepipeline.producers.ProducerListener
    public final void onProducerFinishWithSuccess(String str, String str2, Map<String, String> map) {
    }

    @Override // com.facebook.imagepipeline.producers.ProducerListener
    public final void onProducerStart(String str, String str2) {
    }

    @Override // com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestCancellation(String str) {
    }

    @Override // com.facebook.imagepipeline.producers.ProducerListener
    public final void onUltimateProducerReached(String str, String str2, boolean z) {
    }

    @Override // com.facebook.imagepipeline.producers.ProducerListener
    public final boolean requiresExtraMap(String str) {
        return false;
    }

    @Override // com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
        long jCurrentTimeMillis;
        InterfaceC707370Ri8 interfaceC707370Ri8;
        if (!Intrinsics.areEqual(str, GeckoXAdapter.INVALID_BUCKET_ID) && this.LIZ && (interfaceC707370Ri8 = this.LIZIZ) != null) {
            interfaceC707370Ri8.LIZJ(this.LIZJ, true);
        }
        if (!Intrinsics.areEqual(str, GeckoXAdapter.INVALID_BUCKET_ID)) {
            SlipBottomStatus slipBottomStatus = C707340Ri5.LIZ;
            if (C707340Ri5.LIZIZ > 0) {
                Map<String, Pair<Boolean, Long>> map = C707340Ri5.LJI;
                Pair pair = (Pair) ((LinkedHashMap) map).get(str);
                if (pair != null) {
                    jCurrentTimeMillis = ((Number) pair.getSecond()).longValue();
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                map.put(str, new Pair<>(Boolean.TRUE, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }
        }
    }

    public C707360Ri7(InterfaceC707370Ri8 interfaceC707370Ri8, String str, boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = interfaceC707370Ri8;
        this.LIZJ = str;
        this.LIZLLL = z2;
    }

    @Override // com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z) {
        InterfaceC707370Ri8 interfaceC707370Ri8;
        if (!Intrinsics.areEqual(str, GeckoXAdapter.INVALID_BUCKET_ID) && this.LIZ && (interfaceC707370Ri8 = this.LIZIZ) != null) {
            interfaceC707370Ri8.LIZIZ(this.LIZJ, this.LIZLLL);
        }
        if (!Intrinsics.areEqual(str, GeckoXAdapter.INVALID_BUCKET_ID)) {
            SlipBottomStatus slipBottomStatus = C707340Ri5.LIZ;
            if (C707340Ri5.LIZIZ > 0) {
                C707340Ri5.LJI.put(str, new Pair<>(Boolean.FALSE, Long.valueOf(System.currentTimeMillis())));
            }
        }
    }

    @Override // com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z) {
        long jCurrentTimeMillis;
        InterfaceC707370Ri8 interfaceC707370Ri8;
        if (!Intrinsics.areEqual(str, GeckoXAdapter.INVALID_BUCKET_ID) && this.LIZ && (interfaceC707370Ri8 = this.LIZIZ) != null) {
            interfaceC707370Ri8.LIZJ(this.LIZJ, false);
        }
        if (!Intrinsics.areEqual(str, GeckoXAdapter.INVALID_BUCKET_ID)) {
            SlipBottomStatus slipBottomStatus = C707340Ri5.LIZ;
            if (C707340Ri5.LIZIZ > 0) {
                Map<String, Pair<Boolean, Long>> map = C707340Ri5.LJI;
                Pair pair = (Pair) ((LinkedHashMap) map).get(str);
                if (pair != null) {
                    jCurrentTimeMillis = ((Number) pair.getSecond()).longValue();
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                map.put(str, new Pair<>(Boolean.TRUE, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            }
        }
    }
}
