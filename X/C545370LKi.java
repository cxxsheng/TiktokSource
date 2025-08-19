package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateList;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.ThemeConfig;
import com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL;
import com.ss.android.ugc.aweme.services.composer.editor.EditorComposerCompat;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.GeneralPostThemeData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniMiniAppModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import com.ss.ugc.aweme.effect.EditorEffect;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0LKi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C545370LKi {
    public static final void LIZ(CreationData creationData, Creation creation) {
        MicroAppModel microAppModel;
        String contentSource;
        String effectId;
        BizDataSchemaCompat bizDataSchemaCompat;
        ThemeConfig themeConfig;
        Object objCreateFailure;
        EditorComposerCompat editorComposerCompat;
        EditorComposerCompat editorComposerCompat2;
        EditInsertPropParam editInsertPropParam;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        EditorEffect effect;
        Boolean autoOpenPanel;
        EditorEffect effect2;
        Boolean autoApply;
        EditorEffect effect3;
        BizDataCompat bizDataCompat;
        String contentType;
        String contentType2;
        String contentSource2;
        BizDataCompat bizDataCompat2;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creation == null) {
            return;
        }
        creationData.setFeatureConfig(creation.getFeatureConfig());
        creationData.setFlowConfig(creation.getFlowConfig());
        creationData.getEditReportModel().setCreationModel(C0RE4.LJJIIZ(creation));
        InfiniMiniAppModel miniAppModel = creationData.getMiniAppModel();
        BizData bizData = creation.getBizData();
        PixelPlasticModel pixelPlasticModel = null;
        if ((bizData instanceof BizDataCompat) && (bizDataCompat2 = (BizDataCompat) bizData) != null) {
            microAppModel = bizDataCompat2.getMicroAppModel();
        } else {
            microAppModel = null;
        }
        miniAppModel.setMicroAppModel(microAppModel);
        BizData bizData2 = creation.getBizData();
        if (bizData2 != null) {
            contentSource = bizData2.getContentSource();
        } else {
            contentSource = null;
        }
        if (contentSource != null && !StringsKt__StringsKt.isBlank(contentSource)) {
            EditReportModel editReportModel = creationData.getEditReportModel();
            BizData bizData3 = creation.getBizData();
            if (bizData3 != null) {
                contentSource2 = bizData3.getContentSource();
            } else {
                contentSource2 = null;
            }
            editReportModel.setContentSource(contentSource2);
        } else {
            String contentSource3 = creationData.getEditReportModel().getContentSource();
            if (contentSource3 == null || StringsKt__StringsKt.isBlank(contentSource3)) {
                creationData.getEditReportModel().setContentSource("upload");
            }
        }
        BizData bizData4 = creation.getBizData();
        if (bizData4 != null && (contentType = bizData4.getContentType()) != null && !StringsKt__StringsKt.isBlank(contentType)) {
            EditReportModel editReportModel2 = creationData.getEditReportModel();
            BizData bizData5 = creation.getBizData();
            if (bizData5 != null) {
                contentType2 = bizData5.getContentType();
            } else {
                contentType2 = null;
            }
            editReportModel2.setContentType(contentType2);
        }
        BizData bizData6 = creation.getBizData();
        if ((bizData6 instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData6) != null) {
            creationData.getPassThroughData().setComposerMob(bizDataCompat.getComposerMob());
            creationData.getPassThroughData().setComposerPassData(bizDataCompat.getComposerPassData());
            if (bizDataCompat.getRequestCode() != -1) {
                creationData.getPassThroughData().setRequestCode(bizDataCompat.getRequestCode());
            }
        }
        EditorComposer infiniEditor = creation.getInfiniEditor();
        if (infiniEditor != null && (effect3 = infiniEditor.getEffect()) != null) {
            effectId = effect3.getEffectId();
        } else {
            effectId = null;
        }
        if (StringExtKt.isNotNullOrEmpty(effectId) && effectId != null) {
            EditInsertPropParam editInsertPropParam2 = new EditInsertPropParam("", false, false, new ArrayList(), new ArrayList(), new ArrayList());
            editInsertPropParam2.setPropId(effectId);
            EditorComposer infiniEditor2 = creation.getInfiniEditor();
            if (infiniEditor2 != null && (effect2 = infiniEditor2.getEffect()) != null && (autoApply = effect2.getAutoApply()) != null) {
                zBooleanValue = autoApply.booleanValue();
            } else {
                zBooleanValue = true;
            }
            editInsertPropParam2.setAutoApply(zBooleanValue);
            EditorComposer infiniEditor3 = creation.getInfiniEditor();
            if (infiniEditor3 != null && (effect = infiniEditor3.getEffect()) != null && (autoOpenPanel = effect.getAutoOpenPanel()) != null) {
                zBooleanValue2 = autoOpenPanel.booleanValue();
            } else {
                zBooleanValue2 = true;
            }
            editInsertPropParam2.setAutoOpenPanel(zBooleanValue2);
            creationData.getRecordPropModel().setEditInsertPropParam(editInsertPropParam2);
            creationData.getRecordPropModel().setFromPropEffectId(effectId);
        }
        EditorComposer infiniEditor4 = creation.getInfiniEditor();
        if ((infiniEditor4 instanceof InfiniComposerDSL) && (editorComposerCompat2 = (EditorComposerCompat) infiniEditor4) != null && (editInsertPropParam = editorComposerCompat2.getEditInsertPropParam()) != null && creationData.getRecordPropModel().getEditInsertPropParam() == null && ((!editInsertPropParam.getInsertTemplateIds().isEmpty()) || (!editInsertPropParam.getInsertEditPropIds().isEmpty()))) {
            creationData.getRecordPropModel().setEditInsertPropParam(editInsertPropParam);
        }
        EditorComposer infiniEditor5 = creation.getInfiniEditor();
        if ((infiniEditor5 instanceof EditorComposerCompat) && (editorComposerCompat = (EditorComposerCompat) infiniEditor5) != null) {
            pixelPlasticModel = editorComposerCompat.getPixelPlasticModel();
        }
        creationData.setPixelPlasticModel(pixelPlasticModel);
        BizData bizData7 = creation.getBizData();
        if ((bizData7 instanceof BizDataSchemaCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData7) != null && (themeConfig = bizDataSchemaCompat.getThemeConfig()) != null) {
            try {
                objCreateFailure = ((CKGenericTemplateList) C2317371Fga.LIZIZ.fromJson(themeConfig.getTemplateModeList(), CKGenericTemplateList.class)).getTemplate_list();
                if (objCreateFailure == null) {
                    objCreateFailure = CollectionsKt__CollectionsKt.emptyList();
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.ut.InfiniDataComposerAdapterKt", "fillComposerData", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = listEmptyList;
            }
            List list = (List) objCreateFailure;
            List<String> materialIds = themeConfig.getMaterialIds();
            if (materialIds == null) {
                materialIds = CollectionsKt__CollectionsKt.emptyList();
            }
            creationData.setGeneralPostThemeData(new GeneralPostThemeData(list, materialIds, false, themeConfig.getThemeId(), themeConfig.getCategoryId(), themeConfig.getMobData()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r13, com.ss.android.ugc.aweme.services.composer.common.Creation r14, java.lang.Boolean r15) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C545370LKi.LIZIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, com.ss.android.ugc.aweme.services.composer.common.Creation, java.lang.Boolean):void");
    }
}
