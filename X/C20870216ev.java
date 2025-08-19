package X;

import com.bytedance.android.livesdk.link.model.ILinkerEnterContent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20870216ev {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final int LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final ILinkerEnterContent LJ;
    public final String LJFF;
    public final InterfaceC20870116eu LJI;
    public final InterfaceC20895416iz LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20870216ev)) {
            return false;
        }
        C20870216ev c20870216ev = (C20870216ev) obj;
        return this.LIZ == c20870216ev.LIZ && this.LIZIZ == c20870216ev.LIZIZ && this.LIZJ == c20870216ev.LIZJ && this.LIZLLL == c20870216ev.LIZLLL && Intrinsics.areEqual(this.LJ, c20870216ev.LJ) && Intrinsics.areEqual(this.LJFF, c20870216ev.LJFF) && Intrinsics.areEqual(this.LJI, c20870216ev.LJI) && Intrinsics.areEqual(this.LJII, c20870216ev.LJII);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (((((i + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        ILinkerEnterContent iLinkerEnterContent = this.LJ;
        int iHashCode = (i2 + (iLinkerEnterContent == null ? 0 : iLinkerEnterContent.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        InterfaceC20870116eu interfaceC20870116eu = this.LJI;
        int iHashCode3 = (iHashCode2 + (interfaceC20870116eu == null ? 0 : interfaceC20870116eu.hashCode())) * 31;
        InterfaceC20895416iz interfaceC20895416iz = this.LJII;
        return iHashCode3 + (interfaceC20895416iz != null ? interfaceC20895416iz.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RevLinkAudienceLaunchParam(scene=");
        sb.append(this.LIZ);
        sb.append(", channelID=");
        sb.append(this.LIZIZ);
        sb.append(", containerWidth=");
        sb.append(this.LIZJ);
        sb.append(", containerHeight=");
        sb.append(this.LIZLLL);
        sb.append(", enterContent=");
        sb.append(this.LJ);
        sb.append(", guestUID=");
        sb.append(this.LJFF);
        sb.append(", multiLinkAudienceSwitchContext=");
        sb.append(this.LJI);
        sb.append(", pkAudienceSwitchContext=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20870216ev(int i, long j, int i2, int i3, ILinkerEnterContent iLinkerEnterContent, String str, C20871616f9 c20871616f9, C20892016iR c20892016iR, int i4) {
        iLinkerEnterContent = (i4 & 16) != 0 ? null : iLinkerEnterContent;
        str = (i4 & 32) != 0 ? null : str;
        c20871616f9 = (i4 & 64) != 0 ? null : c20871616f9;
        c20892016iR = (i4 & 128) != 0 ? null : c20892016iR;
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = iLinkerEnterContent;
        this.LJFF = str;
        this.LJI = c20871616f9;
        this.LJII = c20892016iR;
    }
}
