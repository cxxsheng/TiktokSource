package X;

import com.bytedance.android.livesdk.link.model.ILinkerEnterContent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16f9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20871616f9 implements InterfaceC20870116eu {
    public final long LIZ;
    public final AbstractC20871316f6 LIZIZ;
    public final String LIZJ;
    public final ILinkerEnterContent LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20871616f9)) {
            return false;
        }
        C20871616f9 c20871616f9 = (C20871616f9) obj;
        return this.LIZ == c20871616f9.LIZ && Intrinsics.areEqual(this.LIZIZ, c20871616f9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20871616f9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20871616f9.LIZLLL);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ILinkerEnterContent iLinkerEnterContent = this.LIZLLL;
        return iHashCode2 + (iLinkerEnterContent != null ? iLinkerEnterContent.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiLinkAudienceLaunchContext(channelID=");
        sb.append(this.LIZ);
        sb.append(", source=");
        sb.append(this.LIZIZ);
        sb.append(", rawSei=");
        sb.append(this.LIZJ);
        sb.append(", enterContent=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20871616f9(long j, AbstractC20871316f6 source, ILinkerEnterContent iLinkerEnterContent, String str) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = j;
        this.LIZIZ = source;
        this.LIZJ = str;
        this.LIZLLL = iLinkerEnterContent;
    }
}
