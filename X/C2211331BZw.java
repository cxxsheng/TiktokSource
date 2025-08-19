package X;

import androidx.collection.RenamedLruCache;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BZw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2211331BZw<T> {
    public static final Object LIZIZ = new Object();
    public final C0OY1 LIZ = new RenamedLruCache<Object, Object>() { // from class: X.0OY1
        {
            super(5);
        }

        @Override // androidx.collection.RenamedLruCache
        public final void entryRemoved(boolean z, Object key, Object oldValue, Object obj) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(oldValue, "oldValue");
            super.entryRemoved(z, key, oldValue, obj);
            this.LIZ.getClass();
            C0OXX key2 = (C0OXX) key;
            Intrinsics.checkNotNullParameter(key2, "key");
            if (z) {
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ActionTrack");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("out of cache capacity, remove tracker = ");
                sb.append(key2);
                eCLoggerTag.d(StringBuilderCache.release(sb));
                key2.LIZLLL(false);
            }
        }
    };
}
