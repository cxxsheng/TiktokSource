package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JFA, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JFA {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0JFA) {
            return CheckNpe.checkEqual(((C0JFA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CloudMiniGameTipConfig:%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C0JFA(String str, String str2, String str3) {
        this(str, str2, "", str3);
    }

    public C0JFA(String title, String subTitle, String positiveBtnTitle, String negativeBtnTitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(positiveBtnTitle, "positiveBtnTitle");
        Intrinsics.checkNotNullParameter(negativeBtnTitle, "negativeBtnTitle");
        this.LIZ = title;
        this.LIZIZ = subTitle;
        this.LIZJ = positiveBtnTitle;
        this.LIZLLL = negativeBtnTitle;
    }
}
