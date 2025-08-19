package X;

import com.bytedance.android.live.profit.privilege.model.danmu.ITabItem;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r0S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576050r0S {
    public final ITabItem LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1576050r0S() {
        this((ITabItem) null, (String) (0 == true ? 1 : 0), 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1576050r0S)) {
            return false;
        }
        C1576050r0S c1576050r0S = (C1576050r0S) obj;
        return Intrinsics.areEqual(this.LIZ, c1576050r0S.LIZ) && this.LIZIZ == c1576050r0S.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1576050r0S.LIZJ);
    }

    public final int hashCode() {
        ITabItem iTabItem = this.LIZ;
        return ((((iTabItem == null ? 0 : iTabItem.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DanmakuTabMemory(tab=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", date=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1576050r0S(ITabItem iTabItem, int i, String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.LIZ = iTabItem;
        this.LIZIZ = i;
        this.LIZJ = date;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1576050r0S(ITabItem iTabItem, String str, int i) {
        int i2;
        iTabItem = (i & 1) != 0 ? null : iTabItem;
        if ((i & 2) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        this(iTabItem, i2, (i & 4) != 0 ? "" : str);
    }
}
