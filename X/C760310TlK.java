package X;

import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TlK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760310TlK {
    public static final boolean LIZ(ClipCropDecoration clipCropDecoration) {
        Intrinsics.checkNotNullParameter(clipCropDecoration, "<this>");
        if (clipCropDecoration.getLeftTopPoint() != null && !Intrinsics.areEqual(clipCropDecoration.getLeftTopPoint(), C730310Se2.LIZ) && (clipCropDecoration.getLeftTopPoint().getFirst().floatValue() != 0.0f || clipCropDecoration.getLeftTopPoint().getSecond().floatValue() != 0.0f)) {
            return true;
        }
        if (clipCropDecoration.getRightBottomPoint() != null && !Intrinsics.areEqual(clipCropDecoration.getRightBottomPoint(), C730310Se2.LIZ) && (clipCropDecoration.getRightBottomPoint().getFirst().floatValue() != 1.0f || clipCropDecoration.getRightBottomPoint().getSecond().floatValue() != 1.0f)) {
            return true;
        }
        return false;
    }
}
