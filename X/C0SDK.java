package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.model.ImageTemplateModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SDK, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SDK {
    public static final boolean LIZ(ImageEditBean imageEditBean) {
        Intrinsics.checkNotNullParameter(imageEditBean, "<this>");
        if (!C0SDL.LIZ()) {
            return false;
        }
        ArrayList<ImageStickerItemModel> stickers = imageEditBean.getStickerInfo().getStickers();
        if (!(stickers instanceof Collection) || !stickers.isEmpty()) {
            Iterator<ImageStickerItemModel> it = stickers.iterator();
            while (it.hasNext()) {
                if (it.next().getType() == 2) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final boolean LIZIZ(ImageEditBean imageEditBean) {
        String templateId;
        Intrinsics.checkNotNullParameter(imageEditBean, "<this>");
        if (imageEditBean.getHdrInfo().getEnableHDRNet() || imageEditBean.getFilterInfo().getFilterId().length() > 0 || (!imageEditBean.getStickerInfo().getStickers().isEmpty())) {
            return true;
        }
        ImageTemplateModel imageTemplateInfo = imageEditBean.getImageTemplateInfo();
        if (imageTemplateInfo != null) {
            templateId = imageTemplateInfo.getTemplateId();
        } else {
            templateId = null;
        }
        if (!TextUtils.isEmpty(templateId)) {
            return true;
        }
        return false;
    }
}
