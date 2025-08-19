package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditDuetModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.model.AnchorNoteModel;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.poi.POIModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0TKI, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TKI {
    public static final void LIZIZ(VideoPublishEditModel videoPublishEditModel, AnchorStage type, String msg, C0TKL c0tkl) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (EditorPerfOptSwitch.LIZ().getPublishTaskForbidAnchorNoteOpt()) {
            return;
        }
        C0TKL c0tkl2 = new C0TKL(videoPublishEditModel.getStickers(), videoPublishEditModel.contributionHotSpot, null, MobUtilsKt.LJJJJZI(videoPublishEditModel));
        CommerceModel commerceModel = videoPublishEditModel.getCommerceModel();
        POIModel pOIModel = videoPublishEditModel.getPOIModel();
        MainBusinessContext mainBusinessContext = videoPublishEditModel.getMainBusinessContext();
        MicroAppModel microAppModel = videoPublishEditModel.microAppModel;
        EditDuetModel editDuetModel = videoPublishEditModel.getEditDuetModel();
        if (c0tkl != null) {
            c0tkl2 = c0tkl;
        }
        AnchorNoteModel anchorNoteModel = videoPublishEditModel.getAnchorNoteModel();
        if (anchorNoteModel == null) {
            anchorNoteModel = new AnchorNoteModel("", "", "", new ArrayList());
        }
        C0TKJ.LIZIZ(type, msg, new C0TKK(commerceModel, pOIModel, mainBusinessContext, microAppModel, editDuetModel, c0tkl2, anchorNoteModel));
        videoPublishEditModel.setAnchorNoteModel(anchorNoteModel);
    }

    public static final void LIZJ(CreationData creationData, AnchorStage type, String msg, C0TKL c0tkl) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (EditorPerfOptSwitch.LIZ().getPublishTaskForbidAnchorNoteOpt()) {
            return;
        }
        C0TKL c0tkl2 = new C0TKL(CreationReviewerExtKt.LJJIJIIJI(creationData), creationData.getHotSpotModel().getContributionHotSpot(), null, "");
        CommerceModel commerceModel = creationData.getCommerceModel();
        POIModel pOIModel = creationData.getPOIModel();
        MainBusinessContext mainBusinessContext = creationData.getMainBusinessContext();
        MicroAppModel microAppModel = creationData.getMiniAppModel().getMicroAppModel();
        EditDuetModel editDuetModel = creationData.getEditDuetModel();
        if (c0tkl != null) {
            c0tkl2 = c0tkl;
        }
        AnchorNoteModel anchorNoteModel = creationData.getAnchorNoteModel();
        C0TKJ.LIZIZ(type, msg, new C0TKK(commerceModel, pOIModel, mainBusinessContext, microAppModel, editDuetModel, c0tkl2, anchorNoteModel));
        Intrinsics.checkNotNull(anchorNoteModel);
        creationData.setAnchorNoteModel(anchorNoteModel);
    }

    public static final void LIZ(ShortVideoContext shortVideoContext, AnchorStage type, String msg, C0TKL c0tkl) {
        boolean z;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (EditorPerfOptSwitch.LIZ().getPublishTaskForbidAnchorNoteOpt()) {
            return;
        }
        ShortVideoSegments shortVideoSegmentsLIZLLL = shortVideoContext.LIZLLL();
        if (shortVideoSegmentsLIZLLL != null && !shortVideoSegmentsLIZLLL.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        String presetEffectId = "";
        if (!z) {
            Iterator<TimeSpeedModelExtension> it = shortVideoContext.LIZLLL().iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                TimeSpeedModelExtension next = it.next();
                if (next.getStickerId() != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(presetEffectId);
                    sb.append(next.getStickerId());
                    sb.append(',');
                    presetEffectId = StringBuilderCache.release(sb);
                }
            }
            presetEffectId = StringsKt___StringsKt.dropLast(presetEffectId, 1);
        } else {
            String str = shortVideoContext.C1;
            if (str != null && str.length() != 0) {
                presetEffectId = shortVideoContext.C1;
                Intrinsics.checkNotNullExpressionValue(presetEffectId, "presetEffectId");
            }
        }
        C0TKL c0tkl2 = new C0TKL(presetEffectId, shortVideoContext.Z4, null, shortVideoContext.t4);
        CommerceModel commerceModel = shortVideoContext.L0;
        POIModel pOIModel = shortVideoContext.P;
        MicroAppModel microAppModel = shortVideoContext.k4;
        EditDuetModel editDuetModelLIZIZ = C0TO8.LIZIZ(shortVideoContext);
        if (c0tkl != null) {
            c0tkl2 = c0tkl;
        }
        AnchorNoteModel anchorNoteModelLJ = shortVideoContext.LJ();
        if (anchorNoteModelLJ == null) {
            anchorNoteModelLJ = new AnchorNoteModel("", "", "", new ArrayList());
        }
        C0TKJ.LIZIZ(type, msg, new C0TKK(commerceModel, pOIModel, null, microAppModel, editDuetModelLIZIZ, c0tkl2, anchorNoteModelLJ));
        shortVideoContext.W = anchorNoteModelLJ;
    }
}
