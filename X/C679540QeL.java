package X;

import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QeL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679540QeL {
    public final C810802zP LIZ;
    public final C679550QeM LIZIZ;
    public final JediBooleanEvent LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C679540QeL)) {
            return false;
        }
        C679540QeL c679540QeL = (C679540QeL) obj;
        return Intrinsics.areEqual(this.LIZ, c679540QeL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c679540QeL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c679540QeL.LIZJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniUserGuideStates(showQuickPublishPrompt=");
        sb.append(this.LIZ);
        sb.append(", showSlidesPrompt=");
        sb.append(this.LIZIZ);
        sb.append(", showSlideEffectPrompt=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C679540QeL() {
        this(null, null, null);
    }

    public final int hashCode() {
        int iHashCode;
        C810802zP c810802zP = this.LIZ;
        if (c810802zP == null) {
            C679550QeM c679550QeM = this.LIZIZ;
            int iHashCode2 = 0;
            if (c679550QeM == null) {
                iHashCode = 0;
            } else {
                iHashCode = c679550QeM.hashCode();
            }
            int i = iHashCode * 31;
            JediBooleanEvent jediBooleanEvent = this.LIZJ;
            if (jediBooleanEvent != null) {
                iHashCode2 = jediBooleanEvent.hashCode();
            }
            return i + iHashCode2;
        }
        c810802zP.getClass();
        throw null;
    }

    public C679540QeL(C810802zP c810802zP, C679550QeM c679550QeM, JediBooleanEvent jediBooleanEvent) {
        this.LIZ = c810802zP;
        this.LIZIZ = c679550QeM;
        this.LIZJ = jediBooleanEvent;
    }

    public static C679540QeL LIZ(C679540QeL c679540QeL, C679550QeM c679550QeM, JediBooleanEvent jediBooleanEvent, int i) {
        C810802zP c810802zP;
        if ((i & 1) != 0) {
            c810802zP = c679540QeL.LIZ;
        } else {
            c810802zP = null;
        }
        if ((i & 2) != 0) {
            c679550QeM = c679540QeL.LIZIZ;
        }
        if ((i & 4) != 0) {
            jediBooleanEvent = c679540QeL.LIZJ;
        }
        c679540QeL.getClass();
        return new C679540QeL(c810802zP, c679550QeM, jediBooleanEvent);
    }
}
