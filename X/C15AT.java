package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15AT, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C15AT implements State {
    public final boolean a;
    public final CharSequence b;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.a), this.b};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C15AT) {
            return CheckNpe.checkEqual(((C15AT) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NoticePushGuideState:%s,%s", LIZIZ());
    }

    public C15AT(CharSequence guideText, boolean z) {
        Intrinsics.checkNotNullParameter(guideText, "guideText");
        this.a = z;
        this.b = guideText;
    }

    public static C15AT LIZ(C15AT c15at, boolean z, CharSequence guideText, int i) {
        if ((i & 1) != 0) {
            z = c15at.a;
        }
        if ((i & 2) != 0) {
            guideText = c15at.b;
        }
        c15at.getClass();
        Intrinsics.checkNotNullParameter(guideText, "guideText");
        return new C15AT(guideText, z);
    }
}
