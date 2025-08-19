package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ltf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561640Ltf implements Comparable<C561640Ltf> {

    @SerializedName("version")
    public final Long a;

    @SerializedName("filter")
    public final C01PB b;

    @SerializedName("msgs")
    public final List<C561610Ltc> c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C561640Ltf)) {
            return false;
        }
        C561640Ltf c561640Ltf = (C561640Ltf) obj;
        return Intrinsics.areEqual(this.a, c561640Ltf.a) && Intrinsics.areEqual(this.b, c561640Ltf.b) && Intrinsics.areEqual(this.c, c561640Ltf.c);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        C01PB c01pb = this.b;
        int iHashCode2 = (iHashCode + (c01pb == null ? 0 : c01pb.hashCode())) * 31;
        List<C561610Ltc> list = this.c;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeOperationSyncData(version=");
        sb.append(this.a);
        sb.append(", filter=");
        sb.append(this.b);
        sb.append(", msgs=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C01PB LIZJ() {
        return this.b;
    }

    public final List<C561610Ltc> LIZLLL() {
        return this.c;
    }

    public final Long LJ() {
        return this.a;
    }

    public C561640Ltf() {
        this(null, null, null);
    }

    public final List<String> LIZIZ() {
        List<C561610Ltc> list = this.c;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String strLIZ = ((C561610Ltc) it.next()).LIZ();
                if (strLIZ != null) {
                    arrayList.add(strLIZ);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // java.lang.Comparable
    public final int compareTo(C561640Ltf c561640Ltf) {
        C561640Ltf other = c561640Ltf;
        Intrinsics.checkNotNullParameter(other, "other");
        Long l = this.a;
        if (l != null && other.a != null && l.longValue() > other.a.longValue()) {
            return 1;
        }
        return -1;
    }

    public C561640Ltf(Long l, C01PB c01pb, List<C561610Ltc> list) {
        this.a = l;
        this.b = c01pb;
        this.c = list;
    }
}
