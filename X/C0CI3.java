package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CI3, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CI3 {
    public final String LIZ;
    public View LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final boolean LJ;
    public long LJFF;
    public final int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CI3)) {
            return false;
        }
        C0CI3 c0ci3 = (C0CI3) obj;
        return Intrinsics.areEqual(this.LIZ, c0ci3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ci3.LIZIZ) && this.LIZJ == c0ci3.LIZJ && this.LIZLLL == c0ci3.LIZLLL && this.LJ == c0ci3.LJ && this.LJFF == c0ci3.LJFF && this.LJI == c0ci3.LJI;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        View view = this.LIZIZ;
        int iHashCode2 = (((((((iHashCode + (view == null ? 0 : view.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        long j = this.LJFF;
        return ((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RtcRemoteUserInfo(interactId=");
        sb.append(this.LIZ);
        sb.append(", surfaceView=");
        sb.append(this.LIZIZ);
        sb.append(", isVideoMute=");
        sb.append(this.LIZJ);
        sb.append(", isAudioMute=");
        sb.append(this.LIZLLL);
        sb.append(", isTalking=");
        sb.append(this.LJ);
        sb.append(", lastTalkingTime=");
        sb.append(this.LJFF);
        sb.append(", localUserOnlineStatus=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0CI3(String str, boolean z, boolean z2, int i) {
        this(str, null, z, z2, false, 0L, i);
    }

    public C0CI3(String interactId, View view, boolean z, boolean z2, boolean z3, long j, int i) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        this.LIZ = interactId;
        this.LIZIZ = view;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = j;
        this.LJI = i;
    }

    public static C0CI3 LIZ(C0CI3 c0ci3, View view, boolean z, boolean z2, boolean z3, int i, int i2) {
        String interactId;
        long j;
        int i3 = i;
        boolean z4 = z3;
        boolean z5 = z2;
        boolean z6 = z;
        View view2 = view;
        if ((i2 & 1) != 0) {
            interactId = c0ci3.LIZ;
        } else {
            interactId = null;
        }
        if ((i2 & 2) != 0) {
            view2 = c0ci3.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            z6 = c0ci3.LIZJ;
        }
        if ((i2 & 8) != 0) {
            z5 = c0ci3.LIZLLL;
        }
        if ((i2 & 16) != 0) {
            z4 = c0ci3.LJ;
        }
        if ((i2 & 32) != 0) {
            j = c0ci3.LJFF;
        } else {
            j = 0;
        }
        if ((i2 & 64) != 0) {
            i3 = c0ci3.LJI;
        }
        c0ci3.getClass();
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        return new C0CI3(interactId, view2, z6, z5, z4, j, i3);
    }
}
