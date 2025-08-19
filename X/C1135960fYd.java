package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fYd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1135960fYd {
    public final String LIZ;
    public final C1136010fYi LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1135960fYd)) {
            return false;
        }
        C1135960fYd c1135960fYd = (C1135960fYd) obj;
        return Intrinsics.areEqual(this.LIZ, c1135960fYd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1135960fYd.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C1136010fYi c1136010fYi = this.LIZIZ;
        return iHashCode + (c1136010fYi == null ? 0 : c1136010fYi.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TriggerRule(triggerType='");
        sb.append(this.LIZ);
        sb.append("', triggerData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1135960fYd(String triggerType, C1136010fYi c1136010fYi) {
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        this.LIZ = triggerType;
        this.LIZIZ = c1136010fYi;
    }
}
