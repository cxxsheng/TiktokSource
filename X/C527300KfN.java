package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KfN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527300KfN {
    public static final Pair<Integer, Integer> LIZJ(String str) {
        if (str != null && str.length() != 0) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                FileAdapterUtils.LIZLLL(str, options);
                int iLJ = FileMetaInfoQueryManager.LJ(14, str);
                if (iLJ != 90 && iLJ != 270) {
                    return new Pair<>(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
                }
                return new Pair<>(Integer.valueOf(options.outHeight), Integer.valueOf(options.outWidth));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.bit13", "getBitmapSize", "java/lang/Exception", ProfileManager.VERSION);
                return new Pair<>(0, 0);
            }
        }
        return new Pair<>(0, 0);
    }

    public static final int LIZ(BitmapFactory.Options options, int i, int i2) {
        Intrinsics.checkNotNullParameter(options, "options");
        Pair pair = TuplesKt.to(Integer.valueOf(options.outHeight), Integer.valueOf(options.outWidth));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        int i3 = 1;
        if (iIntValue > i2 || iIntValue2 > i) {
            int i4 = iIntValue / 2;
            int i5 = iIntValue2 / 2;
            while (i4 / i3 >= i2 && i5 / i3 >= i) {
                i3 *= 2;
            }
        }
        return i3;
    }

    public static final Bitmap LIZIZ(int i, int i2, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        BitmapFactory.Options options = new BitmapFactory.Options();
        try {
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(path, options);
            options.inSampleSize = LIZ(options, i, i2);
            options.inJustDecodeBounds = false;
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(path, options);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.bit13", "decodeSampledBitmapFromFile", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
