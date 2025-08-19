package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.holder.WindowGroupHolder;
import com.bytedance.android.window.shop.holder.WindowLynxHolder;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0NKz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C596500NKz {
    public static final /* synthetic */ int LIZ = 0;

    public static C0NL6 LIZIZ(Fragment fragment, int i, C606080Nj9 c606080Nj9, Function2 callback) {
        IntRange intRange = C0NL1.LIZLLL;
        int first = intRange.getFirst();
        int last = intRange.getLast();
        int i2 = (-1073741825) & i;
        if (first <= i2 && i2 <= last) {
            return LIZ(fragment, i, c606080Nj9, callback);
        }
        if (C597090NNg.LIZ(i)) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(callback, "callback");
            return new WindowLynxHolder(fragment, callback, false);
        }
        return C596430NKs.LIZ.LIZ(i, fragment, c606080Nj9);
    }

    public static WindowGroupHolder LIZ(Fragment fragment, int i, C606080Nj9 config, Function2 callback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ConcurrentHashMap<Integer, ConcurrentHashMap<Integer, Integer>> concurrentHashMap = C0NL1.LIZ;
        Pair<Integer, Integer> pair = C0NL1.LIZIZ.get(Integer.valueOf(i & (-1073741825)));
        if (pair == null) {
            pair = C0NL1.LIZJ;
        }
        return new WindowGroupHolder(LIZIZ(fragment, pair.getFirst().intValue() & (-1073741825), config, callback), LIZIZ(fragment, pair.getSecond().intValue() & (-1073741825), config, callback));
    }
}
