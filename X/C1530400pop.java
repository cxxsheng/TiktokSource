package X;

import com.bytedance.ies.bullet.preloadv2.PreloadV2;
import com.bytedance.ies.bullet.preloadv2.cache.PreloadCache;
import com.bytedance.ies.bullet.preloadv2.cache.PreloadItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pop, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530400pop extends PreloadCache {
    public static final C1530400pop LIZLLL = new C1530400pop();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1530400pop() {
        super(PreloadV2.LIZLLL);
        PreloadV2.LIZ.getClass();
    }

    @Override // com.bytedance.ies.bullet.preloadv2.cache.PreloadCache
    public final C1530380pon LIZIZ(final int i) {
        if (i <= 0) {
            i = 10485760;
        }
        return new C1530380pon(i) { // from class: X.0por
            @Override // android.util.LruCache
            public final int sizeOf(String str, PreloadItem preloadItem) {
                PreloadItem preloadItem2 = preloadItem;
                Intrinsics.checkNotNull(preloadItem2, "null cannot be cast to non-null type com.bytedance.ies.bullet.preloadv2.cache.PreloadItem");
                return preloadItem2.LJ();
            }
        };
    }
}
