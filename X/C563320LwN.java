package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LwN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563320LwN {
    public WeakReference<View> LIZ;
    public int LIZIZ;
    public boolean LIZJ;

    public C563320LwN() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C563320LwN) {
            return CheckNpe.checkEqual(((C563320LwN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ViewAccessibilityDelegateProcessor$ViewStruct:%s,%s,%s", LIZ());
    }

    public final View LIZIZ() {
        return this.LIZ.get();
    }

    public C563320LwN(WeakReference weakRefView, int i) {
        Intrinsics.checkNotNullParameter(weakRefView, "weakRefView");
        this.LIZ = weakRefView;
        this.LIZIZ = i;
        this.LIZJ = false;
    }
}
