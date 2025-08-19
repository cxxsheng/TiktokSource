package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AUl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184441AUl {
    public final AbstractC2184481AUp LIZ;
    public final View LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2184441AUl) {
            return CheckNpe.checkEqual(((C2184441AUl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SimplePanelInfo:%s,%s", LIZ());
    }

    public C2184441AUl(AbstractC2184481AUp panel, View panelLayout) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(panelLayout, "panelLayout");
        this.LIZ = panel;
        this.LIZIZ = panelLayout;
    }
}
