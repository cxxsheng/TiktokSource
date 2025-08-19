package X;

import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uyi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794090Uyi {
    public final String LIZ;
    public final String LIZIZ;
    public final Scene LIZJ;
    public final Step LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C794090Uyi) {
            return CheckNpe.checkEqual(((C794090Uyi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PhoneSmsForceBindAfterUpSmsTransformer$Params:%s,%s,%s,%s", LIZ());
    }

    public C794090Uyi(Scene scene, Step step, String profileKey, String verifyTicket) {
        Intrinsics.checkNotNullParameter(profileKey, "profileKey");
        Intrinsics.checkNotNullParameter(verifyTicket, "verifyTicket");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZ = profileKey;
        this.LIZIZ = verifyTicket;
        this.LIZJ = scene;
        this.LIZLLL = step;
    }
}
