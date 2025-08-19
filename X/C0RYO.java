package X;

import com.ss.android.ugc.aweme.publish.HealthScoreSwitch;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.ugc.aweme.creative.RecordModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RYO, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RYO {
    public static final String LIZ(BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "<this>");
        if (baseShortVideoContext.realFromDraft()) {
            return baseShortVideoContext.getRecordModel().getCreationSourceFrom();
        }
        String creationSourceFrom = baseShortVideoContext.getRecordModel().getCreationSourceFrom();
        if (creationSourceFrom != null && creationSourceFrom.length() > 0) {
            return creationSourceFrom;
        }
        return "shoot_from_third";
    }

    public static final void LIZIZ(BaseShortVideoContext baseShortVideoContext, String from) {
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "<this>");
        Intrinsics.checkNotNullParameter(from, "from");
        RecordModel recordModel = baseShortVideoContext.getRecordModel();
        Intrinsics.checkNotNullExpressionValue(recordModel, "getRecordModel(...)");
        LIZLLL(recordModel, baseShortVideoContext.realFromDraft(), from);
    }

    public static final void LIZJ(ShortVideoContext shortVideoContext, String from) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Intrinsics.checkNotNullParameter(from, "from");
        RecordModel recordModelLJIJJ = shortVideoContext.LJIJJ();
        Intrinsics.checkNotNullExpressionValue(recordModelLJIJJ, "getRecordModel(...)");
        LIZLLL(recordModelLJIJJ, false, from);
    }

    public static final void LIZLLL(RecordModel recordModel, boolean z, String str) {
        if (HealthScoreSwitch.LIZ().LIZJ()) {
            if (!z) {
                if (!Intrinsics.areEqual(str, "shoot") && !Intrinsics.areEqual(str, "album")) {
                    String creationSourceFrom = recordModel.getCreationSourceFrom();
                    if (creationSourceFrom == null || creationSourceFrom.length() == 0) {
                        recordModel.setCreationSourceFrom(str);
                        return;
                    }
                    return;
                }
                recordModel.setCreationSourceFrom(str);
                return;
            }
            return;
        }
        recordModel.setCreationSourceFrom(null);
    }
}
