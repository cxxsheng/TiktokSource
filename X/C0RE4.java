package X;

import android.content.Intent;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.YuandanBizData;
import com.ss.android.ugc.aweme.services.composer.feature.ComponentLoadMode;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.basic.BasicCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.basic.BasicCameraMediaType;
import com.ss.android.ugc.aweme.services.composer.feature.camera.basic.BasicCameraPosition;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraBeauty;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraCountDown;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraEffect;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraFilter;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraRatio;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraScan;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraSettings;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraSpeed;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraToolbar;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraToolbarUIConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraZoom;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureLivePhoto;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlipBottomStickerExperiment;
import com.ss.ugc.aweme.creation.ApiParameterAppender;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.TmpChunJieConfig;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.Effect;
import com.ss.ugc.aweme.creative.CreationModel;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RE4, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RE4 {
    public static final boolean LIZ(Creation creation) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && pageCamera.getComponentLoadMode() == ComponentLoadMode.INCREASE) {
            return true;
        }
        return false;
    }

    public static final Creation LIZLLL(Intent intent) {
        if (intent == null || !intent.hasExtra("creation")) {
            return null;
        }
        Serializable serializableExtra = intent.getSerializableExtra("creation");
        if (!(serializableExtra instanceof Creation)) {
            return null;
        }
        return (Creation) serializableExtra;
    }

    public static final boolean LIZIZ(ShortVideoContext shortVideoContext) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && pageCamera.getComponentLoadMode() == ComponentLoadMode.INCREASE) {
            return true;
        }
        return false;
    }

    public static final long LJ(Creation creation) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        BasicCamera basic;
        Float maxDuration;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (basic = pageCamera.getBasic()) != null && (maxDuration = basic.getMaxDuration()) != null) {
            float fFloatValue = maxDuration.floatValue();
            if (fFloatValue > 0.0f) {
                return (long) (fFloatValue * 1000);
            }
            return -1L;
        }
        return -1L;
    }

    public static final long LJFF(Creation creation) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        BasicCamera basic;
        Float minDuration;
        if (!LJIJ(creation, false) && creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (basic = pageCamera.getBasic()) != null && (minDuration = basic.getMinDuration()) != null) {
            float fFloatValue = minDuration.floatValue();
            if (fFloatValue > 0.0f) {
                return (long) (fFloatValue * 1000);
            }
        }
        return -1L;
    }

    public static final int LJI(ObjectContainer objectContainer) {
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        BasicCamera basic;
        BasicCameraPosition position;
        Intrinsics.checkNotNullParameter(objectContainer, "<this>");
        ShortVideoContext shortVideoContext = (ShortVideoContext) objectContainer.LJIILIIL(null, ShortVideoContext.class);
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (basic = pageCamera.getBasic()) != null && (position = basic.getPosition()) != null) {
            if (position == BasicCameraPosition.BasicCameraBack) {
                return 0;
            }
            if (position == BasicCameraPosition.BasicCameraPositionFront) {
                return 1;
            }
            return -1;
        }
        return -1;
    }

    public static final boolean LJIIIIZZ(ShortVideoContext shortVideoContext) {
        CameraComposer camera;
        Effect effect;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation != null && (camera = creation.getCamera()) != null && (effect = camera.getEffect()) != null) {
            if ((!C1020003s3.LIZIZ(effect.getId()) || (!effect.getInsertPropIds().isEmpty())) && Intrinsics.areEqual(effect.getAutoApply(), Boolean.TRUE)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIIIZ(ShortVideoContext shortVideoContext) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraEffect effect;
        String customPanelName;
        String slideCategory;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || (effect = feature.getEffect()) == null || (customPanelName = effect.getCustomPanelName()) == null || customPanelName.length() == 0 || (slideCategory = effect.getSlideCategory()) == null || slideCategory.length() == 0) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIJ(ShortVideoContext shortVideoContext) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        BasicCamera basic;
        BasicCameraMediaType mediaType;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (basic = pageCamera.getBasic()) == null || (mediaType = basic.getMediaType()) == null || !Intrinsics.areEqual(mediaType.getPhoto(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    public static final boolean LJIILL(ShortVideoContext shortVideoContext) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraRatio ratio;
        EnableMode enable;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (ratio = feature.getRatio()) != null && (enable = ratio.getEnable()) != null) {
            return LJIIJJI(enable, true);
        }
        if (!LIZ(shortVideoContext.U6)) {
            return true;
        }
        return false;
    }

    public static final boolean LJIILLIIL(ShortVideoContext shortVideoContext) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraZoom zoom;
        EnableMode enable;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (zoom = feature.getZoom()) != null && (enable = zoom.getEnable()) != null) {
            return LJIIJJI(enable, true);
        }
        if (!LIZ(shortVideoContext.U6)) {
            return true;
        }
        return false;
    }

    public static final boolean LJIJJLI(ShortVideoContext shortVideoContext) {
        CameraComposer camera;
        Effect effect;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if ((creation != null && (camera = creation.getCamera()) != null && (effect = camera.getEffect()) != null && Intrinsics.areEqual(effect.getUiVisible(), Boolean.FALSE)) || !LJIJJ(shortVideoContext, SlideSlipBottomStickerExperiment.LIZ())) {
            return false;
        }
        return true;
    }

    public static final boolean LJIL(ShortVideoContext shortVideoContext) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraFilter filter;
        EnableMode enable;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (filter = feature.getFilter()) != null && (enable = filter.getEnable()) != null) {
            return LJIIJJI(enable, true);
        }
        if (!LIZ(shortVideoContext.U6)) {
            return true;
        }
        return false;
    }

    public static final boolean LJJ(ShortVideoContext shortVideoContext) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraFilter filter;
        Boolean swipeSwitch;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (filter = feature.getFilter()) != null && (swipeSwitch = filter.getSwipeSwitch()) != null) {
            boolean zBooleanValue = swipeSwitch.booleanValue();
            if (!LJIL(shortVideoContext) || !zBooleanValue) {
                return false;
            }
        }
        return true;
    }

    public static final void LJJI(ShortVideoContext shortVideoContext) {
        Creation creation;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation2 = shortVideoContext.U6;
        if (creation2 != null && creation2.getFeatureConfig() != null) {
            return;
        }
        Creation creation3 = shortVideoContext.U6;
        if ((creation3 == null || creation3.getFlowConfig() == null) && (creation = shortVideoContext.U6) != null) {
            creation.getInfiniEditor();
        }
    }

    public static final boolean LJJII(ShortVideoContext shortVideoContext) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraScan scan;
        EnableMode enable;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (scan = feature.getScan()) != null && (enable = scan.getEnable()) != null) {
            return LJIIJJI(enable, true);
        }
        if (!LIZ(shortVideoContext.U6)) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIIJ(ShortVideoContext shortVideoContext) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        BasicCamera basic;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (basic = pageCamera.getBasic()) != null) {
            BasicCameraMediaType mediaType = basic.getMediaType();
            if (mediaType == null || !Intrinsics.areEqual(mediaType.getPhoto(), Boolean.TRUE)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static final boolean LJJIIJZLJL(ShortVideoContext shortVideoContext) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        BasicCamera basic;
        Creation creation = shortVideoContext.U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (basic = pageCamera.getBasic()) != null) {
            BasicCameraMediaType mediaType = basic.getMediaType();
            if ((mediaType == null || !Intrinsics.areEqual(mediaType.getVideo(), Boolean.TRUE)) && !Intrinsics.areEqual(basic.getClickPhotoLongVideo(), Boolean.TRUE)) {
                return false;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJII(com.ss.ugc.aweme.creation.BizData r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = r6.getPresetTrackParams()
            boolean r0 = X.C1020003s3.LIZIZ(r0)
            if (r0 != 0) goto L14
            java.lang.String r0 = r6.getPresetTrackParams()
            return r0
        L14:
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat
            r5 = 0
            if (r0 == 0) goto L32
            r0 = r6
            com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat r0 = (com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat) r0
        L1c:
            if (r0 == 0) goto L30
            java.util.Map r0 = r0.getComposerMob()
            if (r0 == 0) goto L30
            boolean r0 = r0.isEmpty()
            r1 = 1
            r0 = r0 ^ 1
            if (r0 != r1) goto L30
        L2d:
            if (r1 == 0) goto L4b
            goto L34
        L30:
            r1 = 0
            goto L2d
        L32:
            r0 = r5
            goto L1c
        L34:
            com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat r6 = (com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat) r6     // Catch: java.lang.Exception -> L3f
            java.util.Map r0 = r6.getComposerMob()     // Catch: java.lang.Exception -> L3f
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r0)     // Catch: java.lang.Exception -> L3f
            return r0
        L3f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.dsl.rec156"
            java.lang.String r2 = "gpre13trapfoeve1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L4b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0RE4.LJII(com.ss.ugc.aweme.creation.BizData):java.lang.String");
    }

    public static final boolean LJIILIIL(ShortVideoContext shortVideoContext) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        BasicCamera basic;
        BasicCameraMediaType mediaType;
        FeatureConfig featureConfig2;
        PageCamera pageCamera2;
        FeatureCamera feature;
        FeatureCameraAlbum album;
        EnableMode enable;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation != null && (featureConfig2 = creation.getFeatureConfig()) != null && (pageCamera2 = featureConfig2.getPageCamera()) != null && (feature = pageCamera2.getFeature()) != null && (album = feature.getAlbum()) != null && (enable = album.getEnable()) != null) {
            return LJIIJJI(enable, true);
        }
        Creation creation2 = shortVideoContext.U6;
        if ((creation2 == null || (featureConfig = creation2.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (basic = pageCamera.getBasic()) == null || (mediaType = basic.getMediaType()) == null || !Intrinsics.areEqual(mediaType.getAlbum(), Boolean.TRUE)) && !LIZ(shortVideoContext.U6)) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIZILJ(ShortVideoContext shortVideoContext) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraCountDown countDown;
        EnableMode enable;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (countDown = feature.getCountDown()) != null && (enable = countDown.getEnable()) != null) {
            if (LJIIJJI(enable, true) && LJJIIJZLJL(shortVideoContext)) {
                return true;
            }
            return false;
        }
        if (!LIZ(shortVideoContext.U6)) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIFFI(ShortVideoContext shortVideoContext) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureLivePhoto livePhoto;
        EnableMode enable;
        Creation creation;
        FeatureConfig featureConfig2;
        PageCamera pageCamera2;
        BasicCamera basic;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation2 = shortVideoContext.U6;
        if (creation2 != null && (featureConfig = creation2.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (livePhoto = feature.getLivePhoto()) != null && (enable = livePhoto.getEnable()) != null) {
            if (LJIIJJI(enable, true) && (creation = shortVideoContext.U6) != null && (featureConfig2 = creation.getFeatureConfig()) != null && (pageCamera2 = featureConfig2.getPageCamera()) != null && (basic = pageCamera2.getBasic()) != null) {
                BasicCameraMediaType mediaType = basic.getMediaType();
                if ((mediaType != null && Intrinsics.areEqual(mediaType.getPhoto(), Boolean.TRUE)) || Intrinsics.areEqual(basic.getClickPhotoLongVideo(), Boolean.TRUE)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        if (!LIZ(shortVideoContext.U6)) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIII(ShortVideoContext shortVideoContext) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraSpeed speed;
        EnableMode enable;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (speed = feature.getSpeed()) != null && (enable = speed.getEnable()) != null) {
            if (LJIIJJI(enable, true) && LJJIIJZLJL(shortVideoContext)) {
                return true;
            }
            return false;
        }
        if (!LIZ(shortVideoContext.U6)) {
            return true;
        }
        return false;
    }

    public static final CreationModel LJJIIZ(Creation creation) {
        int i;
        Map<String, String> linkedHashMap;
        BizDataSchemaCompat bizDataSchemaCompat;
        YuandanBizData yuanDanConfig;
        Boolean disableResourceRemove;
        String effectId;
        String originalEffectId;
        Map<String, String> linkedHashMap2;
        String json;
        String json2;
        String json3;
        String json4;
        String json5;
        String json6;
        String json7;
        String strLJII;
        ApiParameterAppender apiParameterAppender;
        TmpChunJieConfig chunJieConfig;
        TmpChunJieConfig chunJieConfig2;
        TmpChunJieConfig chunJieConfig3;
        TmpChunJieConfig chunJieConfig4;
        TmpChunJieConfig chunJieConfig5;
        String anchorPublishAlllistBizMap = null;
        if (creation == null) {
            return null;
        }
        boolean z = true;
        if (creation.getFeatureConfig() != null) {
            i = 1;
        } else {
            i = 2;
        }
        BizData bizData = creation.getBizData();
        if (bizData == null || (linkedHashMap = bizData.getCreateAwemeParams()) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        BizData bizData2 = creation.getBizData();
        if (bizData2 == null || (chunJieConfig5 = bizData2.getChunJieConfig()) == null || !Intrinsics.areEqual(chunJieConfig5.getDisableResourceAdd(), Boolean.TRUE)) {
            BizData bizData3 = creation.getBizData();
            if (!(bizData3 instanceof BizDataSchemaCompat) || (bizDataSchemaCompat = (BizDataSchemaCompat) bizData3) == null || (yuanDanConfig = bizDataSchemaCompat.getYuanDanConfig()) == null || !Intrinsics.areEqual(yuanDanConfig.getDisableEditResourceAdd(), Boolean.TRUE)) {
                z = false;
            }
        }
        BizData bizData4 = creation.getBizData();
        if (bizData4 != null && (chunJieConfig4 = bizData4.getChunJieConfig()) != null) {
            disableResourceRemove = chunJieConfig4.getDisableResourceRemove();
        } else {
            disableResourceRemove = null;
        }
        BizData bizData5 = creation.getBizData();
        if (bizData5 != null && (chunJieConfig3 = bizData5.getChunJieConfig()) != null) {
            effectId = chunJieConfig3.getEffectId();
        } else {
            effectId = null;
        }
        BizData bizData6 = creation.getBizData();
        if (bizData6 != null && (chunJieConfig2 = bizData6.getChunJieConfig()) != null) {
            originalEffectId = chunJieConfig2.getOriginalEffectId();
        } else {
            originalEffectId = null;
        }
        BizData bizData7 = creation.getBizData();
        if (bizData7 == null || (chunJieConfig = bizData7.getChunJieConfig()) == null || (linkedHashMap2 = chunJieConfig.getExchangeRedPacket()) == null) {
            linkedHashMap2 = new LinkedHashMap<>();
        }
        if (creation.getAlbumComposerDraftModel() != null) {
            json = GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, creation.getAlbumComposerDraftModel());
        } else {
            json = null;
        }
        if (creation.getBizDataComposerDraftModel() != null) {
            json2 = GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, creation.getBizDataComposerDraftModel());
        } else {
            json2 = null;
        }
        if (creation.getDataConfigComposerDraftModel() != null) {
            json3 = GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, creation.getDataConfigComposerDraftModel());
        } else {
            json3 = null;
        }
        if (creation.getInfiniEditorComposerDraftModel() != null) {
            json4 = GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, creation.getInfiniEditorComposerDraftModel());
        } else {
            json4 = null;
        }
        if (creation.getPublishComposerDraftModel() != null) {
            json5 = GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, creation.getPublishComposerDraftModel());
        } else {
            json5 = null;
        }
        if (creation.getFeatureConfigDraftModel() != null) {
            json6 = GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, creation.getFeatureConfigDraftModel());
        } else {
            json6 = null;
        }
        if (creation.getFlowConfigDraftModel() != null) {
            json7 = GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, creation.getFlowConfigDraftModel());
        } else {
            json7 = null;
        }
        BizData bizData8 = creation.getBizData();
        if (bizData8 != null) {
            strLJII = LJII(bizData8);
        } else {
            strLJII = null;
        }
        BizData bizData9 = creation.getBizData();
        if (bizData9 != null && (apiParameterAppender = bizData9.getApiParameterAppender()) != null) {
            anchorPublishAlllistBizMap = apiParameterAppender.getAnchorPublishAlllistBizMap();
        }
        return new CreationModel(Integer.valueOf(i), linkedHashMap, Boolean.valueOf(z), disableResourceRemove, effectId, originalEffectId, null, linkedHashMap2, json6, json7, null, strLJII, json, json2, null, json3, json4, json5, anchorPublishAlllistBizMap);
    }

    public static final boolean LJIJI(ShortVideoContext shortVideoContext, boolean z) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        return LJIJ(shortVideoContext.U6, z);
    }

    public static final boolean LJIIJJI(EnableMode enableMode, boolean z) {
        int i = C0RE5.LIZ[enableMode.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return false;
            }
            return z;
        }
        return true;
    }

    public static final boolean LJIIL(ShortVideoContext shortVideoContext, boolean z) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraSettings advanceSettings;
        EnableMode enable;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (advanceSettings = feature.getAdvanceSettings()) != null && (enable = advanceSettings.getEnable()) != null) {
            return LJIIJJI(enable, z);
        }
        if (!LIZ(shortVideoContext.U6) && z) {
            return true;
        }
        return false;
    }

    public static final boolean LJIILJJIL(ShortVideoContext shortVideoContext, boolean z) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraBeauty beauty;
        EnableMode enable;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (beauty = feature.getBeauty()) != null && (enable = beauty.getEnable()) != null) {
            return LJIIJJI(enable, z);
        }
        if (!LIZ(shortVideoContext.U6) && z) {
            return true;
        }
        return false;
    }

    public static final boolean LJIJ(Creation creation, boolean z) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        BasicCamera basic;
        BasicCameraMediaType mediaType;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (basic = pageCamera.getBasic()) != null && (mediaType = basic.getMediaType()) != null && Intrinsics.areEqual(mediaType.getPhoto(), Boolean.TRUE)) {
            return Intrinsics.areEqual(basic.getClickPhotoLongVideo(), Boolean.TRUE);
        }
        return z;
    }

    public static final boolean LJIJJ(ShortVideoContext shortVideoContext, boolean z) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraEffect effect;
        EnableMode enable;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (effect = feature.getEffect()) != null && (enable = effect.getEnable()) != null) {
            return LJIIJJI(enable, z);
        }
        if (!LIZ(shortVideoContext.U6) && z) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(ShortVideoContext shortVideoContext, String configName) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraToolbar toolbar;
        List<FeatureCameraToolbarUIConfig> configUI;
        Object next;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Intrinsics.checkNotNullParameter(configName, "configName");
        Creation creation = shortVideoContext.U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (toolbar = feature.getToolbar()) != null && (configUI = toolbar.getConfigUI()) != null) {
            Iterator<T> it = configUI.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((FeatureCameraToolbarUIConfig) next).getConfigName(), configName)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            FeatureCameraToolbarUIConfig featureCameraToolbarUIConfig = (FeatureCameraToolbarUIConfig) next;
            if (featureCameraToolbarUIConfig != null) {
                return Intrinsics.areEqual(featureCameraToolbarUIConfig.getItemVisible(), Boolean.FALSE);
            }
            return false;
        }
        return false;
    }
}
