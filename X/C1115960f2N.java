package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0f2N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115960f2N {
    public final String LIZ;
    public final Keva LIZIZ;

    public final List<String> LIZJ() {
        String[] stringArray = this.LIZIZ.getStringArray(this.LIZ, new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return ArraysKt___ArraysKt.toMutableList(stringArray);
    }

    public static long LIZ() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(SpecActUtilImpl.LIZIZ().getServerTime() * 1000);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public C1115960f2N(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        Keva repo = Keva.getRepo("time_stamp_count_helper");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZIZ = repo;
    }

    public final void LIZLLL(List<String> list) {
        Keva keva = this.LIZIZ;
        String str = this.LIZ;
        String[] strArr = new String[list.size()];
        Iterator<String> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            strArr[i] = it.next();
            i++;
        }
        keva.storeStringArray(str, strArr);
    }

    public final List<String> LIZIZ(int i, long j) {
        List<String> listLIZJ = LIZJ();
        ArrayList arrayList = new ArrayList();
        long j2 = j - (i * 86400000);
        for (String str : listLIZJ) {
            Intrinsics.checkNotNullExpressionValue(str, "next(...)");
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
            if (longOrNull != null && longOrNull.longValue() >= j2) {
                arrayList.add(longOrNull.toString());
            }
        }
        return arrayList;
    }
}
