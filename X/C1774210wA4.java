package X;

import android.graphics.Bitmap;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

/* renamed from: X.0wA4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774210wA4 {
    public final long LIZ;
    public final LinkedHashMap<String, LinkedList<Bitmap>> LIZIZ = new LinkedHashMap<>(0, 0.75f, true);
    public long LIZJ;

    public C1774210wA4(long j) {
        this.LIZ = j;
    }

    public static void LIZ(Bitmap bitmap) {
        try {
            bitmap.recycle();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.liv7.co.sim66", "safrec14", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("SimpleLruBitmapPool", "recycle bitmap with exception", e);
        }
    }

    public final void LIZIZ(long j) {
        while (this.LIZJ > j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trimToSize maxSize:");
            long j2 = 1024;
            sb.append((j / j2) / j2);
            BdpLogger.i("SimpleLruBitmapPool", StringBuilderCache.release(sb));
            if (this.LIZIZ.isEmpty()) {
                return;
            }
            Iterator<Map.Entry<String, LinkedList<Bitmap>>> it = this.LIZIZ.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Bitmap bitmapPollFirst = it.next().getValue().pollFirst();
                if (bitmapPollFirst == null) {
                    it.remove();
                } else {
                    this.LIZJ -= bitmapPollFirst.getByteCount();
                    LIZ(bitmapPollFirst);
                    break;
                }
            }
        }
    }
}
