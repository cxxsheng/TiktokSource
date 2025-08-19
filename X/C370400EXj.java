package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.animation.expressions.NumberFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.CharRange;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0EXj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370400EXj {
    public static final Map<Character, Character> LIZ;
    public static final List<Character> LIZIZ;
    public static final Set<String> LIZJ;

    static {
        List listPlus = CollectionsKt___CollectionsKt.plus((Collection<? extends char>) CollectionsKt___CollectionsKt.plus((Collection<? extends char>) CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.toList(new CharRange('a', 'z')), (Iterable) CollectionsKt___CollectionsKt.toList(new CharRange('A', 'Z'))), '$'), '_');
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listPlus, 10)), 16));
        for (Object obj : listPlus) {
            linkedHashMap.put(Character.valueOf(((Character) obj).charValue()), obj);
        }
        LIZ = linkedHashMap;
        EnumEntries<NumberFormat> entries = NumberFormat.getEntries();
        ArrayList arrayList = new ArrayList();
        Iterator<NumberFormat> it = entries.iterator();
        while (it.hasNext()) {
            Character prefix = it.next().getPrefix();
            if (prefix != null) {
                arrayList.add(prefix);
            }
        }
        LIZIZ = arrayList;
        LIZJ = SetsKt__SetsKt.setOf((Object[]) new String[]{"function", "return", "do", "while", "for"});
    }

    public static final void LIZIZ(String func, List list) {
        Intrinsics.checkNotNullParameter(func, "func");
        if (list != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(func);
        sb.append(" call was missing");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public static final void LIZ(int i, String func, List list) {
        Intrinsics.checkNotNullParameter(func, "func");
        if (list != null) {
            if (list.size() == i) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(func);
            sb.append(" takes ");
            sb.append(i);
            sb.append(" arguments, but ");
            sb.append(list.size());
            sb.append(" got");
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(func);
        sb2.append(" call was missing");
        String strRelease2 = StringBuilderCache.release(sb2);
        strRelease2.toString();
        throw new IllegalStateException(strRelease2);
    }
}
