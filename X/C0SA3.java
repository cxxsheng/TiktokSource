package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CreationDataDraftExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SA3, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SA3 {
    public static final AwemeDraft LIZ(BaseShortVideoContext baseShortVideoContext) {
        AwemeDraft awemeDraftLIZLLL;
        boolean z;
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "<this>");
        if (baseShortVideoContext instanceof VideoPublishEditModel) {
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) baseShortVideoContext;
            Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
            C2317371Fga.LJIIL.getClass();
            C748360THb c748360THb = new C748360THb();
            if (videoPublishEditModel.isPrivate() == 1) {
                z = true;
            } else {
                z = false;
            }
            c748360THb.LIZ(Boolean.valueOf(z));
            awemeDraftLIZLLL = C2268221DjV.LIZ().LJIIZILJ().LJIIL(videoPublishEditModel, "VideoPublishFragment", "DraftRefactor");
            awemeDraftLIZLLL.LJIIJ(System.currentTimeMillis());
            if (videoPublishEditModel.needPoiData && TextUtils.isEmpty(videoPublishEditModel.poiData)) {
                awemeDraftLIZLLL.LLLLZ(C1GAI.LIZLLL(9));
            }
        } else if (baseShortVideoContext instanceof CreationData) {
            awemeDraftLIZLLL = CreationDataDraftExtKt.LIZLLL(null, (CreationData) baseShortVideoContext, "DraftRefactor");
        } else {
            throw new IllegalStateException();
        }
        if (awemeDraftLIZLLL.LIZIZ().length() == 0) {
            String strLJJIJIIJI = awemeDraftLIZLLL.LJJIJIIJI();
            Intrinsics.checkNotNullExpressionValue(strLJJIJIIJI, "getDraftPrimaryKey(...)");
            awemeDraftLIZLLL.LJIIIIZZ(strLJJIJIIJI);
        }
        return awemeDraftLIZLLL;
    }
}
