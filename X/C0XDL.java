package X;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XDL, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XDL {
    public final C0XDK LIZ = new LruCache<String, LinearGradient>() { // from class: X.0XDK
        @Override // android.util.LruCache
        public final LinearGradient create(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return null;
        }

        @Override // android.util.LruCache
        public final void entryRemoved(boolean z, String key, LinearGradient oldValue, LinearGradient linearGradient) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(oldValue, "oldValue");
        }

        @Override // android.util.LruCache
        public final int sizeOf(String key, LinearGradient value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            return 1;
        }
    };

    public final LinearGradient LIZ(int i, int i2, int i3, int i4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('-');
        sb.append(i2);
        sb.append('-');
        sb.append(0);
        sb.append('-');
        sb.append(0);
        sb.append('-');
        sb.append(i3);
        sb.append('-');
        sb.append(i4);
        String key = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(key, "key");
        LinearGradient linearGradient = get(key);
        if (linearGradient == null) {
            float f = 0;
            linearGradient = new LinearGradient(f, f, i3, i4, i, i2, Shader.TileMode.REPEAT);
        }
        put(key, linearGradient);
        return linearGradient;
    }
}
