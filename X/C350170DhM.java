package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DhM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350170DhM {
    public final String LIZ;
    public final C363220E5t LIZIZ;
    public WeakReference<Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C350170DhM)) {
            return false;
        }
        C350170DhM c350170DhM = (C350170DhM) obj;
        return Intrinsics.areEqual(this.LIZ, c350170DhM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c350170DhM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c350170DhM.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        WeakReference<Object> weakReference = this.LIZJ;
        return iHashCode + (weakReference == null ? 0 : weakReference.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BuyNowPageInfo(sessionId=");
        sb.append(this.LIZ);
        sb.append(", pageInfo=");
        sb.append(this.LIZIZ);
        sb.append(", btmNodeRef=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C350170DhM(String sessionId, C363220E5t pageInfo) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(pageInfo, "pageInfo");
        this.LIZ = sessionId;
        this.LIZIZ = pageInfo;
        this.LIZJ = null;
    }
}
