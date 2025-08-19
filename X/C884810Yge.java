package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.search.relatedword.AwemeVideoType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yge, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C884810Yge {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final C886340Yj7<TypeWords> LIZLLL;
    public final AwemeVideoType LJ;
    public final boolean LJFF;

    public C884810Yge() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C884810Yge)) {
            return false;
        }
        C884810Yge c884810Yge = (C884810Yge) obj;
        return this.LIZ == c884810Yge.LIZ && Intrinsics.areEqual(this.LIZIZ, c884810Yge.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c884810Yge.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c884810Yge.LIZLLL) && this.LJ == c884810Yge.LJ && this.LJFF == c884810Yge.LJFF;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C886340Yj7<TypeWords> c886340Yj7 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c886340Yj7 == null ? 0 : c886340Yj7.hashCode())) * 31;
        AwemeVideoType awemeVideoType = this.LJ;
        return ((iHashCode3 + (awemeVideoType != null ? awemeVideoType.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecomWordData(displayingIndex=");
        sb.append(this.LIZ);
        sb.append(", gid=");
        sb.append(this.LIZIZ);
        sb.append(", query=");
        sb.append(this.LIZJ);
        sb.append(", result=");
        sb.append(this.LIZLLL);
        sb.append(", videoType=");
        sb.append(this.LJ);
        sb.append(", animation=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C884810Yge(int i) {
        this(-1, null, null, null, null, true);
    }

    public C884810Yge(int i, String str, String str2, C886340Yj7<TypeWords> c886340Yj7, AwemeVideoType awemeVideoType, boolean z) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = c886340Yj7;
        this.LJ = awemeVideoType;
        this.LJFF = z;
    }
}
