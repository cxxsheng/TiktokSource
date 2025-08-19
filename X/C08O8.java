package X;

import android.widget.FrameLayout;
import android.widget.TextView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08O8, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08O8 {
    public final FrameLayout LIZ;
    public final TextView LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C08O8) {
            return CheckNpe.checkEqual(((C08O8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XrFeedShareDebugInfoViewController$ViewComponent:%s,%s", LIZ());
    }

    public C08O8(FrameLayout rootView, TextView textView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(textView, "textView");
        this.LIZ = rootView;
        this.LIZIZ = textView;
    }
}
