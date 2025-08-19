package X;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XDI, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XDI {
    public final C0XDJ LIZ = new LruCache<String, StaticLayout>() { // from class: X.0XDJ
        @Override // android.util.LruCache
        public final StaticLayout create(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return null;
        }

        @Override // android.util.LruCache
        public final void entryRemoved(boolean z, String key, StaticLayout oldValue, StaticLayout staticLayout) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(oldValue, "oldValue");
        }

        @Override // android.util.LruCache
        public final int sizeOf(String key, StaticLayout value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            return 1;
        }
    };

    public static StaticLayout LIZ(C0XDI c0xdi, CharSequence text, TextPaint textPaint, int i, Layout.Alignment alignment, float f, float f2, int i2) {
        int length = ((String) text).length();
        c0xdi.getClass();
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) text);
        sb.append('-');
        sb.append(0);
        sb.append('-');
        sb.append(length);
        sb.append('-');
        sb.append(textPaint);
        sb.append('-');
        sb.append(i);
        sb.append('-');
        sb.append(alignment);
        sb.append('-');
        sb.append(f);
        sb.append('-');
        sb.append(f2);
        sb.append('-');
        sb.append(true);
        sb.append('-');
        sb.append(i2);
        sb.append('-');
        sb.append((Object) null);
        String key = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(key, "key");
        StaticLayout staticLayout = c0xdi.LIZ.get(key);
        if (staticLayout == null) {
            staticLayout = StaticLayout.Builder.obtain(text, 0, length, textPaint, i).setAlignment(alignment).setLineSpacing(f2, f).setIncludePad(true).setEllipsizedWidth(i2).setEllipsize(null).build();
            Intrinsics.checkNotNull(staticLayout);
        }
        Intrinsics.checkNotNullParameter(staticLayout, "staticLayout");
        c0xdi.LIZ.put(key, staticLayout);
        return staticLayout;
    }
}
