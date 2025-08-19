package X;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0joW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299570joW {
    public final ViewGroup LIZ;
    public final ImageView LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1299570joW) {
            return CheckNpe.checkEqual(((C1299570joW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShareCreateGroupPayload:%s,%s,%s", LIZ());
    }

    public C1299570joW(ViewGroup layout, ImageView ivCheck) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(ivCheck, "ivCheck");
        this.LIZ = layout;
        this.LIZIZ = ivCheck;
        this.LIZJ = false;
    }
}
