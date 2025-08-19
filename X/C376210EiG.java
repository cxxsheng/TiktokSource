package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EiG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C376210EiG {
    public String LIZ;
    public boolean LIZIZ;
    public List<? extends User> LIZJ;

    public C376210EiG() {
        this(null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C376210EiG)) {
            return false;
        }
        C376210EiG c376210EiG = (C376210EiG) obj;
        return Intrinsics.areEqual(this.LIZ, c376210EiG.LIZ) && this.LIZIZ == c376210EiG.LIZIZ && Intrinsics.areEqual(this.LIZJ, c376210EiG.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HPFreqVisitedPayload(cursor=");
        sb.append(this.LIZ);
        sb.append(", hasMoreUser=");
        sb.append(this.LIZIZ);
        sb.append(", list=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C376210EiG(List list, int i) {
        String str;
        if ((i & 1) != 0) {
            str = "";
        } else {
            str = null;
        }
        this(str, false, (i & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
    }

    public C376210EiG(String str, boolean z, List<? extends User> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = list;
    }
}
