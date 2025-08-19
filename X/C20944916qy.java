package X;

import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16qy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20944916qy {
    public final IRoom LIZ;
    public final ILinkInviteResult LIZIZ;
    public final int LIZJ;
    public final C20986916xk LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20944916qy)) {
            return false;
        }
        C20944916qy c20944916qy = (C20944916qy) obj;
        return Intrinsics.areEqual(this.LIZ, c20944916qy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20944916qy.LIZIZ) && this.LIZJ == c20944916qy.LIZJ && Intrinsics.areEqual(this.LIZLLL, c20944916qy.LIZLLL);
    }

    public final int hashCode() {
        IRoom iRoom = this.LIZ;
        return ((((((iRoom == null ? 0 : iRoom.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InviteSuccessEvent(targetRoom=");
        sb.append(this.LIZ);
        sb.append(", inviteResult=");
        sb.append(this.LIZIZ);
        sb.append(", typeInvite=");
        sb.append(this.LIZJ);
        sb.append(", inviteParams=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20944916qy(IRoom iRoom, ILinkInviteResult inviteResult, int i, C20986916xk inviteParams) {
        Intrinsics.checkNotNullParameter(inviteResult, "inviteResult");
        Intrinsics.checkNotNullParameter(inviteParams, "inviteParams");
        this.LIZ = iRoom;
        this.LIZIZ = inviteResult;
        this.LIZJ = i;
        this.LIZLLL = inviteParams;
    }
}
