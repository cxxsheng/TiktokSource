package X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.common.Priority;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F83, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F83 {
    public static final int LIZ(C0F8A c0f8a) {
        Intrinsics.checkNotNullParameter(c0f8a, "<this>");
        if (c0f8a instanceof C0F84) {
            return ((C0F84) c0f8a).LIZ.LIZ;
        }
        return 0;
    }

    public static final Priority LIZJ(C0F88 c0f88) {
        Intrinsics.checkNotNullParameter(c0f88, "<this>");
        if (c0f88 instanceof C0F82) {
            return Priority.MEDIUM;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final ScalingUtils.ScaleType LIZLLL(C0F4K c0f4k) {
        C0F4O c0f4o;
        if (c0f4k != null) {
            c0f4o = c0f4k.LIZ;
        } else {
            c0f4o = null;
        }
        C0F4O.LIZ.getClass();
        if (Intrinsics.areEqual(c0f4o, C0F4J.LIZIZ)) {
            return ScalingUtils.ScaleType.CENTER_CROP;
        }
        if (Intrinsics.areEqual(c0f4o, C0F4J.LIZJ)) {
            return ScalingUtils.ScaleType.FIT_CENTER;
        }
        if (Intrinsics.areEqual(c0f4o, C0F4J.LIZLLL)) {
            return ScalingUtils.ScaleType.CENTER_INSIDE;
        }
        if (!Intrinsics.areEqual(c0f4o, C0F4J.LJ)) {
            return null;
        }
        return ScalingUtils.ScaleType.FIT_XY;
    }

    public static final Drawable LIZIZ(C0F8A c0f8a, Context context) {
        Intrinsics.checkNotNullParameter(c0f8a, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (c0f8a instanceof C0F84) {
            return context.getDrawable(((C0F84) c0f8a).LIZ.LIZ);
        }
        if (c0f8a instanceof C0F86) {
            return new ColorDrawable((int) ((C0F86) c0f8a).LIZ);
        }
        return null;
    }
}
