package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.picker.rips.list.content.SectionHeaderChangeType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MQM, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MQM {
    public final C0MQN LIZ;
    public final SectionHeaderChangeType LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MQM)) {
            return false;
        }
        C0MQM c0mqm = (C0MQM) obj;
        return Intrinsics.areEqual(this.LIZ, c0mqm.LIZ) && this.LIZIZ == c0mqm.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0mqm.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        SectionHeaderChangeType sectionHeaderChangeType = this.LIZIZ;
        int iHashCode2 = (iHashCode + (sectionHeaderChangeType == null ? 0 : sectionHeaderChangeType.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SectionHeaderChange(state=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", from=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0MQM(C0MQN state, SectionHeaderChangeType sectionHeaderChangeType) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
        this.LIZIZ = sectionHeaderChangeType;
        this.LIZJ = "DefaultHeadRender";
    }
}
