package X;

import android.util.LruCache;
import com.bytedance.ies.bullet.preloadv2.cache.PreloadItem;
import com.bytedance.ies.bullet.preloadv2.utils.PreloadLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0pon, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1530380pon extends LruCache<String, PreloadItem> {
    public final String LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1530380pon(String name, int i) {
        super(i);
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, String str, PreloadItem preloadItem, PreloadItem preloadItem2) {
        String str2 = str;
        PreloadItem preloadItem3 = preloadItem;
        super.entryRemoved(z, str2, preloadItem3, preloadItem2);
        if (preloadItem2 == null) {
            PreloadLogger preloadLogger = PreloadLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("移除缓存 ");
            sb.append(this.LIZ);
            sb.append(", size ");
            sb.append(size());
            sb.append(", maxSize ");
            sb.append(maxSize());
            sb.append(", key ");
            sb.append(str2);
            preloadLogger.i(StringBuilderCache.release(sb));
            Integer numValueOf = null;
            if (!StringsKt__StringsKt.contains$default((CharSequence) this.LIZ, (CharSequence) "重定向", false, 2, (Object) null)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("移除对象 size ");
                if (preloadItem3 != null) {
                    numValueOf = Integer.valueOf(preloadItem3.LJ());
                }
                sb2.append(numValueOf);
                preloadLogger.i(StringBuilderCache.release(sb2));
                if (preloadItem3 != null) {
                    preloadItem3.LIZIZ();
                }
            }
        }
    }
}
