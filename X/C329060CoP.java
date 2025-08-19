package X;

import com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository;
import com.bytedance.jedi.model.ext.cache.guava.LruCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CoP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329060CoP extends LruCache<String, C2048107tU> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C329060CoP() {
        super(AnchorV4Repository.x);
        AnchorV4Repository.w.getClass();
    }

    @Override // com.bytedance.jedi.model.ext.cache.guava.LruCache, com.bytedance.jedi.model.cache.AbstractCache
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final C2048107tU getActual(String k) {
        Intrinsics.checkNotNullParameter(k, "k");
        return (C2048107tU) super.getActual(k);
    }

    @Override // com.bytedance.jedi.model.ext.cache.guava.LruCache, com.bytedance.jedi.model.cache.AbstractCache
    /* renamed from: LJFF, reason: merged with bridge method [inline-methods] */
    public final void putActual(String k, C2048107tU c2048107tU) {
        Intrinsics.checkNotNullParameter(k, "k");
        super.putActual(k, c2048107tU);
    }
}
