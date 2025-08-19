package X;

import com.bytedance.ies.ugc.aweme.classroom.course.video.speed.PlaySpeedMode;

/* renamed from: X.0WvN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842980WvN {
    public static PlaySpeedMode LIZJ(float f) {
        if (LIZ(f, 0.75f)) {
            return PlaySpeedMode.ZERO_POINT_SEVENTY_FIVE;
        }
        if (LIZ(f, 1.0f)) {
            return PlaySpeedMode.ONE;
        }
        if (LIZ(f, 1.25f)) {
            return PlaySpeedMode.ONE_POINT_TWENTY_FIVE;
        }
        if (LIZ(f, 1.5f)) {
            return PlaySpeedMode.ONE_POINT_FIVE;
        }
        if (LIZ(f, 2.0f)) {
            return PlaySpeedMode.TWO;
        }
        return PlaySpeedMode.ONE;
    }

    public static boolean LIZ(float f, float f2) {
        if (Math.abs(f - f2) < 0.001f) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.drawable.Drawable LIZIZ(android.content.Context r2, com.bytedance.ies.ugc.aweme.classroom.course.video.speed.PlaySpeedMode r3) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "speedMode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int[] r1 = X.C842990WvO.LIZ
            int r0 = r3.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L35
            r0 = 2
            if (r1 == r0) goto L31
            r0 = 3
            if (r1 == r0) goto L2d
            r0 = 4
            if (r1 == r0) goto L29
            r0 = 5
            if (r1 != r0) goto L31
            r0 = 2131234883(0x7f081043, float:1.8085944E38)
        L24:
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r2, r0)
            return r0
        L29:
            r0 = 2131234882(0x7f081042, float:1.8085942E38)
            goto L24
        L2d:
            r0 = 2131234881(0x7f081041, float:1.808594E38)
            goto L24
        L31:
            r0 = 2131234880(0x7f081040, float:1.8085938E38)
            goto L24
        L35:
            r0 = 2131234879(0x7f08103f, float:1.8085936E38)
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C842980WvN.LIZIZ(android.content.Context, com.bytedance.ies.ugc.aweme.classroom.course.video.speed.PlaySpeedMode):android.graphics.drawable.Drawable");
    }
}
