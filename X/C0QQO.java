package X;

import Y.ACallableS399S0100000_12;
import Y.ACallableS403S0100000_16;
import Y.AContinuationS182S0300000_9;
import Y.AContinuationS298S0200000_9;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import bolts.Task;
import cn.everphoto.core.localmedia.Asset;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.album.features.FeatureAlbum;
import com.ss.android.ugc.aweme.setting.SmartVideoEntrance;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QQO, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QQO {
    public static String LIZIZ;
    public static ShortVideoContext LIZLLL;
    public static int LIZ = -1;
    public static String LIZJ = "all";
    public static String LJ = "single_select";

    public static boolean LIZJ(Integer num) {
        if (num == null || num.intValue() != 2) {
            return false;
        }
        return true;
    }

    public static boolean LJIIJJI(int i) {
        List<String> list = C0QNH.LIZ;
        if (!LIZIZ(i) && i != 53) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(Integer num) {
        if (num == null) {
            return false;
        }
        if (num.intValue() != 2 && num.intValue() != 5) {
            return false;
        }
        return true;
    }

    public static boolean LJIIIIZZ(int i) {
        if (C019A.LIZ() == 3 && LIZIZ(i)) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIZ(int i) {
        if (C019A.LIZ() == 2 && LIZIZ(i)) {
            return true;
        }
        return false;
    }

    public static boolean LJIIJ(int i) {
        if (C019A.LIZ() == 4 && LIZIZ(i)) {
            return true;
        }
        return false;
    }

    public static boolean LJI(int i) {
        if (i != 14 && i != 16 && i != 21 && !LJIIJ(i) && !LJIIIIZZ(i) && !LJIIIZ(i)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(int i) {
        Creation creation;
        FeatureConfig featureConfig;
        PageAlbum pageAlbum;
        FeatureAlbum feature;
        ShortVideoContext shortVideoContext;
        ShortVideoContext shortVideoContext2;
        InteractStickerStruct interactStickerStructLJIIIZ;
        FlashMobInfoStruct flashMobInfoStruct;
        if (i == 0) {
            List<String> list = C0QNH.LIZ;
            if (CollectionsKt___CollectionsKt.contains(C0QNH.LIZ, LIZIZ) || (((shortVideoContext = LIZLLL) != null && (interactStickerStructLJIIIZ = shortVideoContext.LJIIIZ()) != null && (flashMobInfoStruct = interactStickerStructLJIIIZ.flashMobInfo) != null && flashMobInfoStruct.isJoinMode) || ((shortVideoContext2 = LIZLLL) != null && shortVideoContext2.u != null))) {
                return true;
            }
        }
        ShortVideoContext shortVideoContext3 = LIZLLL;
        if (shortVideoContext3 != null && (creation = shortVideoContext3.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageAlbum = featureConfig.getPageAlbum()) != null && (feature = pageAlbum.getFeature()) != null && feature.getShowStyleWithJX()) {
            return true;
        }
        return false;
    }

    public static Asset LJIIL(MediaModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(model.getFileLocalUriPath());
        sb.append(model.getDate());
        String strLIZ = C0H89.LIZ(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getStringMd5(...)");
        long dateToken = model.getDateToken() / 1000;
        int iLIZ = C1893060zFl.LIZ(model.getMimeType());
        if (model.getType() == 4) {
            return new Asset(strLIZ, model.getFileLocalUriPath(), 3, model.getFileSize(), dateToken, dateToken, model.getDate(), (int) model.getDuration(), null, model.getMimeType(), iLIZ, model.getWidth(), model.getHeight(), null);
        }
        return new Asset(strLIZ, model.getFileLocalUriPath(), 1, model.getFileSize(), dateToken, dateToken, model.getDate(), -1, Integer.valueOf(model.getRotateDegree()), model.getMimeType(), iLIZ, model.getWidth(), model.getHeight(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x013a A[PHI: r0
      0x013a: PHI (r0v21 int) = (r0v20 int), (r0v22 int), (r0v23 int) binds: [B:25:0x0106, B:30:0x0112, B:32:0x0116] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static cn.everphoto.core.localmedia.Asset LJIILIIL(com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r30) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0QQO.LJIILIIL(com.ss.android.ugc.aweme.mediachoose.helper.MediaModel):cn.everphoto.core.localmedia.Asset");
    }

    public static Drawable LIZ(int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i);
        gradientDrawable.setStroke(0, 0);
        gradientDrawable.setCornerRadius(i2);
        return gradientDrawable;
    }

    public static boolean LJII(int i, boolean z) {
        if (!SmartVideoEntrance.withSmartVideo()) {
            return false;
        }
        if ((!C0QNH.LIZIZ(i) && i != 14 && i != 21) || z) {
            return false;
        }
        return true;
    }

    public static void LJ(MediaModel mediaModel, Function1 onFinish) {
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        if (C019O.LIZ() && Build.VERSION.SDK_INT >= 29) {
            Task.callInBackground(new ACallableS403S0100000_16(mediaModel, 2)).continueWith(new AContinuationS298S0200000_9(onFinish, mediaModel, 1), Task.UI_THREAD_EXECUTOR);
        } else {
            onFinish.invoke(mediaModel);
        }
    }

    public static void LJFF(MyMediaModel mediaModel, HashMap selectMediaVideoFileInfo, Function1 onFinish) {
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        Intrinsics.checkNotNullParameter(selectMediaVideoFileInfo, "selectMediaVideoFileInfo");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        if (mediaModel.isVideoType()) {
            Task.callInBackground(new ACallableS399S0100000_12(mediaModel, 8)).continueWith(new AContinuationS182S0300000_9(mediaModel, selectMediaVideoFileInfo, onFinish, 0), Task.UI_THREAD_EXECUTOR);
        } else {
            onFinish.invoke(mediaModel);
        }
    }
}
