package X;

import com.bytedance.kmp.live.bean.live_tab.skylight.AppointmentItem;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EvM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384330EvM {
    public final List<AppointmentItem> LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C384330EvM() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C384330EvM)) {
            return false;
        }
        C384330EvM c384330EvM = (C384330EvM) obj;
        return Intrinsics.areEqual(this.LIZ, c384330EvM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c384330EvM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c384330EvM.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppointmentUIStates(itemList=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", schema=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C384330EvM(int i) {
        this(CollectionsKt__CollectionsKt.emptyList(), null, null);
    }

    public C384330EvM(List<AppointmentItem> itemList, String str, String str2) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        this.LIZ = itemList;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
