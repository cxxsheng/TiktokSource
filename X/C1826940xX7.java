package X;

import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xX7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1826940xX7 extends SearchPropMobEvent {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1826940xX7) {
            return CheckNpe.checkEqual(((C1826940xX7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchPropMobEvent$PropSearch:%s,%s,%s,%s,%s", LIZ());
    }

    public C1826940xX7(String enterMethod, String searchKeyword, String searchId, String isSuccess, String duration) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(isSuccess, "isSuccess");
        Intrinsics.checkNotNullParameter(duration, "duration");
        this.LIZ = enterMethod;
        this.LIZIZ = searchKeyword;
        this.LIZJ = searchId;
        this.LIZLLL = isSuccess;
        this.LJ = duration;
    }
}
