package X;

import com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328790Cny extends C345960DaZ<PdpPackRequestParam, PackResponseDTO> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C328790Cny() {
        super(AnchorV4Repository.x);
        AnchorV4Repository.w.getClass();
    }

    @Override // X.C345960DaZ, com.bytedance.jedi.model.ext.cache.guava.LruCache, com.bytedance.jedi.model.cache.AbstractCache
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final PackResponseDTO getActual(PdpPackRequestParam k) {
        Intrinsics.checkNotNullParameter(k, "k");
        PackResponseDTO packResponseDTO = (PackResponseDTO) super.getActual(k.getSimplifiedCacheKey());
        if (packResponseDTO != null) {
            packResponseDTO.setFromCache(true);
            return packResponseDTO;
        }
        return null;
    }

    @Override // X.C345960DaZ, com.bytedance.jedi.model.ext.cache.guava.LruCache, com.bytedance.jedi.model.cache.AbstractCache
    public final void putActual(Object obj, Object obj2) {
        PdpPackRequestParam k = (PdpPackRequestParam) obj;
        Intrinsics.checkNotNullParameter(k, "k");
        super.putActual(k.getSimplifiedCacheKey(), obj2);
    }
}
