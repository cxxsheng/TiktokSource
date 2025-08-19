package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yXY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865650yXY implements State {
    public final boolean a;
    public final List<C557810LnU> b;
    public final String c;
    public final long d;
    public final String e;
    public final C1865670yXa f;

    public C1865650yXY() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1865650yXY)) {
            return false;
        }
        C1865650yXY c1865650yXY = (C1865650yXY) obj;
        return this.a == c1865650yXY.a && Intrinsics.areEqual(this.b, c1865650yXY.b) && Intrinsics.areEqual(this.c, c1865650yXY.c) && this.d == c1865650yXY.d && Intrinsics.areEqual(this.e, c1865650yXY.e) && Intrinsics.areEqual(this.f, c1865650yXY.f);
    }

    public final int hashCode() {
        int iHashCode = (((((this.a ? 1231 : 1237) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
        long j = this.d;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.e;
        int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
        C1865670yXa c1865670yXa = this.f;
        return iHashCode2 + (c1865670yXa != null ? c1865670yXa.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SessionEnterpriseModeDataShowState(show=");
        sb.append(this.a);
        sb.append(", items=");
        sb.append(this.b);
        sb.append(", jumpLink=");
        sb.append(this.c);
        sb.append(", updateTime=");
        sb.append(this.d);
        sb.append(", explainTips=");
        sb.append(this.e);
        sb.append(", highMerchantStatistic=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1865650yXY(int i) {
        this(false, CollectionsKt__CollectionsKt.emptyList(), "", 0L, "", null);
    }

    public C1865650yXY(boolean z, List<C557810LnU> items, String jumpLink, long j, String str, C1865670yXa c1865670yXa) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(jumpLink, "jumpLink");
        this.a = z;
        this.b = items;
        this.c = jumpLink;
        this.d = j;
        this.e = str;
        this.f = c1865670yXa;
    }
}
