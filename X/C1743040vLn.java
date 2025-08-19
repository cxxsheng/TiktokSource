package X;

import android.graphics.Bitmap;
import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

/* renamed from: X.0vLn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743040vLn {
    public static final /* synthetic */ int LIZJ = 0;
    public final C1743080vLr LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(88));

    public C1743040vLn(C1743080vLr c1743080vLr) {
        this.LIZ = c1743080vLr;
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
                ((LruCache) this.LIZIZ.getValue()).put(str, bitmapLIZLLL);
            }
        }
        if (bitmapLIZLLL == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bitmap is null, emojiText = ");
            sb.append(str2);
            IMLog.LIZIZ("OnlineSmallEmojiCache", StringBuilderCache.release(sb));
            EmojiBusinessMobHelper.LJJII(null, "runtime", "loadBitmapFromDiskCache", str2);
        }
        return bitmapLIZLLL;
    }

    public static Bitmap LIZIZ(C1743040vLn c1743040vLn, String str, String str2, int i) {
        boolean z;
        Bitmap bitmap;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if (str != null) {
            synchronized (c1743040vLn) {
                bitmap = (Bitmap) ((LruCache) c1743040vLn.LIZIZ.getValue()).get(str);
            }
            if (bitmap != null) {
                return bitmap;
            }
            if (z) {
                return c1743040vLn.LIZ(str, str2);
            }
        }
        return null;
    }
}
