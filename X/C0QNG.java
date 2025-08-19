package X;

import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.property.CreateComposerShowNoteBtnWhiteList;
import com.ss.android.ugc.aweme.property.CreateImageAlbumNoteStyle;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.album.features.FeatureAlbum;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.creation.DataConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QNG, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QNG {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"direct_shoot", "direct_shoot_long_press", "single_song", "draft_again", "multi_photo_shoot", "diary_shoot", "prop_page", "flash_mob_page_new"});

    public static final boolean LIZ(List<? extends MediaModel> selectMediaModelList, ShortVideoContext shortVideoContext, Integer num) {
        InteractStickerStruct interactStickerStructLJIIIZ;
        FlashMobInfoStruct flashMobInfoStruct;
        FeatureConfig featureConfig;
        PageAlbum pageAlbum;
        FeatureAlbum feature;
        DataConfig dataConfig;
        Intrinsics.checkNotNullParameter(selectMediaModelList, "selectMediaModelList");
        if (shortVideoContext != null && num != null) {
            num.intValue();
            if (!C0QMF.LIZ() || !CreateImageAlbumNoteStyle.LIZ() || selectMediaModelList.isEmpty()) {
                return false;
            }
            if (!(selectMediaModelList instanceof Collection) || !selectMediaModelList.isEmpty()) {
                Iterator<T> it = selectMediaModelList.iterator();
                while (it.hasNext()) {
                    if (((MediaModel) it.next()).isVideoType()) {
                        return false;
                    }
                }
            }
            if (num.intValue() != 0) {
                return false;
            }
            Creation creation = shortVideoContext.U6;
            if (creation != null && (dataConfig = creation.getDataConfig()) != null && dataConfig.getNoteConfig() != null) {
                return false;
            }
            Creation creation2 = shortVideoContext.U6;
            if (creation2 != null && (featureConfig = creation2.getFeatureConfig()) != null && (pageAlbum = featureConfig.getPageAlbum()) != null && (feature = pageAlbum.getFeature()) != null && Intrinsics.areEqual(feature.getDisableNotes(), Boolean.TRUE)) {
                return false;
            }
            if (CollectionsKt___CollectionsKt.contains(LIZ, shortVideoContext.getEditReportModel().getShootWay()) || ((interactStickerStructLJIIIZ = shortVideoContext.LJIIIZ()) != null && (flashMobInfoStruct = interactStickerStructLJIIIZ.flashMobInfo) != null && flashMobInfoStruct.isJoinMode)) {
                return true;
            }
            String[] strArr = (String[]) CreateComposerShowNoteBtnWhiteList.LIZIZ.getValue();
            if (strArr.length != 0 && ArraysKt___ArraysKt.contains(strArr, shortVideoContext.getEditReportModel().getShootWay())) {
                return true;
            }
        }
        return false;
    }
}
