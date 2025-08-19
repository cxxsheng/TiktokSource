package X;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.creative.RecordSegmentStickerModel;
import com.ss.ugc.aweme.creative.RecordStickerModel;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GfG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425310GfG {
    public static final boolean LIZIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!CreationReviewerExtKt.LLIZLLLIL(creationData) && !LIZ(creationData)) {
            return false;
        }
        return true;
    }

    public static final boolean LIZ(CreationData creationData) {
        RecordStickerModel recordStickerModel;
        List<RecordSegmentStickerModel> segmentStickerModels;
        RecordSegmentStickerModel recordSegmentStickerModel;
        String aigcType;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (CreationReviewerExtKt.LLIZLLLIL(creationData) || (recordStickerModel = creationData.getRecordPropModel().getRecordStickerModel()) == null || (segmentStickerModels = recordStickerModel.getSegmentStickerModels()) == null || (recordSegmentStickerModel = (RecordSegmentStickerModel) CollectionsKt___CollectionsKt.lastOrNull((List) segmentStickerModels)) == null || (aigcType = recordSegmentStickerModel.getAigcType()) == null || !StringExtKt.isNotNullOrEmpty(aigcType)) {
            return false;
        }
        return true;
    }
}
