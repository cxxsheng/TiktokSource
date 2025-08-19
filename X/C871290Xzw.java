package X;

import android.view.View;
import com.ss.android.ugc.aweme.search.components.media.normal.SearchTouchActionView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xzw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C871290Xzw {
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
        if (obj instanceof C871290Xzw) {
            return CheckNpe.checkEqual(((C871290Xzw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchTouchActionView$ActionData:%s,%s,%s", LIZ());
    }

    public C871290Xzw(SearchTouchActionView view, float f, float f2) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
