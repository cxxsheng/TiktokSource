package X;

import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.ImageStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.InfoStickerParams;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S0o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718590S0o {
    public static final StickerItemModel LIZ(ImageStickerParams imageStickerParams) {
        float rotation;
        String str;
        Intrinsics.checkNotNullParameter(imageStickerParams, "<this>");
        StickerItemModel stickerItemModel = new StickerItemModel("", imageStickerParams.a, null, -imageStickerParams.getLayer(), true, (int) imageStickerParams.getStartTime(), (int) imageStickerParams.getEndTime(), 11);
        stickerItemModel.uuid = imageStickerParams.getUuid();
        stickerItemModel.currentOffsetX = imageStickerParams.getX();
        stickerItemModel.currentOffsetY = imageStickerParams.getY();
        stickerItemModel.scale = imageStickerParams.getScale();
        if (imageStickerParams.getRotation() == 0.0f) {
            rotation = imageStickerParams.getRotation();
        } else {
            rotation = -imageStickerParams.getRotation();
        }
        stickerItemModel.rotateAngle = rotation;
        stickerItemModel.uiStartTime = (int) imageStickerParams.getStartTime();
        stickerItemModel.uiEndTime = (int) imageStickerParams.getEndTime();
        stickerItemModel.pinAlgorithmFile = imageStickerParams.d;
        stickerItemModel.isPin = false;
        stickerItemModel.maxScale = 11.0f;
        stickerItemModel.minScale = 0.4f;
        stickerItemModel.inPixelTemplate = StringExtKt.isNotNullOrEmpty(imageStickerParams.getPresetUUIDs());
        stickerItemModel.x = imageStickerParams.getX();
        stickerItemModel.y = imageStickerParams.getY();
        stickerItemModel.ratio = imageStickerParams.getRotation();
        stickerItemModel.iconUrl = imageStickerParams.getPreviewIconPath();
        boolean zIsNotNullOrEmpty = StringExtKt.isNotNullOrEmpty(imageStickerParams.getPresetUUIDs());
        if (StringExtKt.isNotNullOrEmpty(imageStickerParams.getPresetUUIDs())) {
            str = "pixel_template";
        } else {
            str = "";
        }
        stickerItemModel.stickerMobParams = new StickerMobParams("", str, -1, "", "", "", "", "", false, false, "", -1, 0, "", "", zIsNotNullOrEmpty, false, false, false, false, null, null);
        return stickerItemModel;
    }

    public static final StickerItemModel LIZIZ(InfoStickerParams infoStickerParams, CreationData creationData) {
        int i;
        float rotation;
        Intrinsics.checkNotNullParameter(infoStickerParams, "<this>");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        String stickerId = infoStickerParams.getStickerId();
        String str = "";
        if (stickerId == null) {
            stickerId = "";
        }
        String path = infoStickerParams.getPath();
        int i2 = -infoStickerParams.getLayer();
        int startTime = (int) infoStickerParams.getStartTime();
        int endTime = (int) infoStickerParams.getEndTime();
        if (infoStickerParams.getType() == BaseStickerParams.Type.AUTO_SUBTITLE) {
            i = 5;
        } else {
            i = 0;
        }
        StickerItemModel stickerItemModel = new StickerItemModel(stickerId, path, null, i2, true, startTime, endTime, i);
        stickerItemModel.uuid = infoStickerParams.getUuid();
        stickerItemModel.currentOffsetX = infoStickerParams.getX();
        stickerItemModel.currentOffsetY = infoStickerParams.getY();
        stickerItemModel.scale = infoStickerParams.getScale();
        if (infoStickerParams.getRotation() == 0.0f) {
            rotation = infoStickerParams.getRotation();
        } else {
            rotation = -infoStickerParams.getRotation();
        }
        stickerItemModel.rotateAngle = rotation;
        stickerItemModel.uiStartTime = (int) infoStickerParams.getStartTime();
        stickerItemModel.uiEndTime = (int) infoStickerParams.getEndTime();
        stickerItemModel.pinAlgorithmFile = infoStickerParams.getPinFile();
        stickerItemModel.isPin = false;
        stickerItemModel.maxScale = 11.0f;
        stickerItemModel.minScale = 0.4f;
        stickerItemModel.inPixelTemplate = StringExtKt.isNotNullOrEmpty(infoStickerParams.getPresetUUIDs());
        stickerItemModel.x = infoStickerParams.getX();
        stickerItemModel.y = infoStickerParams.getY();
        stickerItemModel.ratio = infoStickerParams.getRotation();
        stickerItemModel.iconUrl = infoStickerParams.getPreviewIconPath();
        Pair<String, String> pairLJJJJL = MobUtilsKt.LJJJJL(creationData);
        String first = pairLJJJJL.getFirst();
        String second = pairLJJJJL.getSecond();
        boolean zIsNotNullOrEmpty = StringExtKt.isNotNullOrEmpty(infoStickerParams.getPresetUUIDs());
        if (StringExtKt.isNotNullOrEmpty(infoStickerParams.getPresetUUIDs())) {
            str = "pixel_template";
        }
        stickerItemModel.stickerMobParams = new StickerMobParams("", str, -1, "", "", "", "", "", false, false, "", -1, 0, "", "", zIsNotNullOrEmpty, false, false, false, false, first, second);
        return stickerItemModel;
    }
}
