package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Uq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21590119Uq {
    public final View.OnLayoutChangeListener LIZ;
    public final View.OnAttachStateChangeListener LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21590119Uq) {
            return CheckNpe.checkEqual(((C21590119Uq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChapterNavigationHelper$TouchDelegateListeners:%s,%s", LIZ());
    }

    public C21590119Uq(C045L layoutChangeListener, ViewOnAttachStateChangeListenerC21590219Ur attachStateChangeListener) {
        Intrinsics.checkNotNullParameter(layoutChangeListener, "layoutChangeListener");
        Intrinsics.checkNotNullParameter(attachStateChangeListener, "attachStateChangeListener");
        this.LIZ = layoutChangeListener;
        this.LIZIZ = attachStateChangeListener;
    }
}
