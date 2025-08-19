package X;

import com.bytedance.ies.nle.editor_jni.NLEPreprocessResource;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S0p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718600S0p {
    public static final StickerItemModel LIZ(C714020Rsr c714020Rsr, CreationData creationData) {
        boolean z;
        ArrayList<NLEPreprocessResource> arrayListLJJLIIIJLJLI;
        Intrinsics.checkNotNullParameter(c714020Rsr, "<this>");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        StickerItemModel stickerItemModel = new StickerItemModel("", c714020Rsr.p, null, c714020Rsr.getLayer(), false, (int) c714020Rsr.getStartTime(), (int) c714020Rsr.getEndTime(), 29);
        stickerItemModel.uuid = c714020Rsr.getUuid();
        stickerItemModel.currentOffsetX = c714020Rsr.getX();
        stickerItemModel.currentOffsetY = c714020Rsr.getY();
        stickerItemModel.scale = c714020Rsr.getScale();
        stickerItemModel.rotateAngle = c714020Rsr.getRotation();
        stickerItemModel.uiStartTime = (int) c714020Rsr.getStartTime();
        stickerItemModel.uiEndTime = (int) c714020Rsr.getEndTime();
        stickerItemModel.inPixelTemplate = StringExtKt.isNotNullOrEmpty(c714020Rsr.getPresetUUIDs());
        stickerItemModel.normalizedWidth = c714020Rsr.c;
        stickerItemModel.normalizedHeight = c714020Rsr.d;
        stickerItemModel.x = c714020Rsr.getX();
        stickerItemModel.y = c714020Rsr.getY();
        String shootWay = creationData.getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        String strLJJIL = CreationReviewerExtKt.LJJIL(creationData);
        NLETrackSlot slot = c714020Rsr.getSlot();
        if (slot != null && (arrayListLJJLIIIJLJLI = slot.LJJLIIIJLJLI()) != null && !arrayListLJJLIIIJLJLI.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        stickerItemModel.stickerMobParams = new StickerMobParams("mv_auto", "pixel_template_slot", -1, "", "", "", "", shootWay, false, false, "", -1, 0, strLJJIL, "", false, false, false, !z, false, null, null);
        return stickerItemModel;
    }
}
