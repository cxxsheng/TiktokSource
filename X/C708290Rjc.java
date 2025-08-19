package X;

import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rjc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708290Rjc {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Triple<Integer, Integer, Integer> LIZ(MvThemeData data) {
        int i;
        C708300Rjd c708300Rjd;
        Intrinsics.checkNotNullParameter(data, "data");
        C708300Rjd c708300RjdLIZ = C708310Rje.LIZ();
        int i2 = c708300RjdLIZ.LIZ;
        int i3 = c708300RjdLIZ.LIZIZ;
        int i4 = data.h;
        int i5 = 1;
        if (i4 != 0 && (i = data.i) != 0) {
            if (AnonymousClass0154.LIZ().LIZIZ()) {
                c708300Rjd = new C708300Rjd((int) (i4 * 1.5f), (int) (i * 1.5f));
            } else {
                c708300Rjd = new C708300Rjd(i4, i);
            }
            i2 = c708300Rjd.LIZ;
            i3 = c708300Rjd.LIZIZ;
        }
        String str = data.g;
        if (str != null) {
            switch (str.hashCode()) {
                case -1573884389:
                    str.equals("AspectFill");
                    break;
                case -1530083282:
                    if (str.equals("AspectWidth")) {
                        i5 = 2;
                        break;
                    }
                    break;
                case -1473899953:
                    if (str.equals("FreeMode")) {
                        i5 = 4;
                        break;
                    }
                    break;
                case -1139339800:
                    if (str.equals("CenterZoom")) {
                        i5 = 5;
                        break;
                    }
                    break;
                case 641966201:
                    if (str.equals("AspectFit")) {
                        i5 = 3;
                        break;
                    }
                    break;
            }
        }
        return new Triple<>(Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i5));
    }
}
