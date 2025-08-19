package X;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.SoftReference;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wA5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774220wA5 {
    public static final LruCache<String, SoftReference<Drawable>> LIZIZ = new LruCache<>(128);
    public static final C1774210wA4 LIZ = new C1774210wA4(Runtime.getRuntime().maxMemory() / 8);

    public static void LIZ() {
        C1774210wA4 c1774210wA4 = LIZ;
        synchronized (c1774210wA4) {
            c1774210wA4.LIZIZ(0L);
        }
    }

    public static void LIZJ(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        C1774210wA4 c1774210wA4 = LIZ;
        synchronized (c1774210wA4) {
            if (!bitmap.isRecycled() && bitmap.isMutable()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bitmap:");
                sb.append(bitmap.getWidth());
                sb.append('-');
                sb.append(bitmap.getHeight());
                sb.append('-');
                sb.append(bitmap.getConfig());
                String strRelease = StringBuilderCache.release(sb);
                LinkedList<Bitmap> linkedList = c1774210wA4.LIZIZ.get(strRelease);
                if (linkedList == null) {
                    linkedList = new LinkedList<>();
                    c1774210wA4.LIZIZ.put(strRelease, linkedList);
                }
                linkedList.offerLast(bitmap);
                c1774210wA4.LIZJ += bitmap.getByteCount();
                c1774210wA4.LIZIZ(c1774210wA4.LIZ);
                return;
            }
            BdpLogger.i("SimpleLruBitmapPool", "bitmap is not reusable");
            C1774210wA4.LIZ(bitmap);
        }
    }

    public static Bitmap LIZIZ(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapPollLast;
        Intrinsics.checkNotNullParameter(config, "config");
        C1774210wA4 c1774210wA4 = LIZ;
        synchronized (c1774210wA4) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bitmap:");
            sb.append(i);
            sb.append('-');
            sb.append(i2);
            sb.append('-');
            sb.append(config);
            String strRelease = StringBuilderCache.release(sb);
            LinkedList<Bitmap> linkedList = c1774210wA4.LIZIZ.get(strRelease);
            if (linkedList != null) {
                bitmapPollLast = linkedList.pollLast();
                if (bitmapPollLast != null) {
                    c1774210wA4.LIZJ -= bitmapPollLast.getByteCount();
                }
            } else {
                bitmapPollLast = null;
            }
            if (bitmapPollLast != null) {
                return bitmapPollLast;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("create bitmap cacheKey:");
            sb2.append(strRelease);
            BdpLogger.i("SimpleLruBitmapPool", StringBuilderCache.release(sb2));
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, config);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(\n          …         config\n        )");
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
    }
}
