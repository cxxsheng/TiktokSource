package X;

import android.graphics.Color;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;

/* renamed from: X.0NtD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C612320NtD {
    public static final List<Pair<IntRange, int[]>> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair(new IntRange(0, 60), new int[]{-10467277, -11061460}), new Pair(new IntRange(61, 180), new int[]{-12761035, -13747149}), new Pair(new IntRange(181, ReportExperiment.MASK_REPORT), new int[]{-14139034, -14340008}), new Pair(new IntRange(241, 300), new int[]{-14014906, -13094055}), new Pair(new IntRange(301, 360), new int[]{-10540229, -12116188})});
    public static final int[] LIZIZ = {-10592674, -10592674};

    public static int[] LIZ(String rgbColor) {
        Object next;
        int[] iArr;
        Intrinsics.checkNotNullParameter(rgbColor, "rgbColor");
        if (rgbColor.length() == 0) {
            return LIZIZ;
        }
        float[] fArr = new float[3];
        ECColorUtils.INSTANCE.getClass();
        Integer numLIZIZ = ECColorUtils.LIZIZ(rgbColor);
        if (numLIZIZ != null) {
            Color.colorToHSV(numLIZIZ.intValue(), fArr);
            int i = (int) fArr[0];
            float f = fArr[1];
            float f2 = fArr[2];
            float f3 = 100;
            if (f * f3 > 10.0f && f2 * f3 > 10.0f) {
                Iterator<T> it = LIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        IntProgression intProgression = (IntProgression) ((Pair) next).getFirst();
                        int first = intProgression.getFirst();
                        if (i <= intProgression.getLast() && first <= i) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Pair pair = (Pair) next;
                if (pair != null && (iArr = (int[]) pair.getSecond()) != null) {
                    return iArr;
                }
                return LIZIZ;
            }
            return LIZIZ;
        }
        return LIZIZ;
    }
}
