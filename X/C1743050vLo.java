package X;

import android.graphics.Bitmap;
import android.util.LruCache;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vLo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743050vLo {
    public static final /* synthetic */ int LIZJ = 0;
    public final C1743080vLr LIZ;
    public final C928870aAc LIZIZ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0aAc] */
    public C1743050vLo(C1743080vLr c1743080vLr) {
        final int i;
        this.LIZ = c1743080vLr;
        if (C464000I1j.LIZIZ()) {
            i = 524288;
        } else {
            i = 1048576;
        }
        this.LIZIZ = new LruCache<String, Bitmap>(i) { // from class: X.0aAc
            @Override // android.util.LruCache
            public final int sizeOf(String key, Bitmap bitmap) {
                Bitmap value = bitmap;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                return value.getAllocationByteCount();
            }
        };
    }

    public final Bitmap LIZ(String str, String str2) {
        String str3;
        C1743060vLp c1743060vLp = C1743060vLp.LIZ;
        C1743080vLr c1743080vLr = this.LIZ;
        if (c1743080vLr != null) {
            str3 = c1743080vLr.LIZIZ;
        } else {
            str3 = "";
        }
        Bitmap bitmapLIZLLL = C1743060vLp.LIZLLL(str3, str);
        if (bitmapLIZLLL != null) {
            synchronized (this) {
                put(str, bitmapLIZLLL);
            }
        }
        if (bitmapLIZLLL == null) {
            EmojiBusinessMobHelper.LJJII(null, "runtime", "loadSystemBitmapFromDiskCache", str2);
        }
        return bitmapLIZLLL;
    }

    public final Bitmap LIZIZ(String str, String str2, boolean z) {
        Bitmap bitmap;
        if (str == null) {
            return null;
        }
        synchronized (this) {
            bitmap = get(str);
        }
        if (bitmap == null) {
            if (!z) {
                return null;
            }
            return LIZ(str, str2);
        }
        return bitmap;
    }
}
