package X;

import android.graphics.Bitmap;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.logging.FLog;
import com.facebook.common.references.ResourceReleaser;

/* renamed from: X.0z69, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1887100z69 implements ResourceReleaser<Bitmap> {
    public static C1887100z69 c;
    public final long a = 67108864;
    public long b;

    public static C1887100z69 LIZIZ() {
        if (c == null) {
            synchronized (C1887100z69.class) {
                if (c == null) {
                    c = new C1887100z69();
                }
            }
        }
        return c;
    }

    public final synchronized void LIZ(Bitmap bitmap) {
        int byteCount;
        long j = this.b;
        try {
            byteCount = bitmap.getAllocationByteCount();
        } catch (NullPointerException unused) {
            byteCount = bitmap.getByteCount();
        }
        this.b = j + byteCount;
    }

    @Override // com.facebook.common.references.ResourceReleaser
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final void release(Bitmap bitmap) {
        int byteCount;
        try {
            if (Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                synchronized (this) {
                    long j = this.b;
                    try {
                        byteCount = bitmap.getAllocationByteCount();
                    } catch (NullPointerException unused) {
                        byteCount = bitmap.getByteCount();
                    }
                    this.b = j - byteCount;
                }
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HWClosableReleaser, release: t = ");
            sb.append(th);
            FLog.d("debug_hw", StringBuilderCache.release(sb));
        }
    }
}
