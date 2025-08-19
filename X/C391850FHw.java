package X;

import Y.AComparatorS62S0000000_8;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FHw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391850FHw implements CharSequence {
    public final String a;
    public final List<C391860FHx<C0FI9>> b;
    public final List<C391860FHx<C0FIA>> c;
    public final List<C391860FHx<? extends Object>> d;

    public C391850FHw() {
        throw null;
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.a;
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.a.length();
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3 = this.a.hashCode() * 31;
        List<C391860FHx<C0FI9>> list = this.b;
        int iHashCode4 = 0;
        if (list != null) {
            iHashCode = list.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = (iHashCode3 + iHashCode) * 31;
        List<C391860FHx<C0FIA>> list2 = this.c;
        if (list2 != null) {
            iHashCode2 = list2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        List<C391860FHx<? extends Object>> list3 = this.d;
        if (list3 != null) {
            iHashCode4 = list3.hashCode();
        }
        return i2 + iHashCode4;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.a.charAt(i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C391850FHw(String str) {
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        List listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        this(str, listEmptyList.isEmpty() ? null : listEmptyList, listEmptyList2.isEmpty() ? null : listEmptyList2, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C391850FHw)) {
            return false;
        }
        C391850FHw c391850FHw = (C391850FHw) obj;
        if (Intrinsics.areEqual(this.a, c391850FHw.a) && Intrinsics.areEqual(this.b, c391850FHw.b) && Intrinsics.areEqual(this.c, c391850FHw.c) && Intrinsics.areEqual(this.d, c391850FHw.d)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.CharSequence
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final C391850FHw subSequence(int i, int i2) {
        if (i <= i2) {
            if (i == 0 && i2 == this.a.length()) {
                return this;
            }
            String strSubstring = this.a.substring(i, i2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return new C391850FHw(strSubstring, C391840FHv.LIZ(i, i2, this.b), C391840FHv.LIZ(i, i2, this.c), C391840FHv.LIZ(i, i2, this.d));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start (");
        sb.append(i);
        sb.append(") should be less or equal to end (");
        sb.append(i2);
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C391850FHw(String str, List<C391860FHx<C0FI9>> list, List<C391860FHx<C0FIA>> list2, List<? extends C391860FHx<? extends Object>> list3) {
        List listSortedWith;
        this.a = str;
        this.b = list;
        this.c = list2;
        this.d = list3;
        if (list2 != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list2, new AComparatorS62S0000000_8(2))) != null) {
            int size = listSortedWith.size();
            int i = -1;
            for (int i2 = 0; i2 < size; i2++) {
                C391860FHx c391860FHx = (C391860FHx) listSortedWith.get(i2);
                if (c391860FHx.LIZIZ >= i) {
                    if (c391860FHx.LIZJ <= this.a.length()) {
                        i = c391860FHx.LIZJ;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ParagraphStyle range [");
                        sb.append(c391860FHx.LIZIZ);
                        sb.append(", ");
                        sb.append(c391860FHx.LIZJ);
                        sb.append(") is out of boundary");
                        String strRelease = StringBuilderCache.release(sb);
                        strRelease.toString();
                        throw new IllegalArgumentException(strRelease);
                    }
                } else {
                    "ParagraphStyle should not overlap".toString();
                    throw new IllegalArgumentException("ParagraphStyle should not overlap");
                }
            }
        }
    }
}
