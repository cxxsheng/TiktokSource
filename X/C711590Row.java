package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Row, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C711590Row {
    public static final Pair<String, Integer> LIZIZ(VideoPublishEditModel model) {
        int aiCoverIndex;
        Intrinsics.checkNotNullParameter(model, "model");
        CoverPublishModel coverPublishModel = model.getCoverPublishModel();
        Intrinsics.checkNotNullExpressionValue(coverPublishModel, "getCoverPublishModel(...)");
        String str = "select";
        if (model.isImageEditMode()) {
            aiCoverIndex = model.getCoverPublishModel().getImageCurrentIndex();
            if (aiCoverIndex == 0) {
                str = "default";
            }
        } else if (coverPublishModel.isAiRecommendCover() && coverPublishModel.getAiCoverStartTime() == model.getVideoCoverStartTimeInSeconds() && model.getVideoCoverStartTimeInSeconds() != 0.0f) {
            aiCoverIndex = coverPublishModel.getAiCoverIndex();
            str = "recommend";
        } else {
            if (model.getVideoCoverStartTimeInSeconds() == 0.0f) {
                str = "default";
            }
            aiCoverIndex = 0;
        }
        return new Pair<>(str, Integer.valueOf(aiCoverIndex));
    }

    public static final void LIZ(VideoPublishEditModel model, EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Pair<String, Integer> pairLIZIZ = LIZIZ(model);
        String first = pairLIZIZ.getFirst();
        int iIntValue = pairLIZIZ.getSecond().intValue();
        builder.appendParam("cover_selected_from", first);
        builder.appendParam("cover_frame", iIntValue);
        builder.appendParam("recommend_succeed", 0);
    }
}
