package X;

import android.graphics.PointF;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.Pair;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0QVF, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QVF {
    public static final Pair<PointF, PointF> LIZ = new Pair<>(new PointF(0.445f, 0.05f), new PointF(0.55f, 0.95f));

    public static final boolean LIZ(MyMediaModel myMediaModel) {
        if (myMediaModel == null) {
            return false;
        }
        if (FileUtils.LIZJ(myMediaModel.getEditedFileLocalUriPath())) {
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(myMediaModel.getEditedWidth(), myMediaModel.getEditedHeight());
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(myMediaModel.getEditedWidth(), myMediaModel.getEditedHeight());
            if (iCoerceAtLeast < 8192 && iCoerceAtMost < 4320) {
                return false;
            }
            return true;
        }
        int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(myMediaModel.getWidth(), myMediaModel.getHeight());
        int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(myMediaModel.getWidth(), myMediaModel.getHeight());
        if (iCoerceAtLeast2 < 8192 && iCoerceAtMost2 < 4320) {
            return false;
        }
        return true;
    }
}
