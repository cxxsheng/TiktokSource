package X;

import android.util.LruCache;
import com.bytedance.skity.graphics.Image;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XBJ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XBJ extends LruCache<Integer, Image> {
    public static final C0XBJ LIZ = new C0XBJ();

    public C0XBJ() {
        super(41943040);
    }

    public final Image LIZ(int i) {
        Image image;
        synchronized (this) {
            image = LIZ.get(Integer.valueOf(i));
        }
        return image;
    }

    public final void LIZIZ(int i, Image value) {
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (this) {
            LIZ.put(Integer.valueOf(i), value);
        }
    }

    @Override // android.util.LruCache
    public final int sizeOf(Integer num, Image image) {
        Image image2 = image;
        if (image2 == null) {
            return 0;
        }
        return image2.getWidth() * image2.getHeight() * 4;
    }
}
