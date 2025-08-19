package X;

import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.im.abtest.ImMediaDataSetting;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M6N, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M6N {
    public static final int LIZ;

    static {
        ImMediaDataSetting.LIZIZ();
        LIZ = ImMediaDataSetting.LIZIZ().LJIIIZ();
    }

    public static final int LIZIZ() {
        int iLJIIIIZZ = ImMediaDataSetting.LIZIZ().LJIIIIZZ();
        Context contextLIZJ = C1740710vI2.LIZJ();
        return (DuxUnitExtensionKt.LIZJ(contextLIZJ) - (((int) UIUtils.dip2Px(contextLIZJ, 1.0f)) * (iLJIIIIZZ - 1))) / iLJIIIIZZ;
    }

    public static final Pair<Integer, Integer> LIZ(MediaModel mediaModel) {
        Intrinsics.checkNotNullParameter(mediaModel, "<this>");
        if (mediaModel.getWidth() > 0 && mediaModel.getHeight() > 0) {
            if (mediaModel.getHeight() > mediaModel.getWidth()) {
                int i = LIZ;
                return new Pair<>(Integer.valueOf((mediaModel.getWidth() * i) / mediaModel.getHeight()), Integer.valueOf(i));
            }
            int i2 = LIZ;
            return new Pair<>(Integer.valueOf(i2), Integer.valueOf((i2 * mediaModel.getHeight()) / mediaModel.getWidth()));
        }
        int iLIZIZ = LIZIZ();
        return new Pair<>(Integer.valueOf(iLIZIZ), Integer.valueOf(iLIZIZ));
    }
}
