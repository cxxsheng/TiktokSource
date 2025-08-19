package X;

import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionPackResponse;
import com.bytedance.jedi.model.ext.cache.guava.LruCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D8o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338470D8o extends LruCache<AnchorV3PromotionRequestParam, PromotionPackResponse> {
    public C338470D8o() {
        super(-1L);
    }

    @Override // com.bytedance.jedi.model.ext.cache.guava.LruCache, com.bytedance.jedi.model.cache.AbstractCache
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final PromotionPackResponse getActual(AnchorV3PromotionRequestParam k) {
        Intrinsics.checkNotNullParameter(k, "k");
        return (PromotionPackResponse) super.getActual(k);
    }
}
