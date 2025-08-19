package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.sticker.utils.StickerIconLoadListener;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ubw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779970Ubw implements RequestListener {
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
        if (Intrinsics.areEqual(str, GeckoXAdapter.INVALID_BUCKET_ID)) {
            return;
        }
        StickerIconLoadListener stickerIconLoadListener = StickerIconLoadListener.LIZ;
        stickerIconLoadListener.getClass();
        Map<String, Pair<Boolean, Long>> map = StickerIconLoadListener.LIZLLL;
        Pair pair = (Pair) ((LinkedHashMap) map).get(str);
        if (pair != null) {
            jCurrentTimeMillis = ((Number) pair.getSecond()).longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        stickerIconLoadListener.getClass();
        map.put(str, new Pair<>(Boolean.TRUE, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
    }

    @Override // com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z) {
        if (Intrinsics.areEqual(str, GeckoXAdapter.INVALID_BUCKET_ID)) {
            return;
        }
        StickerIconLoadListener.LIZ.getClass();
        StickerIconLoadListener.LIZLLL.put(str, new Pair<>(Boolean.FALSE, Long.valueOf(System.currentTimeMillis())));
    }

    @Override // com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z) {
        long jCurrentTimeMillis;
        if (Intrinsics.areEqual(str, GeckoXAdapter.INVALID_BUCKET_ID)) {
            return;
        }
        StickerIconLoadListener stickerIconLoadListener = StickerIconLoadListener.LIZ;
        stickerIconLoadListener.getClass();
        Map<String, Pair<Boolean, Long>> map = StickerIconLoadListener.LIZLLL;
        Pair pair = (Pair) ((LinkedHashMap) map).get(str);
        if (pair != null) {
            jCurrentTimeMillis = ((Number) pair.getSecond()).longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        stickerIconLoadListener.getClass();
        map.put(str, new Pair<>(Boolean.TRUE, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
    }
}
