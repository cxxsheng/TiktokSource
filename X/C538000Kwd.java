package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Kwd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C538000Kwd {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(int i, int i2, Bitmap sourceBitmap, Bitmap croppedBitmap) {
        Intrinsics.checkNotNullParameter(sourceBitmap, "sourceBitmap");
        Intrinsics.checkNotNullParameter(croppedBitmap, "croppedBitmap");
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(croppedBitmap.getWidth(), sourceBitmap.getWidth() - i);
        int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(croppedBitmap.getHeight(), sourceBitmap.getHeight() - i2);
        for (int i3 = 0; i3 < iCoerceAtMost; i3++) {
            for (int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iCoerceAtMost2 - 10, 0); iCoerceAtLeast < iCoerceAtMost2; iCoerceAtLeast++) {
                try {
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ut.bit1", "chimcon30", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    ALogger.e("BitmapCropHelper", e);
                } catch (IllegalStateException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.li.ut.bit1", "chimcon30", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    ALogger.e("BitmapCropHelper", e2);
                }
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(sourceBitmap, i + i3, i2 + iCoerceAtLeast) != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(croppedBitmap, i3, iCoerceAtLeast)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00c7 A[Catch: Exception -> 0x00e6, all -> 0x00fe, TryCatch #4 {Exception -> 0x00e6, blocks: (B:21:0x0097, B:23:0x009d, B:26:0x00cf, B:27:0x00d4, B:24:0x00c7), top: B:57:0x0097, outer: #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(int r13, android.graphics.Bitmap r14, java.lang.String r15, java.lang.String r16, boolean r17) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C538000Kwd.LIZIZ(int, android.graphics.Bitmap, java.lang.String, java.lang.String, boolean):boolean");
    }
}
