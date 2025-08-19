package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.property.ToolCheckAbnormalDraftFile;
import com.ss.android.ugc.aweme.services.external.ui.VideoPublishConfig;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniThirdPartyShareData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creative.BeautyModel;
import com.ss.ugc.aweme.creative.PublishModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0TMj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749740TMj {
    public static final void LIZIZ(CreationData creationData, VideoPublishConfig videoPublishConfig) throws JSONException {
        String str;
        String contentSource;
        String contentType;
        boolean zBooleanValue;
        String string;
        List<AVChallenge> challengeList;
        ArrayList<String> hashTags;
        String string2;
        String string3;
        String string4;
        String activityMobJson;
        String activityMobJson2;
        String activityMobJson3;
        Boolean enterRecordWithoutLogin;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Intrinsics.checkNotNullParameter(videoPublishConfig, "videoPublishConfig");
        creationData.getThirdPartyShare().setFromShareLink(true);
        creationData.getTodoData().setFromCreatorWeekly(videoPublishConfig.getShowCancel());
        InfiniThirdPartyShareData thirdPartyShare = creationData.getThirdPartyShare();
        ShareContext shareContext = videoPublishConfig.getShareContext();
        if (shareContext != null) {
            str = shareContext.mAppName;
        } else {
            str = null;
        }
        thirdPartyShare.setShareLinkAppName(str);
        BeautyModel beautyModel = new BeautyModel(null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, new ArrayList(), 0, 0, -1, new ArrayList(), null);
        beautyModel.setBeautyType(-1);
        beautyModel.setFaceBeauty(0);
        beautyModel.setUseBeauty(0);
        creationData.setBeautyModel(beautyModel);
        EditReportModel editReportModel = new EditReportModel();
        editReportModel.setDraftId(0);
        editReportModel.setShootWay(videoPublishConfig.getShootWay());
        EditReportModel reportModel = videoPublishConfig.getReportModel();
        if (reportModel != null) {
            contentSource = reportModel.getContentSource();
        } else {
            contentSource = null;
        }
        editReportModel.setContentSource(contentSource);
        EditReportModel reportModel2 = videoPublishConfig.getReportModel();
        if (reportModel2 != null) {
            contentType = reportModel2.getContentType();
        } else {
            contentType = null;
        }
        editReportModel.setContentType(contentType);
        String enterFrom = videoPublishConfig.getEnterFrom();
        if (enterFrom == null) {
            enterFrom = "";
        }
        editReportModel.setEnterFrom(enterFrom);
        EditReportModel reportModel3 = videoPublishConfig.getReportModel();
        if (reportModel3 != null && (enterRecordWithoutLogin = reportModel3.getEnterRecordWithoutLogin()) != null) {
            zBooleanValue = enterRecordWithoutLogin.booleanValue();
        } else {
            zBooleanValue = false;
        }
        editReportModel.recordLoginStatus(zBooleanValue);
        EditReportModel reportModel4 = videoPublishConfig.getReportModel();
        if (reportModel4 != null && (activityMobJson3 = reportModel4.getActivityMobJson()) != null) {
            string = StringsKt__StringsKt.trim((CharSequence) activityMobJson3).toString();
        } else {
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            String activityMobJson4 = editReportModel.getActivityMobJson();
            if (activityMobJson4 != null) {
                string2 = StringsKt__StringsKt.trim((CharSequence) activityMobJson4).toString();
            } else {
                string2 = null;
            }
            if (TextUtils.isEmpty(string2)) {
                EditReportModel reportModel5 = videoPublishConfig.getReportModel();
                if (reportModel5 != null) {
                    activityMobJson2 = reportModel5.getActivityMobJson();
                } else {
                    activityMobJson2 = null;
                }
                editReportModel.setActivityMobJson(activityMobJson2);
            } else {
                try {
                    String activityMobJson5 = editReportModel.getActivityMobJson();
                    if (activityMobJson5 != null) {
                        string3 = StringsKt__StringsKt.trim((CharSequence) activityMobJson5).toString();
                    } else {
                        string3 = null;
                    }
                    JSONObject jSONObject = new JSONObject(string3);
                    EditReportModel reportModel6 = videoPublishConfig.getReportModel();
                    if (reportModel6 != null && (activityMobJson = reportModel6.getActivityMobJson()) != null) {
                        string4 = StringsKt__StringsKt.trim((CharSequence) activityMobJson).toString();
                    } else {
                        string4 = null;
                    }
                    JSONObject jSONObject2 = new JSONObject(string4);
                    Iterator<String> itKeys = jSONObject2.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.put(next, jSONObject2.optString(next));
                    }
                    editReportModel.setActivityMobJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.CreationDataExtKt", "fil1i", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        editReportModel.setCreativeRecommendmobModel(C2318591FiY.LIZIZ());
        creationData.setEditReportModel(editReportModel);
        EditContextModel editContextModel = new EditContextModel();
        editContextModel.setOrigin(0);
        editContextModel.setShootMode(-1);
        editContextModel.setRecordMode(0);
        editContextModel.setCreationId(videoPublishConfig.getCreationId());
        editContextModel.setActivityVideoType(-1);
        creationData.setEditContextModel(editContextModel);
        creationData.setFromDraft(false);
        C747830TFa.LIZ(0);
        EditPermissionModel editPermissionModel = creationData.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        AwemePermissionModifierTag awemePermissionModifierTag = AwemePermissionModifierTag.EDIT_AWEME_FILL_INFO_INIT_TO_REMOVE;
        String creationId = creationData.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        C0TDB.LJIIL(new C1FTD(awemePermissionModifierTag, creationId, null), editPermissionModel);
        creationData.getEditPermissionModel().setAllowRecommend(0);
        creationData.getEditPermissionModel().setCommentSetting(0);
        EditImportModel editImportModel = new EditImportModel();
        editImportModel.setMultiVideoUpload(false);
        editImportModel.setFastImport(true);
        editImportModel.setFastImportResolution(C02D8.LIZ());
        editImportModel.setClipSupportCut(false);
        editImportModel.setFromCut(false);
        editImportModel.setFromMultiCut(false);
        creationData.setEditImportModel(editImportModel);
        EditMusicModel musicModel = creationData.getEditorData().getAudioData().getMusicModel();
        musicModel.setUseMusicBeforeEdit(false);
        musicModel.setSelectedFrom(videoPublishConfig.getMusicOrigin());
        creationData.getEditGameModel().setBackToMiniGameAfterPublish(true);
        PublishModel publishModel = new PublishModel(null, 0.0f, null, null, null, false, null, 0.0f, 0.0f, null, new ArrayList(), null, null, false, false, 0, 0, null, null, new ArrayList(), new ArrayList(), false, null, null, null, null, new ArrayList(), null, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), false, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        publishModel.setFromShortCutPublish(videoPublishConfig.isShortCutPublish());
        publishModel.setText(videoPublishConfig.getPublishTitle());
        creationData.setPublishModel(publishModel);
        CommerceModel commerceModel = videoPublishConfig.getCommerceModel();
        if (commerceModel != null) {
            creationData.setCommerceModel(commerceModel);
        }
        List<AVChallenge> challenges = videoPublishConfig.getChallenges();
        if (challenges != null) {
            EditChallengeModel editChallengeModel = creationData.getEditChallengeModel();
            ArrayList arrayList = new ArrayList(creationData.getEditChallengeModel().getChallengeList());
            arrayList.addAll(challenges);
            editChallengeModel.setChallengeList(arrayList);
        }
        ShareContext shareContext2 = videoPublishConfig.getShareContext();
        if (shareContext2 != null && (hashTags = shareContext2.getHashTags()) != null) {
            Iterator<String> it = hashTags.iterator();
            while (it.hasNext()) {
                String next2 = it.next();
                EditChallengeModel editChallengeModel2 = creationData.getEditChallengeModel();
                List<AVChallenge> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) creationData.getEditChallengeModel().getChallengeList());
                AVChallenge aVChallenge = new AVChallenge();
                aVChallenge.challengeName = next2;
                mutableList.add(aVChallenge);
                editChallengeModel2.setChallengeList(mutableList);
            }
        }
        if (creationData.getEditChallengeModel().getChallengeCenter() == null) {
            creationData.getEditChallengeModel().setChallengeCenter(new ChallengeCenter(new ArrayList(), new HashMap()));
        }
        ChallengeCenter challengeCenter = creationData.getEditChallengeModel().getChallengeCenter();
        if (challengeCenter != null && (challengeList = creationData.getEditChallengeModel().getChallengeList()) != null) {
            for (AVChallenge aVChallenge2 : challengeList) {
                if (!challengeCenter.hasChallenge(aVChallenge2)) {
                    challengeCenter.offerChallenge(IChallengeCenter.Type.RECORD, IChallengeCenter.Status.SHOOT, aVChallenge2);
                }
            }
        }
        ShareContext shareContext3 = videoPublishConfig.getShareContext();
        if (shareContext3 != null) {
            DraftMonitorLog.LIZIZ("parseMicroAppCommerceData");
            CommerceModel commerceModelMicroAppModelConvert2CommerceData = C2268221DjV.LIZ().getCommerceService().microAppModelConvert2CommerceData(shareContext3.mMicroAppInfo);
            if (!TextUtils.isEmpty(shareContext3.mAnchorInfo)) {
                if (commerceModelMicroAppModelConvert2CommerceData == null) {
                    commerceModelMicroAppModelConvert2CommerceData = C2268221DjV.LIZ().getCommerceService().setCommerceDataSource(shareContext3.mAnchorInfo, 4);
                    if (commerceModelMicroAppModelConvert2CommerceData != null) {
                    }
                }
                creationData.setCommerceModel(commerceModelMicroAppModelConvert2CommerceData);
            } else if (commerceModelMicroAppModelConvert2CommerceData != null) {
                creationData.setCommerceModel(commerceModelMicroAppModelConvert2CommerceData);
            }
            MainBusinessContext mainBusinessContext = new MainBusinessContext();
            mainBusinessContext.setShareContext(shareContext3);
            creationData.setMainBusinessContext(mainBusinessContext);
        }
    }

    public static final void LIZ(InfiniProjectData infiniProjectData, String str, int i) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(infiniProjectData, "<this>");
        if (!((Boolean) ToolCheckAbnormalDraftFile.LIZ.getValue()).booleanValue()) {
            return;
        }
        C0GFS c0gfs = C0GFS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkDir=");
        sb.append(str);
        ToolsLogUtil.i(c0gfs, "deleteAbnormalFile", StringBuilderCache.release(sb));
        if (str == null || !StringsKt__StringsJVMKt.endsWith$default(str, "/infini_record/", false, 2, null) || !CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{15, 2, 8, 10, 11, 14}).contains(Integer.valueOf(i))) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = infiniProjectData.getPackData().iterator();
        boolean z = false;
        while (it.hasNext()) {
            for (InfiniClipOriginalData infiniClipOriginalData : ((InfiniPackData) it.next()).getOriginDataList()) {
                if (infiniClipOriginalData.getFrom() == InfiniResourceFrom.SHOOT && StringsKt__StringsJVMKt.startsWith$default(infiniClipOriginalData.getOriginAbsolutePath(), str, false, 2, null)) {
                    z = true;
                }
                String draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath();
                if (!arrayList.contains(draftDirFilePath)) {
                    arrayList.add(draftDirFilePath);
                }
                String originAbsolutePath = infiniClipOriginalData.getOriginAbsolutePath();
                if (!arrayList.contains(originAbsolutePath)) {
                    arrayList.add(originAbsolutePath);
                }
                String originResourcePath = infiniClipOriginalData.getOriginResourcePath();
                if (!arrayList.contains(originResourcePath)) {
                    arrayList.add(originResourcePath);
                }
            }
        }
        if (!z) {
            return;
        }
        C0GFS c0gfs2 = C0GFS.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fileList=");
        sb2.append(arrayList);
        ToolsLogUtil.i(c0gfs2, "deleteAbnormalFile", StringBuilderCache.release(sb2));
        File fileLIZ = C1898770zOy.LIZ(str, false);
        if (fileLIZ.exists() && (fileArrListFiles = fileLIZ.listFiles()) != null) {
            for (File file : fileArrListFiles) {
                if (file.exists() && !arrayList.contains(file.getAbsolutePath())) {
                    C0GFS c0gfs3 = C0GFS.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("delete file=");
                    sb3.append(file.getAbsolutePath());
                    ToolsLogUtil.i(c0gfs3, "deleteAbnormalFile", StringBuilderCache.release(sb3));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                } else {
                    C0GFS c0gfs4 = C0GFS.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("keep file=");
                    sb4.append(file.getAbsolutePath());
                    ToolsLogUtil.i(c0gfs4, "deleteAbnormalFile", StringBuilderCache.release(sb4));
                }
            }
        }
    }
}
