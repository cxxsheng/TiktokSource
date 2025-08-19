package X;

import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.096r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23606096r {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(int i, Object obj) throws Resources.NotFoundException {
        if (obj != null) {
            String string = C1740710vI2.LIZJ().getResources().getString(i, obj);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = C1740710vI2.LIZJ().getResources().getString(i);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public static Pair LIZ(long j, C1854350yFK config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C2053707uO c2053707uO = C2064807wB.LIZ;
        long jLIZ = C539460Kyz.LIZ() - ((config.LIZIZ() * 1000) + j);
        if (jLIZ <= 0) {
            return new Pair(Boolean.TRUE, LIZIZ(R.string.__res_0x7f111283, null));
        }
        List<Integer> listLIZJ = c2053707uO.LIZJ();
        if (listLIZJ != null) {
            Iterator<T> it = listLIZJ.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (jLIZ <= iIntValue * 60000) {
                    if (iIntValue % 60 == 0) {
                        return new Pair(Boolean.FALSE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f11128d, Integer.valueOf(iIntValue / 60)));
                    }
                    return new Pair(Boolean.FALSE, C1740710vI2.LIZJ().getString(R.string.__res_0x7f11128f, Integer.valueOf(iIntValue)));
                }
            }
        }
        if (c2053707uO.LIZ()) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            if (j > calendar.getTimeInMillis()) {
                return new Pair(Boolean.FALSE, LIZIZ(R.string.__res_0x7f1112a2, null));
            }
        }
        if (c2053707uO.LIZIZ()) {
            Calendar calendar2 = Calendar.getInstance();
            calendar2.add(5, -1);
            calendar2.set(11, 0);
            calendar2.set(12, 0);
            calendar2.set(13, 0);
            calendar2.set(14, 0);
            if (j > calendar2.getTimeInMillis()) {
                return new Pair(Boolean.FALSE, LIZIZ(R.string.__res_0x7f1112a5, null));
            }
        }
        return new Pair(Boolean.FALSE, null);
    }
}
