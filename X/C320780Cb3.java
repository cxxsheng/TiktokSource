package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cb3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320780Cb3 {

    @SerializedName("tab_id")
    public final String LIZ;

    @SerializedName("custom")
    public final List<C1BYM> LIZIZ;

    @SerializedName("common")
    public final List<C1BYM> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C320780Cb3)) {
            return false;
        }
        C320780Cb3 c320780Cb3 = (C320780Cb3) obj;
        return Intrinsics.areEqual(this.LIZ, c320780Cb3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c320780Cb3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c320780Cb3.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C1BYM> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<C1BYM> list2 = this.LIZJ;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabConfig(tabId=");
        sb.append(this.LIZ);
        sb.append(", customList=");
        sb.append(this.LIZIZ);
        sb.append(", commonList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C320780Cb3() {
        this(null, null, null);
    }

    public final C1BYM LIZ() {
        List<C1BYM> list = this.LIZJ;
        if (list != null) {
            return (C1BYM) CollectionsKt___CollectionsKt.getOrNull(list, 0);
        }
        return null;
    }

    public final C1BYM LIZIZ(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        List<C1BYM> list = this.LIZIZ;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((C1BYM) next).LIZIZ(), componentId)) {
                obj = next;
                break;
            }
        }
        return (C1BYM) obj;
    }

    public C320780Cb3(String str, List<C1BYM> list, List<C1BYM> list2) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
