package X;

import android.util.LruCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k5I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1309970k5I {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C1310490k68 LIZ = new LruCache<String, C1309880k59>() { // from class: X.0k68
        @Override // android.util.LruCache
        public final int sizeOf(String key, C1309880k59 value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            return 1;
        }
    };

    static {
        new C1310410k60();
    }
}
