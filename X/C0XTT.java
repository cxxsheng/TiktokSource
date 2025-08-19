package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.dot.DotAction;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotBusiness;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XTT, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XTT {
    public final DotAction LIZ;
    public final C853780XUn LIZIZ;
    public final ProfileDotBusiness LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XTT)) {
            return false;
        }
        C0XTT c0xtt = (C0XTT) obj;
        return this.LIZ == c0xtt.LIZ && Intrinsics.areEqual(this.LIZIZ, c0xtt.LIZIZ) && this.LIZJ == c0xtt.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0xtt.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C853780XUn c853780XUn = this.LIZIZ;
        return ((((iHashCode + (c853780XUn == null ? 0 : c853780XUn.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DotUpdateResult(action=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", business=");
        sb.append(this.LIZJ);
        sb.append(", componentId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0XTT(DotAction action, C853780XUn c853780XUn, ProfileDotBusiness business, String componentId) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        this.LIZ = action;
        this.LIZIZ = c853780XUn;
        this.LIZJ = business;
        this.LIZLLL = componentId;
    }
}
