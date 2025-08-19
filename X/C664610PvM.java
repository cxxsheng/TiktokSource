package X;

import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PvM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664610PvM {
    public final boolean LIZ;
    public final EnlargeGuestInfo.EnlargeGuestType LIZIZ;
    public final boolean LIZJ;

    public C664610PvM() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C664610PvM) {
            return CheckNpe.checkEqual(((C664610PvM) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayModeStateItem:%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C664610PvM(int i) {
        this(false, EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Unkown, false);
    }

    public C664610PvM(boolean z, EnlargeGuestInfo.EnlargeGuestType enlargeGuestType, boolean z2) {
        Intrinsics.checkNotNullParameter(enlargeGuestType, "enlargeGuestType");
        this.LIZ = z;
        this.LIZIZ = enlargeGuestType;
        this.LIZJ = z2;
    }

    public static C664610PvM LIZ(C664610PvM c664610PvM, boolean z, EnlargeGuestInfo.EnlargeGuestType enlargeGuestType, boolean z2, int i) {
        if ((i & 1) != 0) {
            z = c664610PvM.LIZ;
        }
        if ((i & 2) != 0) {
            enlargeGuestType = c664610PvM.LIZIZ;
        }
        if ((i & 4) != 0) {
            z2 = c664610PvM.LIZJ;
        }
        c664610PvM.getClass();
        Intrinsics.checkNotNullParameter(enlargeGuestType, "enlargeGuestType");
        return new C664610PvM(z, enlargeGuestType, z2);
    }
}
