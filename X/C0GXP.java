package X;

import android.graphics.drawable.GradientDrawable;
import android.view.ViewOutlineProvider;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GXP, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GXP {
    public final GradientDrawable LIZ;
    public final ViewOutlineProvider LIZIZ;
    public final float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GXP) {
            return CheckNpe.checkEqual(((C0GXP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CreateObjectBgOutline:%s,%s,%s", LIZ());
    }

    public C0GXP(GradientDrawable bg, C08L9 outlineProvider, float f) {
        Intrinsics.checkNotNullParameter(bg, "bg");
        Intrinsics.checkNotNullParameter(outlineProvider, "outlineProvider");
        this.LIZ = bg;
        this.LIZIZ = outlineProvider;
        this.LIZJ = f;
    }
}
