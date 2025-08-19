package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SbV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728740SbV {
    public final View LIZ;
    public final float LIZIZ;
    public final float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C728740SbV) {
            return CheckNpe.checkEqual(((C728740SbV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublishFakeFeedView$ViewProperty:%s,%s,%s", LIZ());
    }

    public C728740SbV(View view, float f, int i) {
        float f2;
        if ((i & 2) != 0) {
            f2 = 0.5f;
        } else {
            f2 = 0.0f;
        }
        f = (i & 4) != 0 ? 1.0f : f;
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = f2;
        this.LIZJ = f;
    }
}
