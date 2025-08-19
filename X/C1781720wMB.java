package X;

import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0wMB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1781720wMB implements Comparable<C1781720wMB> {
    public final String a;
    public final String b;

    @Override // java.lang.Comparable
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C1781720wMB other) {
        int i;
        Intrinsics.checkNotNullParameter(other, "other");
        if (Intrinsics.areEqual(this.a, other.a)) {
            i = 2;
        } else {
            i = 0;
        }
        if (Intrinsics.areEqual(this.b, other.b)) {
            return i + 1;
        }
        return i;
    }

    public C1781720wMB(String mimeType) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        List<String> listSplit = new Regex("/").split(mimeType, 0);
        if (!listSplit.isEmpty()) {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.a = (String) listEmptyList.get(0);
        this.b = (String) listEmptyList.get(1);
    }
}
