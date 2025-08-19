package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03OO, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03OO {
    public InterfaceC1659530tB6 LIZ;
    public List<? extends Aweme> LIZIZ;
    public InterfaceC1110690ets LIZJ;

    public C03OO() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C03OO)) {
            return false;
        }
        C03OO c03oo = (C03OO) obj;
        return Intrinsics.areEqual(this.LIZ, c03oo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c03oo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c03oo.LIZJ);
    }

    public final int hashCode() {
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZ;
        int iHashCode = (interfaceC1659530tB6 == null ? 0 : interfaceC1659530tB6.hashCode()) * 31;
        List<? extends Aweme> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        InterfaceC1110690ets interfaceC1110690ets = this.LIZJ;
        return iHashCode2 + (interfaceC1110690ets != null ? interfaceC1110690ets.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FetchCardItem(feedContext=");
        sb.append(this.LIZ);
        sb.append(", feedCardList=");
        sb.append(this.LIZIZ);
        sb.append(", desktopGuideListener=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C03OO(Object obj) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }
}
