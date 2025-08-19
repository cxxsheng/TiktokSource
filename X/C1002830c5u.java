package X;

import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0c5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002830c5u {
    public static final Integer LIZ(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return Integer.valueOf(C983060ba1.LIZIZ(Integer.valueOf((int) Float.parseFloat(StringsKt__StringsKt.removeSuffix(str, (CharSequence) "px")))));
    }

    public static final List<Integer> LIZLLL(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null && str.length() != 0) {
            Sequence<MatchResult> sequenceFindAll$default = Regex.findAll$default(C1002920c63.LIZIZ, str, 0, 2, null);
            if (SequencesKt___SequencesKt.count(sequenceFindAll$default) <= 0) {
                arrayList.add(1);
            } else {
                for (MatchResult matchResult : sequenceFindAll$default) {
                    if (matchResult.getGroups().get(2) != null) {
                        MatchGroup matchGroup = matchResult.getGroups().get(2);
                        Intrinsics.checkNotNull(matchGroup);
                        arrayList.add(Integer.valueOf(Integer.parseInt(StringsKt___StringsKt.dropLast(matchGroup.getValue(), 2))));
                    } else if (matchResult.getGroups().get(3) != null) {
                        MatchGroup matchGroup2 = matchResult.getGroups().get(3);
                        Intrinsics.checkNotNull(matchGroup2);
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) matchGroup2.getValue(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                        Iterator it = listSplit$default.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(StringsKt__StringsKt.trim((CharSequence) it.next()).toString());
                        }
                        int i = Integer.parseInt(StringsKt___StringsKt.dropLast((String) arrayList2.get(1), 2));
                        int i2 = Integer.parseInt((String) arrayList2.get(0));
                        for (int i3 = 0; i3 < i2; i3++) {
                            arrayList.add(Integer.valueOf(i));
                        }
                    }
                }
            }
            return arrayList;
        }
        arrayList.add(1);
        return arrayList;
    }

    public static final int LIZIZ(int i, List<Integer> list, int i2, int i3, int i4, Integer num, Integer num2) {
        if (num != null && num2 != null) {
            ArrayList arrayList = (ArrayList) list;
            if (arrayList.size() >= num.intValue()) {
                return (((i - (i2 * (num.intValue() - 1))) - num2.intValue()) - i3) / CollectionsKt___CollectionsKt.sumOfInt(arrayList.subList(0, num.intValue() - 1));
            }
        }
        return (((i - (i2 * (((ArrayList) list).size() - 1))) - i3) - i4) / CollectionsKt___CollectionsKt.sumOfInt(list);
    }
}
