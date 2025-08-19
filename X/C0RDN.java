package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraRatio;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraToolbar;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.toolbar.ToolbarSection;
import com.ss.android.ugc.aweme.toolbar.optimize.OptimizedRecordToolbarCreator;
import com.ss.android.ugc.aweme.toolbar.optimize.config.BeautyConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.CameraSwitchingConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.ChangeRatioConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.CountDownConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.FlashConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.LivePhotoConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.MicrophoneConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.NewScanConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.RecordSettingConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.SpeedConfig;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarComponent;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarLocalPosition;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0RDN, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RDN extends OptimizedRecordToolbarCreator {
    public boolean LIZ;
    public ObjectContainer LIZIZ;
    public ShortVideoContext LIZJ;

    @Override // com.ss.android.ugc.aweme.toolbar.optimize.OptimizedRecordToolbarCreator
    public final boolean LJIIIZ() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.optimize.OptimizedRecordToolbarCreator
    public final InterfaceC696430RDi LJII() {
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraToolbar toolbar;
        List<String> positionAndEnableList;
        ShortVideoContext shortVideoContext = this.LIZJ;
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (toolbar = feature.getToolbar()) != null && (positionAndEnableList = toolbar.getPositionAndEnableList()) != null && C1748690vUu.LIZIZ(positionAndEnableList)) {
            return new InterfaceC696430RDi(this) { // from class: X.0RDR
                public final List<String> LIZ;

                @Override // X.InterfaceC696430RDi
                public final C0RDW B4(int i) {
                    return null;
                }

                {
                    List<String> positionAndEnableList2;
                    Creation creation2;
                    FeatureConfig featureConfig2;
                    PageCamera pageCamera2;
                    FeatureCamera feature2;
                    FeatureCameraToolbar toolbar2;
                    ShortVideoContext shortVideoContext2 = this.LIZJ;
                    if (shortVideoContext2 != null && (creation2 = shortVideoContext2.U6) != null && (featureConfig2 = creation2.getFeatureConfig()) != null && (pageCamera2 = featureConfig2.getPageCamera()) != null && (feature2 = pageCamera2.getFeature()) != null && (toolbar2 = feature2.getToolbar()) != null) {
                        positionAndEnableList2 = toolbar2.getPositionAndEnableList();
                    } else {
                        positionAndEnableList2 = null;
                    }
                    this.LIZ = positionAndEnableList2;
                }

                @Override // X.InterfaceC696430RDi
                public final int C4(C0RDW id) {
                    int iIndexOf;
                    Intrinsics.checkNotNullParameter(id, "id");
                    String confName = id.getConfName();
                    if (StringsKt__StringsKt.isBlank(confName)) {
                        return id.getOrdinal();
                    }
                    List<String> list = this.LIZ;
                    if (list != null && (iIndexOf = list.indexOf(confName)) != -1) {
                        return iIndexOf;
                    }
                    return id.getOrdinal();
                }
            };
        }
        return super.LJII();
    }

    @Override // com.ss.android.ugc.aweme.toolbar.optimize.OptimizedRecordToolbarCreator
    public final InterfaceC1394870mIE LJIIIIZZ() {
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraToolbar toolbar;
        List<String> permanentSectionConfig;
        ShortVideoContext shortVideoContext = this.LIZJ;
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (toolbar = feature.getToolbar()) != null && (permanentSectionConfig = toolbar.getPermanentSectionConfig()) != null && C1748690vUu.LIZIZ(permanentSectionConfig)) {
            return new InterfaceC1394870mIE(this) { // from class: X.0RDT
                public final List<String> LIZ;

                {
                    List<String> permanentSectionConfig2;
                    Creation creation2;
                    FeatureConfig featureConfig2;
                    PageCamera pageCamera2;
                    FeatureCamera feature2;
                    FeatureCameraToolbar toolbar2;
                    ShortVideoContext shortVideoContext2 = this.LIZJ;
                    if (shortVideoContext2 != null && (creation2 = shortVideoContext2.U6) != null && (featureConfig2 = creation2.getFeatureConfig()) != null && (pageCamera2 = featureConfig2.getPageCamera()) != null && (feature2 = pageCamera2.getFeature()) != null && (toolbar2 = feature2.getToolbar()) != null) {
                        permanentSectionConfig2 = toolbar2.getPermanentSectionConfig();
                    } else {
                        permanentSectionConfig2 = null;
                    }
                    this.LIZ = permanentSectionConfig2;
                }

                @Override // X.InterfaceC1394870mIE
                public final ToolbarSection LIZ(C0RDW id) {
                    Intrinsics.checkNotNullParameter(id, "id");
                    ToolbarSection section = id.getSection();
                    ToolbarSection toolbarSection = ToolbarSection.SECTION_MORE;
                    if (section != toolbarSection) {
                        ToolbarSection section2 = id.getSection();
                        toolbarSection = ToolbarSection.SECTION_PERMANENT;
                        if (section2 == toolbarSection) {
                            List<String> list = this.LIZ;
                            if (list == null || !list.contains(id.getConfName())) {
                                return ToolbarSection.SECTION_NORMAL;
                            }
                        } else {
                            List<String> list2 = this.LIZ;
                            if (list2 != null && list2.contains(id.getConfName())) {
                                return toolbarSection;
                            }
                            return ToolbarSection.SECTION_NORMAL;
                        }
                    }
                    return toolbarSection;
                }
            };
        }
        return super.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.toolbar.optimize.OptimizedRecordToolbarCreator
    public final int LJI() {
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraToolbar toolbar;
        Creation creation2;
        FeatureConfig featureConfig2;
        PageCamera pageCamera2;
        FeatureCamera feature2;
        FeatureCameraToolbar toolbar2;
        Integer exposedCount;
        ShortVideoContext shortVideoContext = this.LIZJ;
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (toolbar = feature.getToolbar()) != null && toolbar.getExposedCount() != null) {
            ShortVideoContext shortVideoContext2 = this.LIZJ;
            if (shortVideoContext2 != null && (creation2 = shortVideoContext2.U6) != null && (featureConfig2 = creation2.getFeatureConfig()) != null && (pageCamera2 = featureConfig2.getPageCamera()) != null && (feature2 = pageCamera2.getFeature()) != null && (toolbar2 = feature2.getToolbar()) != null && (exposedCount = toolbar2.getExposedCount()) != null) {
                return exposedCount.intValue();
            }
            return super.LJI();
        }
        return super.LJI();
    }

    @Override // com.ss.android.ugc.aweme.toolbar.optimize.OptimizedRecordToolbarCreator
    public final InterfaceC1394960mIN LJ(C0RE3 config) {
        boolean zBooleanValue;
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraToolbar toolbar;
        Boolean forceContentDescUnder;
        Creation creation2;
        FeatureConfig featureConfig2;
        PageCamera pageCamera2;
        FeatureCamera feature2;
        FeatureCameraToolbar toolbar2;
        Boolean forceAllTextNotDisappear;
        Intrinsics.checkNotNullParameter(config, "config");
        ObjectContainer objectContainer = this.LIZIZ;
        ShortVideoContext shortVideoContext = null;
        if (objectContainer != null) {
            shortVideoContext = (ShortVideoContext) objectContainer.LJII(null, ShortVideoContext.class);
        }
        boolean zBooleanValue2 = false;
        if (shortVideoContext != null && (creation2 = shortVideoContext.U6) != null && (featureConfig2 = creation2.getFeatureConfig()) != null && (pageCamera2 = featureConfig2.getPageCamera()) != null && (feature2 = pageCamera2.getFeature()) != null && (toolbar2 = feature2.getToolbar()) != null && (forceAllTextNotDisappear = toolbar2.getForceAllTextNotDisappear()) != null) {
            zBooleanValue = forceAllTextNotDisappear.booleanValue();
        } else {
            zBooleanValue = false;
        }
        config.LJIJJ = zBooleanValue;
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (toolbar = feature.getToolbar()) != null && (forceContentDescUnder = toolbar.getForceContentDescUnder()) != null) {
            zBooleanValue2 = forceContentDescUnder.booleanValue();
        }
        config.LJIJI = zBooleanValue2;
        return super.LJ(config);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.optimize.OptimizedRecordToolbarCreator
    public final boolean LJFF(C0RDW id) {
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraToolbar toolbar;
        List<String> positionAndEnableList;
        Creation creation2;
        FeatureConfig featureConfig2;
        PageCamera pageCamera2;
        FeatureCamera feature2;
        FeatureCameraToolbar toolbar2;
        List<String> positionAndEnableList2;
        Intrinsics.checkNotNullParameter(id, "id");
        ShortVideoContext shortVideoContext = this.LIZJ;
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (toolbar = feature.getToolbar()) != null && (positionAndEnableList = toolbar.getPositionAndEnableList()) != null && C1748690vUu.LIZIZ(positionAndEnableList)) {
            ShortVideoContext shortVideoContext2 = this.LIZJ;
            if (shortVideoContext2 != null && (creation2 = shortVideoContext2.U6) != null && (featureConfig2 = creation2.getFeatureConfig()) != null && (pageCamera2 = featureConfig2.getPageCamera()) != null && (feature2 = pageCamera2.getFeature()) != null && (toolbar2 = feature2.getToolbar()) != null && (positionAndEnableList2 = toolbar2.getPositionAndEnableList()) != null && positionAndEnableList2.contains(id.getConfName())) {
                return true;
            }
            return false;
        }
        return super.LJFF(id);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.optimize.OptimizedRecordToolbarCreator
    public final OptimizedRecordToolbarComponent LIZJ(ObjectContainer objectContainer, AbstractC2274651Dts parentScene) {
        boolean zBooleanValue;
        ShortVideoContext shortVideoContext;
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraRatio ratio;
        Boolean forceToolbarInVisible;
        InterfaceC765020Tsv interfaceC765020TsvLIZ;
        InterfaceC698510RLi interfaceC698510RLiLJLJJLL;
        Creation creation2;
        FeatureConfig featureConfig2;
        PageCamera pageCamera2;
        FeatureCamera feature2;
        FeatureCameraToolbar toolbar;
        Boolean forceExpand;
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZIZ = objectContainer;
        this.LIZJ = (ShortVideoContext) objectContainer.LJII(null, ShortVideoContext.class);
        C0RE3 c0re3LIZIZ = LIZIZ(objectContainer, parentScene);
        ShortVideoContext shortVideoContext2 = this.LIZJ;
        if (shortVideoContext2 != null && (creation2 = shortVideoContext2.U6) != null && (featureConfig2 = creation2.getFeatureConfig()) != null && (pageCamera2 = featureConfig2.getPageCamera()) != null && (feature2 = pageCamera2.getFeature()) != null && (toolbar = feature2.getToolbar()) != null && (forceExpand = toolbar.getForceExpand()) != null) {
            zBooleanValue = forceExpand.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.LIZ = zBooleanValue;
        InterfaceC1394960mIN interfaceC1394960mIN = c0re3LIZIZ.LJFF.LIZ;
        Intrinsics.checkNotNull(interfaceC1394960mIN);
        C0RDS c0rds = new C0RDS();
        ShortVideoContext shortVideoContext3 = this.LIZJ;
        if (shortVideoContext3 == null || !C0RE4.LIZJ(shortVideoContext3, OptimizedRecordToolbarLocalPosition.REVERSE_POSITION.getConfName())) {
            c0rds.LIZJ(new CameraSwitchingConfig(parentScene, objectContainer, false));
        }
        ShortVideoContext shortVideoContext4 = this.LIZJ;
        if (shortVideoContext4 == null || !C0RE4.LIZJ(shortVideoContext4, OptimizedRecordToolbarLocalPosition.FLASH_POSITION.getConfName())) {
            c0rds.LIZJ(new FlashConfig(parentScene, objectContainer));
        }
        if (C692310Qyw.LIZ(this.LIZJ)) {
            c0rds.LIZJ(new MicrophoneConfig(parentScene, objectContainer));
        }
        ShortVideoContext shortVideoContext5 = this.LIZJ;
        if (shortVideoContext5 != null && C0RE4.LJIIL(shortVideoContext5, true)) {
            c0rds.LIZJ(new RecordSettingConfig(parentScene, objectContainer));
        }
        ShortVideoContext shortVideoContext6 = this.LIZJ;
        if (shortVideoContext6 != null && C0RE4.LJIIZILJ(shortVideoContext6)) {
            c0rds.LIZJ(new CountDownConfig(parentScene, objectContainer));
        }
        ShortVideoContext shortVideoContext7 = this.LIZJ;
        if (shortVideoContext7 != null && C0RE4.LJIILJJIL(shortVideoContext7, true)) {
            c0rds.LIZJ(new BeautyConfig(parentScene, objectContainer, c0re3LIZIZ.LJFF.LIZIZ));
        }
        ShortVideoContext shortVideoContext8 = this.LIZJ;
        if (shortVideoContext8 != null && C0RE4.LJIL(shortVideoContext8)) {
            c0rds.LIZJ(new C685580Qo5(parentScene, objectContainer));
        }
        ShortVideoContext shortVideoContext9 = this.LIZJ;
        if (shortVideoContext9 != null && C0RE4.LJJII(shortVideoContext9) && (interfaceC765020TsvLIZ = C2268221DjV.LIZ()) != null && (interfaceC698510RLiLJLJJLL = interfaceC765020TsvLIZ.LJLJJLL()) != null && !interfaceC698510RLiLJLJJLL.LJ()) {
            c0rds.LIZJ(new NewScanConfig(parentScene, objectContainer, c0re3LIZIZ));
        }
        ShortVideoContext shortVideoContext10 = this.LIZJ;
        if (shortVideoContext10 != null && C0RE4.LJJIII(shortVideoContext10)) {
            c0rds.LIZJ(new SpeedConfig(parentScene, objectContainer));
        }
        ShortVideoContext shortVideoContext11 = this.LIZJ;
        if (shortVideoContext11 != null && C0RE4.LJJIFFI(shortVideoContext11)) {
            c0rds.LIZJ(new LivePhotoConfig(parentScene, objectContainer, c0re3LIZIZ.LJFF.LIZIZ));
        }
        ShortVideoContext shortVideoContext12 = this.LIZJ;
        if (shortVideoContext12 != null && C0RE4.LJIILL(shortVideoContext12) && ((shortVideoContext = this.LIZJ) == null || (creation = shortVideoContext.U6) == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || (ratio = feature.getRatio()) == null || (forceToolbarInVisible = ratio.getForceToolbarInVisible()) == null || !forceToolbarInVisible.booleanValue())) {
            c0rds.LIZJ(new ChangeRatioConfig(parentScene, objectContainer));
        }
        interfaceC1394960mIN.LJI(c0rds.LIZ, true);
        return new OptimizedRecordToolbarComponent(parentScene, objectContainer, c0re3LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.optimize.OptimizedRecordToolbarCreator, X.C0SE5
    public final /* bridge */ /* synthetic */ Object LIZ(ObjectContainer objectContainer, AbstractC2274651Dts abstractC2274651Dts, boolean z) {
        return LIZJ(objectContainer, abstractC2274651Dts);
    }
}
