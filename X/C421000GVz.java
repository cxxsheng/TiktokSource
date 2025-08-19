package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GVz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C421000GVz {
    public final boolean LIZ;
    public final List<C421110GWk> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C421000GVz)) {
            return false;
        }
        C421000GVz c421000GVz = (C421000GVz) obj;
        return this.LIZ == c421000GVz.LIZ && Intrinsics.areEqual(this.LIZIZ, c421000GVz.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<C421110GWk> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AICreationAddKeywordsPanelStates(finishButtonEnabled=");
        sb.append(this.LIZ);
        sb.append(", initialKeywords=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C421000GVz(boolean z, List<C421110GWk> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
