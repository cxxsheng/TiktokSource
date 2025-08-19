package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.draft.AlbumComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.BizDataComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.CameraComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.DataConfigComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FeatureConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FlowConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.InfiniEditorComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.PublishComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.feature.ComponentLoadMode;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.album.FeatureAlbumDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbumDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.features.FeatureAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraTabMode;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCameraFeatureDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraRatio;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraTab;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.Ratio;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditorFeatureDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorDraft;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation;
import com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature;
import com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraConfig;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraCreationType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFeatureType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFlowType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraPassData;
import com.ss.android.ugc.aweme.social.camera.config.base.BaseMerger;
import com.ss.android.ugc.aweme.social.camera.config.base.DefaultFeatureConfigCreator;
import com.ss.android.ugc.aweme.social.camera.config.base.DefaultFlowConfigCreator;
import com.ss.android.ugc.aweme.social.camera.config.base.DefaultMerger;
import com.ss.android.ugc.aweme.social.camera.config.base.SocialCameraBaseCreationCreator;
import com.ss.android.ugc.aweme.social.camera.config.schema.SchemePathFeatureConfigCreator;
import com.ss.android.ugc.aweme.social.camera.config.text.SocialTextCreationCreator;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraResetCreationIdForReshootSetting;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS308S0000000_12;
import kotlin.jvm.internal.ALambdaS313S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0LCo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C543350LCo {
    public static final C543350LCo LIZ = new C543350LCo();

    public final ISocialCameraFlow LIZJ(SocialCameraFlowType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C543380LCr.LIZJ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            return new ISocialCameraFlow() { // from class: X.0LCz
                                @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow
                                public final String name() {
                                    return "social_camera_text_flow_name";
                                }

                                @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow
                                public final FlowConfig LIZJ() {
                                    return CreationDslKt.flowConfig(AFLambdaS365S0000000_12.get$arr$(771));
                                }

                                @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow
                                public final void LIZ(Function2<? super String, ? super Function1<? super FlowConfigDraftModel, ? extends FlowConfig>, Unit> function2) {
                                    ISocialCameraFlow.DefaultImpls.LIZ(this, function2);
                                }

                                @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow
                                public final FlowConfig LIZIZ(FlowConfig flowConfig) {
                                    return LIZJ();
                                }
                            };
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return new ISocialCameraFlow() { // from class: X.0LCv
                        public static final ISocialCameraFlow LIZIZ = C543350LCo.LIZ.LIZJ(SocialCameraFlowType.FOLLOW_SHOOT);

                        @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow
                        public final String name() {
                            return "social_camera_flow_name_ai_follow_shoot";
                        }

                        @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow
                        public final FlowConfig LIZJ() {
                            return LIZIZ.LIZJ();
                        }

                        @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow
                        public final void LIZ(Function2<? super String, ? super Function1<? super FlowConfigDraftModel, ? extends FlowConfig>, Unit> function2) {
                            ISocialCameraFlow.DefaultImpls.LIZ(this, function2);
                        }

                        @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow
                        public final FlowConfig LIZIZ(FlowConfig flowConfig) {
                            FlowConfig flowConfigLIZJ = LIZJ();
                            if (flowConfig != null) {
                                flowConfig.setFlowAlbum(flowConfigLIZJ.getFlowAlbum());
                                flowConfig.setFlowEditor(flowConfigLIZJ.getFlowEditor());
                                flowConfig.setFlowPublish(flowConfigLIZJ.getFlowPublish());
                                return flowConfig;
                            }
                            return LIZIZ.LIZJ();
                        }
                    };
                }
                return new ISocialCameraFlow() { // from class: X.0LCx
                    public static final ISocialCameraFlow LIZIZ = C543350LCo.LIZ.LIZJ(SocialCameraFlowType.DEFAULT);

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow
                    public final String name() {
                        return "social_camera_flow_name_follow_shoot";
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow
                    public final FlowConfig LIZJ() {
                        FlowConfig flowConfigLIZJ = LIZIZ.LIZJ();
                        flowConfigLIZJ.setFlowAlbum(null);
                        return flowConfigLIZJ;
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow
                    public final void LIZ(Function2<? super String, ? super Function1<? super FlowConfigDraftModel, ? extends FlowConfig>, Unit> function2) {
                        ISocialCameraFlow.DefaultImpls.LIZ(this, function2);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow
                    public final FlowConfig LIZIZ(FlowConfig flowConfig) {
                        return LIZJ();
                    }
                };
            }
            return new ISocialCameraFlow() { // from class: X.0LCw
                public static final ISocialCameraFlow LIZIZ = C543350LCo.LIZ.LIZJ(SocialCameraFlowType.DEFAULT);
                public static final String LIZJ;

                @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow
                public final String name() {
                    return LIZJ;
                }

                @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow
                public final FlowConfig LIZJ() {
                    return LIZIZ.LIZJ();
                }

                static {
                    C2252381Cz3.LIZIZ.LIZLLL().LJIJ();
                    LIZJ = "social_camera_main_shoot_flow_name";
                }

                @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow
                public final void LIZ(Function2<? super String, ? super Function1<? super FlowConfigDraftModel, ? extends FlowConfig>, Unit> function2) {
                    ISocialCameraFlow.DefaultImpls.LIZ(this, function2);
                }

                @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow
                public final FlowConfig LIZIZ(FlowConfig flowConfig) {
                    return LIZJ();
                }
            };
        }
        return DefaultFlowConfigCreator.LIZ;
    }

    public final ISocialCameraCreation LIZ(SocialCameraCreationType type, final Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (C543380LCr.LIZ[type.ordinal()]) {
            case 1:
                return new ISocialCameraCreation() { // from class: X.0LCm
                    public static final SocialCameraBaseCreationCreator LIZIZ = new SocialCameraBaseCreationCreator(new DefaultMerger(), "IndependentPathSocialCreationCreator");

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LIZLLL() {
                        return "DEFAULT";
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LIZ() {
                        return ISocialCameraCreation.DefaultImpls.LJFF(this);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LIZIZ() {
                        return ISocialCameraCreation.DefaultImpls.LIZLLL(this);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LJ() {
                        return ISocialCameraCreation.DefaultImpls.LJ(this);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LJI() {
                        return ISocialCameraCreation.DefaultImpls.LIZ(this);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LJIIJ() {
                        return ISocialCameraCreation.DefaultImpls.LIZJ(this);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LJIIJJI() {
                        return ISocialCameraCreation.DefaultImpls.LIZIZ(this);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final Creation LJII(Creation creation) {
                        Intrinsics.checkNotNullParameter(creation, "creation");
                        LIZIZ.LJII(creation);
                        return creation;
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final Creation LJIIIZ(C535300KsH params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        return LIZIZ.LJIIIZ(params);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final void LIZJ(BizDataComposerDraftModel bizDataComposerDraftModel, BizData bizData) {
                        Intrinsics.checkNotNullParameter(bizData, "bizData");
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final void LJIIIIZZ(InfiniEditorComposerDraftModel infiniEditorComposerDraftModel, EditorComposer editorComposer) {
                        Intrinsics.checkNotNullParameter(editorComposer, "editorComposer");
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final void LJFF(Function2<? super String, ? super Function1<? super CameraComposerDraftModel, ? extends CameraComposer>, Unit> function2, Function2<? super String, ? super Function1<? super InfiniEditorComposerDraftModel, ? extends EditorComposer>, Unit> function22, Function2<? super String, ? super Function1<? super PublishComposerDraftModel, ? extends PublishComposer>, Unit> function23, Function2<? super String, ? super Function1<? super AlbumComposerDraftModel, ? extends AlbumComposer>, Unit> function24, Function2<? super String, ? super Function1<? super BizDataComposerDraftModel, ? extends BizData>, Unit> function25, Function2<? super String, ? super Function1<? super DataConfigComposerDraftModel, ? extends DataConfig>, Unit> function26) {
                        ISocialCameraCreation.DefaultImpls.LJI(this, function2, function22, function23, function24, function25, function26);
                    }
                };
            case 2:
                return new ISocialCameraCreation() { // from class: X.0LCi
                    public static final ISocialCameraCreation LIZIZ = C543350LCo.LIZ.LIZ(SocialCameraCreationType.DEFAULT, null);

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LIZLLL() {
                        return "MAIN_SHOOT";
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LIZ() {
                        C2252381Cz3.LIZIZ.LIZLLL().LJIIL();
                        return "social_camera_main_shoot_publish_name";
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LIZIZ() {
                        C2252381Cz3.LIZIZ.LIZLLL().LIZIZ();
                        return "social_camera_main_shoot_data_name";
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LJ() {
                        C2252381Cz3.LIZIZ.LIZLLL().LJIIJ();
                        return "social_camera_main_shoot_editor_name";
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LJI() {
                        C2252381Cz3.LIZIZ.LIZLLL().LJIIIZ();
                        return "social_camera_main_shoot_album_name";
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LJIIJ() {
                        C2252381Cz3.LIZIZ.LIZLLL().LJIILL();
                        return "social_camera_main_shoot_camera_name";
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LJIIJJI() {
                        C2252381Cz3.LIZIZ.LIZLLL().LJIILJJIL();
                        return "social_camera_main_shoot_biz_data_name";
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final Creation LJII(Creation creation) {
                        Intrinsics.checkNotNullParameter(creation, "creation");
                        return LIZIZ.LJII(creation);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final Creation LJIIIZ(C535300KsH params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        return LIZIZ.LJIIIZ(params);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final void LJIIIIZZ(InfiniEditorComposerDraftModel infiniEditorComposerDraftModel, EditorComposer editorComposer) {
                        Intrinsics.checkNotNullParameter(editorComposer, "editorComposer");
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final void LIZJ(BizDataComposerDraftModel bizDataComposerDraftModel, BizData bizData) {
                        String content;
                        Object objCreateFailure;
                        Intrinsics.checkNotNullParameter(bizData, "bizData");
                        if (bizDataComposerDraftModel != null && (content = bizDataComposerDraftModel.getContent()) != null) {
                            Object obj = null;
                            if (!StringsKt__StringsKt.isBlank(content)) {
                                try {
                                    objCreateFailure = (C0LD0) GsonUtil.fromJson(content, C0LD0.class);
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.cam1.con1.mainshoot.MainShootCreationCreator", "recoverBizDataFromDraftModel", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                                    obj = objCreateFailure;
                                }
                                C0LD0 c0ld0 = (C0LD0) obj;
                                if (c0ld0 != null) {
                                    bizData.setEnterFrom(c0ld0.LIZ());
                                    bizData.setShootWay(c0ld0.LIZJ());
                                    if (((Boolean) SocialCameraResetCreationIdForReshootSetting.LIZ.getValue()).booleanValue()) {
                                        String string = UUID.randomUUID().toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        ALog.i("MainShootCreationCreator", O.C("set uuid bizData.hashCode = ", Integer.valueOf(bizData.hashCode()), ", before creation id = ", bizData.getCreationId(), ", after creation id = ", string));
                                        bizData.setCreationId(string);
                                    }
                                }
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final void LJFF(Function2<? super String, ? super Function1<? super CameraComposerDraftModel, ? extends CameraComposer>, Unit> function2, Function2<? super String, ? super Function1<? super InfiniEditorComposerDraftModel, ? extends EditorComposer>, Unit> function22, Function2<? super String, ? super Function1<? super PublishComposerDraftModel, ? extends PublishComposer>, Unit> function23, Function2<? super String, ? super Function1<? super AlbumComposerDraftModel, ? extends AlbumComposer>, Unit> function24, Function2<? super String, ? super Function1<? super BizDataComposerDraftModel, ? extends BizData>, Unit> function25, Function2<? super String, ? super Function1<? super DataConfigComposerDraftModel, ? extends DataConfig>, Unit> function26) {
                        ISocialCameraCreation.DefaultImpls.LJI(this, function2, function22, function23, function24, function25, function26);
                    }
                };
            case 3:
                return C543300LCj.LIZ;
            case 4:
                return new ISocialCameraCreation() { // from class: X.0LCl
                    public static final ISocialCameraCreation LIZIZ = C543350LCo.LIZ.LIZ(SocialCameraCreationType.FOLLOW_SHOOT, null);

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LIZLLL() {
                        return "AI_SHOOT";
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LIZ() {
                        return ISocialCameraCreation.DefaultImpls.LJFF(this);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LIZIZ() {
                        return ISocialCameraCreation.DefaultImpls.LIZLLL(this);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LJ() {
                        return ISocialCameraCreation.DefaultImpls.LJ(this);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LJI() {
                        return ISocialCameraCreation.DefaultImpls.LIZ(this);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LJIIJ() {
                        return ISocialCameraCreation.DefaultImpls.LIZJ(this);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LJIIJJI() {
                        return ISocialCameraCreation.DefaultImpls.LIZIZ(this);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final Creation LJIIIZ(C535300KsH params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        return LIZIZ.LJIIIZ(params);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final Creation LJII(Creation creation) {
                        Intrinsics.checkNotNullParameter(creation, "creation");
                        CameraComposer camera = creation.getCamera();
                        Creation creationLJII = LIZIZ.LJII(creation);
                        creationLJII.setCamera(camera);
                        return creationLJII;
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final void LIZJ(BizDataComposerDraftModel bizDataComposerDraftModel, BizData bizData) {
                        Intrinsics.checkNotNullParameter(bizData, "bizData");
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final void LJIIIIZZ(InfiniEditorComposerDraftModel infiniEditorComposerDraftModel, EditorComposer editorComposer) {
                        Intrinsics.checkNotNullParameter(editorComposer, "editorComposer");
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final void LJFF(Function2<? super String, ? super Function1<? super CameraComposerDraftModel, ? extends CameraComposer>, Unit> function2, Function2<? super String, ? super Function1<? super InfiniEditorComposerDraftModel, ? extends EditorComposer>, Unit> function22, Function2<? super String, ? super Function1<? super PublishComposerDraftModel, ? extends PublishComposer>, Unit> function23, Function2<? super String, ? super Function1<? super AlbumComposerDraftModel, ? extends AlbumComposer>, Unit> function24, Function2<? super String, ? super Function1<? super BizDataComposerDraftModel, ? extends BizData>, Unit> function25, Function2<? super String, ? super Function1<? super DataConfigComposerDraftModel, ? extends DataConfig>, Unit> function26) {
                        ISocialCameraCreation.DefaultImpls.LJI(this, function2, function22, function23, function24, function25, function26);
                    }
                };
            case 5:
                return SocialTextCreationCreator.LIZ;
            case 6:
                return new ISocialCameraCreation(map) { // from class: X.0LCk
                    public final Map<String, Object> LIZ;
                    public final SocialCameraBaseCreationCreator LIZIZ = new SocialCameraBaseCreationCreator(new BaseMerger(), "SchemePathCreationCreator");

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LIZLLL() {
                        return "SCHEME";
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LIZ() {
                        return ISocialCameraCreation.DefaultImpls.LJFF(this);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LIZIZ() {
                        return ISocialCameraCreation.DefaultImpls.LIZLLL(this);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LJ() {
                        return ISocialCameraCreation.DefaultImpls.LJ(this);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LJI() {
                        return ISocialCameraCreation.DefaultImpls.LIZ(this);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LJIIJ() {
                        return ISocialCameraCreation.DefaultImpls.LIZJ(this);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final String LJIIJJI() {
                        return ISocialCameraCreation.DefaultImpls.LIZIZ(this);
                    }

                    {
                        this.LIZ = map;
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final Creation LJII(Creation creation) {
                        Intrinsics.checkNotNullParameter(creation, "creation");
                        this.LIZIZ.LJII(creation);
                        BizData bizData = creation.getBizData();
                        if (bizData != null) {
                            LJIIL(bizData);
                        }
                        return creation;
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final Creation LJIIIZ(C535300KsH params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Creation creationLJIIIZ = this.LIZIZ.LJIIIZ(params);
                        BizData bizData = creationLJIIIZ.getBizData();
                        if (bizData != null) {
                            LJIIL(bizData);
                        }
                        return creationLJIIIZ;
                    }

                    public final void LJIIL(BizData bizData) {
                        Map<PassDataType, ? extends ComposerPassData> linkedHashMap;
                        bizData.getCoreTrackParams().put("from_social_scheme", ProfileManager.VERSION);
                        if (!(bizData instanceof BizDataCompat)) {
                            return;
                        }
                        BizDataCompat bizDataCompat = (BizDataCompat) bizData;
                        Map<PassDataType, ComposerPassData> composerPassData = bizDataCompat.getComposerPassData();
                        if (composerPassData == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(composerPassData)) == null) {
                            linkedHashMap = new LinkedHashMap<>();
                        }
                        linkedHashMap.put(PassDataType.SOCIAL_CAMERA, new SocialCameraPassData(new SocialCameraConfig(SocialCameraCreationType.SCHEME, SocialCameraFeatureType.SCHEME, SocialCameraFlowType.DEFAULT), this.LIZ));
                        bizDataCompat.setComposerPassData(linkedHashMap);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final void LIZJ(BizDataComposerDraftModel bizDataComposerDraftModel, BizData bizData) {
                        Intrinsics.checkNotNullParameter(bizData, "bizData");
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final void LJIIIIZZ(InfiniEditorComposerDraftModel infiniEditorComposerDraftModel, EditorComposer editorComposer) {
                        Intrinsics.checkNotNullParameter(editorComposer, "editorComposer");
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
                    public final void LJFF(Function2<? super String, ? super Function1<? super CameraComposerDraftModel, ? extends CameraComposer>, Unit> function2, Function2<? super String, ? super Function1<? super InfiniEditorComposerDraftModel, ? extends EditorComposer>, Unit> function22, Function2<? super String, ? super Function1<? super PublishComposerDraftModel, ? extends PublishComposer>, Unit> function23, Function2<? super String, ? super Function1<? super AlbumComposerDraftModel, ? extends AlbumComposer>, Unit> function24, Function2<? super String, ? super Function1<? super BizDataComposerDraftModel, ? extends BizData>, Unit> function25, Function2<? super String, ? super Function1<? super DataConfigComposerDraftModel, ? extends DataConfig>, Unit> function26) {
                        ISocialCameraCreation.DefaultImpls.LJI(this, function2, function22, function23, function24, function25, function26);
                    }
                };
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final ISocialCameraFeature LIZIZ(SocialCameraFeatureType type, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (C543380LCr.LIZIZ[type.ordinal()]) {
            case 1:
                return DefaultFeatureConfigCreator.LIZ;
            case 2:
                return new ISocialCameraFeature() { // from class: X.0LCt
                    public static final ISocialCameraFeature LIZIZ = C543350LCo.LIZ.LIZIZ(SocialCameraFeatureType.DEFAULT, null);
                    public static final String LIZJ;

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
                    public final String name() {
                        return LIZJ;
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
                    public final FeatureConfig LIZLLL() {
                        return LIZIZ.LIZLLL();
                    }

                    static {
                        C2252381Cz3.LIZIZ.LIZLLL().LJIIIIZZ();
                        LIZJ = "social_camera_main_shoot_feature_name";
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
                    public final void LIZ(Function2<? super String, ? super Function1<? super FeatureConfigDraftModel, ? extends FeatureConfig>, Unit> function2) {
                        ISocialCameraFeature.DefaultImpls.LIZ(this, function2);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
                    public final FeatureConfig LIZJ(FeatureConfig featureConfig) {
                        return LIZLLL();
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
                    public final void LIZIZ(FeatureConfigDraftModel featureConfigDraftModel, FeatureConfig featureConfig) {
                        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
                    }
                };
            case 3:
                return new ISocialCameraFeature() { // from class: X.0zyq
                    public static final ISocialCameraFeature LIZIZ = C543350LCo.LIZ.LIZIZ(SocialCameraFeatureType.DEFAULT, null);

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
                    public final String name() {
                        return "social_camera_feature_name_follow_shoot";
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
                    public final FeatureConfig LIZLLL() {
                        Object objCreateFailure;
                        FeatureConfig featureConfigLIZLLL = LIZIZ.LIZLLL();
                        PageEditor pageEditor = featureConfigLIZLLL.getPageEditor();
                        if (pageEditor == null) {
                            pageEditor = new PageEditor(null, null, ComponentLoadMode.DECREASE, null, null, null, null);
                        }
                        FeatureEditor feature = pageEditor.getFeature();
                        if (feature == null) {
                            feature = new PageEditorFeatureDSL();
                        }
                        FeatureEditorDraft draft = feature.getDraft();
                        Object obj = null;
                        if (draft == null) {
                            draft = new FeatureEditorDraft(null);
                        }
                        LJFF(draft);
                        PageAlbumDSL pageAlbumDSL = new PageAlbumDSL();
                        FeatureAlbum feature2 = pageAlbumDSL.getFeature();
                        if (feature2 == null) {
                            feature2 = new FeatureAlbumDSL();
                        }
                        LJ(feature2);
                        featureConfigLIZLLL.setPageAlbum(pageAlbumDSL);
                        PageCamera pageCamera = featureConfigLIZLLL.getPageCamera();
                        if (pageCamera == null) {
                            pageCamera = new PageCamera(null, null, null, null, null, null);
                        }
                        FeatureCamera feature3 = pageCamera.getFeature();
                        if (feature3 == null) {
                            feature3 = new PageCameraFeatureDSL();
                        }
                        FeatureCameraTab tab = feature3.getTab();
                        if (tab != null) {
                            C0LD2.LIZ(tab, FeatureCameraTab.class, new ALambdaS308S0000000_12(4));
                            try {
                                Result.m1866constructorimpl(tab);
                                objCreateFailure = tab;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.cam1.con1.followshoot.FollowShootSocialFeatureConfigCreator", "mergeTabParams", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("merge social camera but prams not compat: ");
                                sb.append(thM1869exceptionOrNullimpl.getMessage());
                                EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                            }
                            if (tab.containsMode(CameraShootMode.SHOOT_MODE_STORY.getLabel())) {
                                Iterator<T> it = tab.getModeList().iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    Object next = it.next();
                                    if (Intrinsics.areEqual(((FeatureCameraTabMode) next).getModeId(), tab.getLandingModeId())) {
                                        obj = next;
                                        break;
                                    }
                                }
                                FeatureCameraTabMode featureCameraTabMode = (FeatureCameraTabMode) obj;
                                if (featureCameraTabMode != null) {
                                    featureCameraTabMode.setLandingSubModeId(CameraShootMode.SHOOT_MODE_QUICK.getLabel());
                                }
                            }
                        }
                        PageCamera pageCamera2 = featureConfigLIZLLL.getPageCamera();
                        if (pageCamera2 == null) {
                            pageCamera2 = new PageCamera(null, null, null, null, null, null);
                        }
                        FeatureCamera feature4 = pageCamera2.getFeature();
                        if (feature4 == null) {
                            feature4 = new PageCameraFeatureDSL();
                        }
                        FeatureCameraRatio ratio = feature4.getRatio();
                        if (ratio != null) {
                            ratio.setInitialRatio(Integer.valueOf(Ratio.RATIO_9_TO_16.getKey()));
                        }
                        return featureConfigLIZLLL;
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
                    public final void LIZ(Function2<? super String, ? super Function1<? super FeatureConfigDraftModel, ? extends FeatureConfig>, Unit> function2) {
                        ISocialCameraFeature.DefaultImpls.LIZ(this, function2);
                    }

                    public static void LJ(FeatureAlbum featureAlbum) {
                        Object objCreateFailure;
                        C0LD2.LIZ(featureAlbum, FeatureAlbum.class, new ALambdaS313S0000000_16(1));
                        try {
                            Result.m1866constructorimpl(featureAlbum);
                            objCreateFailure = featureAlbum;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.cam1.con1.followshoot.FollowShootSocialFeatureConfigCreator", "mer", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("merge social camera but prams not compat: ");
                            sb.append(thM1869exceptionOrNullimpl.getMessage());
                            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                        }
                        featureAlbum.setNextButtonBackground(Integer.valueOf(R.drawable.__res_0x7f085c08));
                        featureAlbum.setAddButtonBackground(Integer.valueOf(R.drawable.__res_0x7f085c0b));
                        featureAlbum.setDisableNotes(Boolean.TRUE);
                    }

                    public static void LJFF(FeatureEditorDraft featureEditorDraft) {
                        Object objCreateFailure;
                        C0LD2.LIZ(featureEditorDraft, FeatureEditorDraft.class, new Function0<Object>() { // from class: com.ss.android.ugc.aweme.social.camera.config.followshoot.FollowShootSocialFeatureConfigCreator$merge$$inlined$tryAsOrDefault$2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return new FeatureEditorDraft(null);
                            }
                        });
                        try {
                            Result.m1866constructorimpl(featureEditorDraft);
                            objCreateFailure = featureEditorDraft;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.cam1.con1.followshoot.FollowShootSocialFeatureConfigCreator", "mer", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("merge social camera but prams not compat: ");
                            sb.append(thM1869exceptionOrNullimpl.getMessage());
                            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                        }
                        featureEditorDraft.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
                    public final FeatureConfig LIZJ(FeatureConfig featureConfig) {
                        FeatureConfig featureConfigLIZLLL = LIZLLL();
                        if (featureConfig != null) {
                            featureConfig.setPageCamera(featureConfigLIZLLL.getPageCamera());
                            PageEditor pageEditor = featureConfigLIZLLL.getPageEditor();
                            if (pageEditor != null) {
                                FeatureEditor feature = pageEditor.getFeature();
                                if (feature == null) {
                                    feature = new PageEditorFeatureDSL();
                                }
                                FeatureEditorDraft draft = feature.getDraft();
                                if (draft == null) {
                                    draft = new FeatureEditorDraft(null);
                                }
                                LJFF(draft);
                            } else {
                                pageEditor = null;
                            }
                            featureConfig.setPageEditor(pageEditor);
                            featureConfig.setPagePublish(featureConfigLIZLLL.getPagePublish());
                            featureConfig.setPagePreview(featureConfigLIZLLL.getPagePreview());
                            PageAlbum pageAlbum = featureConfig.getPageAlbum();
                            if (pageAlbum == null) {
                                pageAlbum = new PageAlbumDSL();
                            }
                            FeatureAlbum feature2 = pageAlbum.getFeature();
                            if (feature2 == null) {
                                feature2 = new FeatureAlbumDSL();
                            }
                            LJ(feature2);
                            return featureConfig;
                        }
                        return LIZLLL();
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
                    public final void LIZIZ(FeatureConfigDraftModel featureConfigDraftModel, FeatureConfig featureConfig) {
                        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
                    }
                };
            case 4:
                return new ISocialCameraFeature() { // from class: X.0zyr
                    public static final ISocialCameraFeature LIZIZ = C543350LCo.LIZ.LIZIZ(SocialCameraFeatureType.FOLLOW_SHOOT, null);

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
                    public final String name() {
                        return "social_camera_feature_name_ai_follow_shoot";
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
                    public final FeatureConfig LIZLLL() {
                        return LIZIZ.LIZLLL();
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
                    public final void LIZ(Function2<? super String, ? super Function1<? super FeatureConfigDraftModel, ? extends FeatureConfig>, Unit> function2) {
                        ISocialCameraFeature.DefaultImpls.LIZ(this, function2);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:13:0x0023 A[PHI: r6
                      0x0023: PHI (r6v5 com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig) = 
                      (r6v1 com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig)
                      (r6v0 com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig)
                     binds: [B:11:0x001f, B:4:0x0007] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig LIZJ(com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig r6) {
                        /*
                            r5 = this;
                            com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig r4 = r5.LIZLLL()
                            r3 = 0
                            if (r4 == 0) goto L9
                            if (r6 != 0) goto L23
                        L9:
                            com.ss.android.ugc.aweme.utils.SocialLog r0 = com.ss.android.ugc.aweme.utils.SocialLog.LIZ
                            java.lang.String r2 = "AIShootSocialFeatureConfigCreator"
                            r1 = 5
                            java.lang.String r0 = "merge social camera but params not compat"
                            com.ss.android.ugc.aweme.utils.SocialLog.LJ(r1, r2, r0, r3)
                            if (r6 != 0) goto L1f
                            r6 = r4
                            if (r6 != 0) goto L1f
                            com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature r0 = X.C1921020zyr.LIZIZ
                            com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig r6 = r0.LIZLLL()
                        L1e:
                            return r6
                        L1f:
                            if (r4 != 0) goto L23
                            r0 = r3
                            goto L27
                        L23:
                            com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbum r0 = r4.getPageAlbum()
                        L27:
                            r6.setPageAlbum(r0)
                            if (r4 == 0) goto L6b
                            com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor r0 = r4.getPageEditor()
                        L30:
                            r6.setPageEditor(r0)
                            if (r4 == 0) goto L69
                            com.ss.android.ugc.aweme.services.composer.feature.publish.PagePublish r0 = r4.getPagePublish()
                        L39:
                            r6.setPagePublish(r0)
                            if (r4 == 0) goto L67
                            com.ss.android.ugc.aweme.services.composer.feature.preview.PagePreview r0 = r4.getPagePreview()
                        L42:
                            r6.setPagePreview(r0)
                            com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera r0 = r6.getPageCamera()
                            if (r0 == 0) goto L1e
                            com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera r1 = r0.getFeature()
                            if (r1 == 0) goto L1e
                            if (r4 == 0) goto L63
                            com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera r0 = r4.getPageCamera()
                            if (r0 == 0) goto L63
                            com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera r0 = r0.getFeature()
                            if (r0 == 0) goto L63
                            com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraMob r3 = r0.getMob()
                        L63:
                            r1.setMob(r3)
                            return r6
                        L67:
                            r0 = r3
                            goto L42
                        L69:
                            r0 = r3
                            goto L39
                        L6b:
                            r0 = r3
                            goto L30
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1921020zyr.LIZJ(com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig):com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig");
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
                    public final void LIZIZ(FeatureConfigDraftModel featureConfigDraftModel, FeatureConfig featureConfig) {
                        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
                    }
                };
            case 5:
                return new ISocialCameraFeature() { // from class: X.0LCp
                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
                    public final String name() {
                        return "social_camera_text_feature_name";
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
                    public final FeatureConfig LIZLLL() {
                        return CreationDslKt.featureConfig(AFLambdaS396S0000000_38.get$arr$(667));
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
                    public final void LIZ(Function2<? super String, ? super Function1<? super FeatureConfigDraftModel, ? extends FeatureConfig>, Unit> function2) {
                        ISocialCameraFeature.DefaultImpls.LIZ(this, function2);
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
                    public final FeatureConfig LIZJ(FeatureConfig featureConfig) {
                        return LIZLLL();
                    }

                    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
                    public final void LIZIZ(FeatureConfigDraftModel featureConfigDraftModel, FeatureConfig featureConfig) {
                        String content;
                        Object objCreateFailure;
                        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
                        if (featureConfigDraftModel != null && (content = featureConfigDraftModel.getContent()) != null) {
                            Object obj = null;
                            if (!StringsKt__StringsKt.isBlank(content)) {
                                try {
                                    objCreateFailure = (C2025307po) GsonUtil.fromJson(content, C2025307po.class);
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.cam1.con1.tex.SocialTextFeatureConfigCreator", "recoverFromDraftModel", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                                    obj = objCreateFailure;
                                }
                                C2025307po c2025307po = (C2025307po) obj;
                                if (c2025307po != null) {
                                    featureConfig.setInMainShoot(Boolean.valueOf(c2025307po.LIZIZ()));
                                }
                            }
                        }
                    }
                };
            case 6:
                return new SchemePathFeatureConfigCreator(map);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
