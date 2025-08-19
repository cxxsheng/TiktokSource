package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uHU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1701930uHU implements InterfaceC374080Eep {
    public static final C1701930uHU LJ = new C1701930uHU(false, false, CollectionsKt__CollectionsKt.emptyList(), null);
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final List<C2Model> LIZJ;
    public final C1B5U LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1701930uHU)) {
            return false;
        }
        C1701930uHU c1701930uHU = (C1701930uHU) obj;
        return this.LIZ == c1701930uHU.LIZ && this.LIZIZ == c1701930uHU.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1701930uHU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1701930uHU.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31;
        C1B5U c1b5u = this.LIZLLL;
        return iHashCode + (c1b5u == null ? 0 : c1b5u.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChannelPageUIState(isRefreshing=");
        sb.append(this.LIZ);
        sb.append(", isError=");
        sb.append(this.LIZIZ);
        sb.append(", feed=");
        sb.append(this.LIZJ);
        sb.append(", insertData=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1701930uHU(boolean z, boolean z2, List<? extends C2Model> feed, C1B5U c1b5u) {
        Intrinsics.checkNotNullParameter(feed, "feed");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = feed;
        this.LIZLLL = c1b5u;
    }

    public static C1701930uHU LIZ(C1701930uHU c1701930uHU, boolean z, boolean z2, List feed, int i) {
        C1B5U c1b5u;
        if ((i & 1) != 0) {
            z = c1701930uHU.LIZ;
        }
        if ((i & 2) != 0) {
            z2 = c1701930uHU.LIZIZ;
        }
        if ((i & 4) != 0) {
            feed = c1701930uHU.LIZJ;
        }
        if ((i & 8) != 0) {
            c1b5u = c1701930uHU.LIZLLL;
        } else {
            c1b5u = null;
        }
        c1701930uHU.getClass();
        Intrinsics.checkNotNullParameter(feed, "feed");
        return new C1701930uHU(z, z2, feed, c1b5u);
    }
}
