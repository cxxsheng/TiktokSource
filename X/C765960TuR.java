package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.io.File;
import kotlin.Triple;

/* renamed from: X.0TuR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C765960TuR {
    public static final Triple<String, Integer, Integer> LIZ(String str, String str2) {
        Integer numValueOf;
        Integer numValueOf2;
        int width;
        int height = 0;
        String absolutePath = null;
        if (str == null) {
            return new Triple<>(null, 0, 0);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iIntValue = C542750LAg.LIZJ(str).getFirst().intValue();
        int iIntValue2 = C542750LAg.LIZJ(str).getSecond().intValue();
        if (iIntValue <= 4096 && iIntValue2 <= 4096) {
            C743850Szs c743850Szs = C743850Szs.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("width:");
            sb.append(iIntValue);
            sb.append(" height:");
            sb.append(iIntValue2);
            sb.append(", cost:");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            c743850Szs.LJIILIIL("SaliencyCutout", "checkCompressForSaliency", StringBuilderCache.release(sb));
            return new Triple<>(str, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        Bitmap bitmapLIZ = C540660L2f.LIZ(str, new int[]{OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H});
        C743850Szs c743850Szs2 = C743850Szs.LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("width:");
        if (bitmapLIZ != null) {
            numValueOf = Integer.valueOf(bitmapLIZ.getWidth());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(" height:");
        if (bitmapLIZ != null) {
            numValueOf2 = Integer.valueOf(bitmapLIZ.getHeight());
        } else {
            numValueOf2 = null;
        }
        sb2.append(numValueOf2);
        sb2.append(", cost:");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        c743850Szs2.LJIILIIL("SaliencyCutout", "checkCompressForSaliency", StringBuilderCache.release(sb2));
        File fileLJ = C542750LAg.LJ(bitmapLIZ, str2, Bitmap.CompressFormat.PNG);
        if (fileLJ != null) {
            absolutePath = fileLJ.getAbsolutePath();
        }
        if (bitmapLIZ != null) {
            width = bitmapLIZ.getWidth();
        } else {
            width = 0;
        }
        Integer numValueOf3 = Integer.valueOf(width);
        if (bitmapLIZ != null) {
            height = bitmapLIZ.getHeight();
        }
        return new Triple<>(absolutePath, numValueOf3, Integer.valueOf(height));
    }
}
