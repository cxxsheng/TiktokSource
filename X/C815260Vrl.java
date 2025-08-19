package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.payment.trackevent.CeRePurChaseButtonStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vrl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815260Vrl {
    public final String LIZ;
    public final String LIZIZ;
    public final CeRePurChaseButtonStatus LIZJ;
    public final CeRePurChaseButtonStatus LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C815260Vrl)) {
            return false;
        }
        C815260Vrl c815260Vrl = (C815260Vrl) obj;
        return Intrinsics.areEqual(this.LIZ, c815260Vrl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c815260Vrl.LIZIZ) && this.LIZJ == c815260Vrl.LIZJ && this.LIZLLL == c815260Vrl.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RePurchaseBtnSyncEvent(moduleSource=");
        sb.append(this.LIZ);
        sb.append(", aid=");
        sb.append(this.LIZIZ);
        sb.append(", fromStatus=");
        sb.append(this.LIZJ);
        sb.append(", toStatus=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C815260Vrl(String moduleSource, String str, CeRePurChaseButtonStatus fromStatus, CeRePurChaseButtonStatus toStatus) {
        Intrinsics.checkNotNullParameter(moduleSource, "moduleSource");
        Intrinsics.checkNotNullParameter(fromStatus, "fromStatus");
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        this.LIZ = moduleSource;
        this.LIZIZ = str;
        this.LIZJ = fromStatus;
        this.LIZLLL = toStatus;
    }
}
