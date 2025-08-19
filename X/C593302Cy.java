package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02Cy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C593302Cy {
    public static C593402Cz LIZ(String fourPartVersionStr) {
        Intrinsics.checkNotNullParameter(fourPartVersionStr, "fourPartVersionStr");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) fourPartVersionStr, new char[]{'.'}, false, 0, 6, (Object) null);
        if (listSplit$default.size() == 1) {
            long j = Long.parseLong((String) listSplit$default.get(0));
            if (j >= 1000000) {
                long j2 = 100;
                String[] strArr = {String.valueOf(j / 1000000), String.valueOf((j / 10000) % j2), String.valueOf((j / j2) % j2), String.valueOf(j % j2)};
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strArr[0]);
                sb.append('.');
                sb.append(strArr[1]);
                sb.append('.');
                sb.append(strArr[2]);
                sb.append('.');
                sb.append(strArr[3]);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strArr[0]);
                sb2.append('.');
                sb2.append(strArr[1]);
                sb2.append('.');
                sb2.append(strArr[2]);
                return new C593402Cz(j, strRelease, StringBuilderCache.release(sb2));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Illegal versionInt: ");
            sb3.append(j);
            throw new IllegalArgumentException(StringBuilderCache.release(sb3));
        }
        if (listSplit$default.size() == 4) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(Long.parseLong((String) it.next())));
            }
            Long[] lArr = (Long[]) arrayList.toArray(new Long[0]);
            ArrayList arrayList2 = new ArrayList(lArr.length);
            for (Long l : lArr) {
                arrayList2.add(String.valueOf(l.longValue()));
            }
            arrayList2.toArray(new String[0]);
            long jLongValue = (lArr[0].longValue() * 1000000) + (lArr[1].longValue() * 10000) + (lArr[2].longValue() * 100) + lArr[3].longValue();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(lArr[0].longValue());
            sb4.append('.');
            sb4.append(lArr[1].longValue());
            sb4.append('.');
            sb4.append(lArr[2].longValue());
            sb4.append('.');
            sb4.append(lArr[3].longValue());
            String strRelease2 = StringBuilderCache.release(sb4);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(lArr[0].longValue());
            sb5.append('.');
            sb5.append(lArr[1].longValue());
            sb5.append('.');
            sb5.append(lArr[2].longValue());
            return new C593402Cz(jLongValue, strRelease2, StringBuilderCache.release(sb5));
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("Illegal versionStr: ");
        sb6.append(fourPartVersionStr);
        throw new IllegalArgumentException(StringBuilderCache.release(sb6));
    }
}
