package X;

import com.bytedance.android.gamecp.business.gamedetail.base.ComponentCriteria;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11kq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19632911kq {
    public final C19619511ig LIZ;
    public final String LIZIZ;
    public final ComponentCriteria LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19632911kq)) {
            return false;
        }
        C19632911kq c19632911kq = (C19632911kq) obj;
        return Intrinsics.areEqual(this.LIZ, c19632911kq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19632911kq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19632911kq.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ComponentCriteria componentCriteria = this.LIZJ;
        return iHashCode2 + (componentCriteria != null ? componentCriteria.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDetailNetRequestBean(launchParam=");
        sb.append(this.LIZ);
        sb.append(", pageID=");
        sb.append(this.LIZIZ);
        sb.append(", componentCriteria=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19632911kq(C19619511ig launchParam, String str, ComponentCriteria componentCriteria, int i) {
        str = (i & 2) != 0 ? null : str;
        componentCriteria = (i & 4) != 0 ? null : componentCriteria;
        Intrinsics.checkNotNullParameter(launchParam, "launchParam");
        this.LIZ = launchParam;
        this.LIZIZ = str;
        this.LIZJ = componentCriteria;
    }
}
