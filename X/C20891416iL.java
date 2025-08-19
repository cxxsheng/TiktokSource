package X;

import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16iL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20891416iL implements InterfaceC20864116dw {
    public final C20941616qR LIZ;
    public C20906116ki LIZIZ;
    public final IClientAttachedInfo LIZJ;
    public final IBattleAttachedInfo LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20891416iL)) {
            return false;
        }
        C20891416iL c20891416iL = (C20891416iL) obj;
        return Intrinsics.areEqual(this.LIZ, c20891416iL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20891416iL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20891416iL.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20891416iL.LIZLLL) && Intrinsics.areEqual(this.LJ, c20891416iL.LJ);
    }

    public final int hashCode() {
        C20941616qR c20941616qR = this.LIZ;
        int iHashCode = (c20941616qR == null ? 0 : c20941616qR.hashCode()) * 31;
        C20906116ki c20906116ki = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c20906116ki == null ? 0 : c20906116ki.hashCode())) * 31;
        IClientAttachedInfo iClientAttachedInfo = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (iClientAttachedInfo == null ? 0 : iClientAttachedInfo.hashCode())) * 31;
        IBattleAttachedInfo iBattleAttachedInfo = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (iBattleAttachedInfo == null ? 0 : iBattleAttachedInfo.hashCode())) * 31;
        String str = this.LJ;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiLinkAnchorLaunchContext(launchParameters=");
        sb.append(this.LIZ);
        sb.append(", connectionContext=");
        sb.append(this.LIZIZ);
        sb.append(", clientAttachedInfo=");
        sb.append(this.LIZJ);
        sb.append(", battleAttachedInfo=");
        sb.append(this.LIZLLL);
        sb.append(", eventTrackingInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20891416iL(C20941616qR c20941616qR, C20906116ki c20906116ki, IClientAttachedInfo iClientAttachedInfo, IBattleAttachedInfo iBattleAttachedInfo, String str) {
        this.LIZ = c20941616qR;
        this.LIZIZ = c20906116ki;
        this.LIZJ = iClientAttachedInfo;
        this.LIZLLL = iBattleAttachedInfo;
        this.LJ = str;
    }
}
