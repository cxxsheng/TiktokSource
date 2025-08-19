package X;

import com.ss.android.ugc.aweme.property.SlidesMaximumCount;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorUnifyTrimCrop;
import com.ss.android.ugc.aweme.setting.CreateEnableLimitMaxImagesCount;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creative.CreationModel;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rbw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703530Rbw {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZLLL(CreationData creationData) {
        BasicAlbumSelectControl selectControl;
        Integer maxPhotoCount;
        PageAlbum pageAlbum;
        BasicAlbum basic;
        FeatureConfig featureConfig = creationData.getFeatureConfig();
        if (featureConfig != null && (pageAlbum = featureConfig.getPageAlbum()) != null && (basic = pageAlbum.getBasic()) != null) {
            selectControl = basic.getSelectControl();
        } else {
            selectControl = null;
        }
        if (CreationReviewerExtKt.LLLLZIL(creationData)) {
            return CreateEnableLimitMaxImagesCount.getValue();
        }
        if (CreationReviewerExtKt.Z(creationData)) {
            return 20;
        }
        if (selectControl != null && (maxPhotoCount = selectControl.getMaxPhotoCount()) != null) {
            return maxPhotoCount.intValue();
        }
        return -1;
    }

    public static int LJ(CreationData creationData) {
        int iIntValue;
        PageAlbum pageAlbum;
        BasicAlbum basic;
        BasicAlbumSelectControl selectControl;
        Integer minPhotoCount;
        FeatureConfig featureConfig = creationData.getFeatureConfig();
        if (featureConfig != null && (pageAlbum = featureConfig.getPageAlbum()) != null && (basic = pageAlbum.getBasic()) != null && (selectControl = basic.getSelectControl()) != null && (minPhotoCount = selectControl.getMinPhotoCount()) != null) {
            iIntValue = minPhotoCount.intValue();
        } else {
            iIntValue = -1;
        }
        return Math.min(iIntValue, C0TSQ.LIZIZ(creationData));
    }

    public static boolean LJI(CreationData creationData) {
        boolean zAreEqual;
        PageEditor pageEditor;
        FeatureEditor feature;
        FeatureEditorUnifyTrimCrop unifyTrimCrop;
        Boolean addOnlyPhoto;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        CreationModel creationModel = creationData.getEditReportModel().getCreationModel();
        if (creationModel != null) {
            zAreEqual = Intrinsics.areEqual(creationModel.getDisableAddVideo(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual || CreationReviewerExtKt.LLLZ(creationData) || (CreationReviewerExtKt.Z(creationData) && CreationReviewerExtKt.LLLLLLZ(creationData))) {
            return true;
        }
        FeatureConfig featureConfig = creationData.getFeatureConfig();
        if (featureConfig != null && (pageEditor = featureConfig.getPageEditor()) != null && (feature = pageEditor.getFeature()) != null && (unifyTrimCrop = feature.getUnifyTrimCrop()) != null && (addOnlyPhoto = unifyTrimCrop.getAddOnlyPhoto()) != null && addOnlyPhoto.booleanValue()) {
            return true;
        }
        if (creationData.getEditorData().getPackData().size() <= 1) {
            return false;
        }
        if (!Intrinsics.areEqual(creationData.getEditReportModel().getShootWay(), "system_upload") && !Intrinsics.areEqual(creationData.getEditReportModel().getShootWay(), "third_party") && !Intrinsics.areEqual(creationData.getEditReportModel().getShootWay(), "cloud_album")) {
            CommerceModel commerceModel = creationData.getCommerceModel();
            Intrinsics.checkNotNullExpressionValue(commerceModel, "getCommerceModel(...)");
            if (!CreationReviewerExtKt.LLIIL(commerceModel) && !CreationReviewerExtKt.i(creationData)) {
                return false;
            }
        }
        return true;
    }

    public static boolean LJFF(CreationData creationData, int i) {
        PageAlbum pageAlbum;
        BasicAlbum basic;
        BasicAlbumSelectControl selectControl;
        FeatureConfig featureConfig = creationData.getFeatureConfig();
        if ((featureConfig == null || (pageAlbum = featureConfig.getPageAlbum()) == null || (basic = pageAlbum.getBasic()) == null || (selectControl = basic.getSelectControl()) == null || selectControl.getMaxCount() == null) && !CreationReviewerExtKt.LLLLZIL(creationData) && !CreationReviewerExtKt.LJIIIIZZ(creationData) && i != 100 && !CreationReviewerExtKt.Z(creationData) && !CreationReviewerExtKt.LLILLIZIL(creationData)) {
            return true;
        }
        return false;
    }

    public static int LIZJ(CreationData creationData, ArrayList arrayList) {
        BasicAlbumSelectControl selectControl;
        int iMax;
        Integer maxCount;
        PageAlbum pageAlbum;
        BasicAlbum basic;
        FeatureConfig featureConfig = creationData.getFeatureConfig();
        if (featureConfig != null && (pageAlbum = featureConfig.getPageAlbum()) != null && (basic = pageAlbum.getBasic()) != null) {
            selectControl = basic.getSelectControl();
        } else {
            selectControl = null;
        }
        if (CreationReviewerExtKt.LLLLZIL(creationData)) {
            iMax = CreateEnableLimitMaxImagesCount.getValue();
        } else if (CreationReviewerExtKt.Z(creationData)) {
            iMax = 20;
        } else if (selectControl != null && (maxCount = selectControl.getMaxCount()) != null) {
            iMax = maxCount.intValue();
        } else {
            Lazy lazy = SlidesMaximumCount.LIZ;
            if (((Number) lazy.getValue()).intValue() > 0) {
                iMax = Math.max(((Number) lazy.getValue()).intValue(), creationData.getEditorData().getPackData().size());
            } else {
                iMax = -1;
            }
        }
        if (CreationReviewerExtKt.LLLZ(creationData) && CreationReviewerExtKt.LLILLIZIL(creationData)) {
            if (iMax == -1) {
                if (CreationReviewerExtKt.LLLLZIL(creationData)) {
                    iMax = CreateEnableLimitMaxImagesCount.getValue();
                } else {
                    iMax = 100;
                }
            }
            iMax -= creationData.getEditorData().getPackData().size() - arrayList.size();
        }
        if (CreationReviewerExtKt.LJIIIIZZ(creationData)) {
            return iMax - (creationData.getEditorData().getPackData().size() - arrayList.size());
        }
        return iMax;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(androidx.fragment.app.FragmentActivity r18, java.util.ArrayList r19, java.util.ArrayList r20, com.ss.android.ugc.aweme.shortvideo.infini.CreationData r21, int r22) {
        /*
            java.lang.String r17 = "video_post_page"
            java.lang.String r0 = "activity"
            r8 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "selectedPaths"
            r9 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "selectedModels"
            r10 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "creationData"
            r11 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig r0 = r11.getFeatureConfig()
            if (r0 == 0) goto Lba
            com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbum r0 = r0.getPageAlbum()
            if (r0 == 0) goto Lba
            com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbum r0 = r0.getBasic()
            if (r0 == 0) goto Lba
            com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl r7 = r0.getSelectControl()
        L34:
            int r1 = X.C0TSQ.LIZIZ(r11)
            int r2 = LIZJ(r11, r9)
            int r6 = LJ(r11)
            int r5 = LIZLLL(r11)
            r4 = -1
            if (r7 == 0) goto Lb6
            java.lang.Integer r0 = r7.getMinVideoCount()
            if (r0 == 0) goto Lb6
            int r3 = r0.intValue()
        L51:
            java.lang.Integer r0 = r7.getMaxVideoCount()
            if (r0 == 0) goto L5b
            int r4 = r0.intValue()
        L5b:
            com.ss.android.ugc.aweme.tools.infini.thumb.widget.jumpalbum.InfiniEnterAlbumAction r7 = new com.ss.android.ugc.aweme.tools.infini.thumb.widget.jumpalbum.InfiniEnterAlbumAction
            kotlin.Pair r12 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r12.<init>(r1, r0)
            kotlin.Pair r13 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r13.<init>(r1, r0)
            kotlin.Pair r14 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r14.<init>(r1, r0)
            boolean r0 = LJI(r11)
            if (r0 == 0) goto Lb3
            com.ss.android.ugc.aweme.tools.infini.thumb.widget.jumpalbum.InfiniEnterAlbumAction$BuzScene r16 = com.ss.android.ugc.aweme.tools.infini.thumb.widget.jumpalbum.InfiniEnterAlbumAction.BuzScene.Photos
        L8c:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0Ttj r1 = r0.LJJLJLI()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r11.getEditReportModel()
            java.lang.String r0 = r0.getShootWay()
            java.lang.String r18 = r1.LJ(r8, r0)
            boolean r0 = LJFF(r11, r2)
            java.lang.Boolean r19 = java.lang.Boolean.valueOf(r0)
            r20 = 4096(0x1000, float:5.74E-42)
            r15 = r22
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r7.LIZ()
            return
        Lb3:
            com.ss.android.ugc.aweme.tools.infini.thumb.widget.jumpalbum.InfiniEnterAlbumAction$BuzScene r16 = com.ss.android.ugc.aweme.tools.infini.thumb.widget.jumpalbum.InfiniEnterAlbumAction.BuzScene.NoLimit
            goto L8c
        Lb6:
            r3 = -1
            if (r7 == 0) goto L5b
            goto L51
        Lba:
            r7 = 0
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C703530Rbw.LIZIZ(androidx.fragment.app.FragmentActivity, java.util.ArrayList, java.util.ArrayList, com.ss.android.ugc.aweme.shortvideo.infini.CreationData, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(androidx.fragment.app.FragmentActivity r22, com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r23, com.ss.android.ugc.aweme.shortvideo.infini.CreationData r24, int r25, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C703530Rbw.LIZ(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi, com.ss.android.ugc.aweme.shortvideo.infini.CreationData, int, java.lang.String):void");
    }
}
