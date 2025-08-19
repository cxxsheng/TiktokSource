package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.ranges.IntRange;

/* renamed from: X.0aAe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928890aAe {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("c2_switch_directly_snack_bar", 1);
    public static final SimpleDateFormat LIZIZ = new SimpleDateFormat("yyyyMMdd", Locale.getDefault());

    public static void LIZIZ(String str) {
        Set<String> linkedHashSet;
        String str2 = LIZIZ.format(new Date());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c2_last_days_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        Keva keva = LIZ;
        if (keva == null || (linkedHashSet = keva.getStringSet(strRelease, new LinkedHashSet())) == null) {
            linkedHashSet = new LinkedHashSet<>();
        }
        linkedHashSet.add(str2);
        linkedHashSet.size();
        if (keva != null) {
            keva.storeStringSet(strRelease, linkedHashSet);
        }
    }

    public static int LIZ(int i, String str) {
        Set<String> setEmptySet;
        if (i <= 0) {
            return 0;
        }
        Calendar calendar = Calendar.getInstance();
        IntRange intRange = new IntRange(0, i);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            ((IntIterator) it).nextInt();
            Date time = calendar.getTime();
            calendar.add(6, -1);
            arrayList.add(LIZIZ.format(time));
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c2_last_days_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        Keva keva = LIZ;
        if (keva == null || (setEmptySet = keva.getStringSet(strRelease, SetsKt__SetsKt.emptySet())) == null) {
            setEmptySet = SetsKt__SetsKt.emptySet();
        }
        return CollectionsKt___CollectionsKt.intersect(setEmptySet, set).size();
    }
}
