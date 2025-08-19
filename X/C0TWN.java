package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TWN, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TWN {

    @CCG(draftName = "resourceId", owner = "fanxiafei")
    public final String LIZ;

    @CCG(draftName = "resourceFile", owner = "fanxiafei")
    public String LIZIZ;

    @CCG(draftName = "draftPath", owner = "fanxiafei")
    public String LIZJ;

    @CCG(draftName = "resourceType", owner = "fanxiafei")
    public final DraftResourceType LIZLLL;

    public C0TWN() {
        this(null, null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TWN)) {
            return false;
        }
        C0TWN c0twn = (C0TWN) obj;
        return Intrinsics.areEqual(this.LIZ, c0twn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0twn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0twn.LIZJ) && this.LIZLLL == c0twn.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Urs(resourceId=");
        sb.append(this.LIZ);
        sb.append(", resourceFile=");
        sb.append(this.LIZIZ);
        sb.append(", draftPath=");
        sb.append(this.LIZJ);
        sb.append(", resourceType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0TWN(String str, String str2, String str3, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        str3 = (i & 4) != 0 ? null : str3;
        DraftResourceType resourceType = (i & 8) != 0 ? DraftResourceType.INFINI_PREVIEW : null;
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = resourceType;
    }
}
