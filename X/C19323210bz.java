package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10bz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19323210bz {
    public final List<C1901410zTE> LIZ;
    public final C19324410cB LIZIZ;
    public final boolean LIZJ;
    public final Function0<Boolean> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19323210bz)) {
            return false;
        }
        C19323210bz c19323210bz = (C19323210bz) obj;
        return Intrinsics.areEqual(this.LIZ, c19323210bz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19323210bz.LIZIZ) && this.LIZJ == c19323210bz.LIZJ && Intrinsics.areEqual(this.LIZLLL, c19323210bz.LIZLLL);
    }

    public final int hashCode() {
        List<C1901410zTE> list = this.LIZ;
        return ((((((list == null ? 0 : list.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelationPostAwemeLayoutBindParam(postList=");
        sb.append(this.LIZ);
        sb.append(", tinyParam=");
        sb.append(this.LIZIZ);
        sb.append(", isShowBottomDivider=");
        sb.append(this.LIZJ);
        sb.append(", isVisibleDynamicChecker=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19323210bz(List list, C19324410cB tinyParam, Function0 isVisibleDynamicChecker) {
        Intrinsics.checkNotNullParameter(tinyParam, "tinyParam");
        Intrinsics.checkNotNullParameter(isVisibleDynamicChecker, "isVisibleDynamicChecker");
        this.LIZ = list;
        this.LIZIZ = tinyParam;
        this.LIZJ = false;
        this.LIZLLL = isVisibleDynamicChecker;
    }
}
