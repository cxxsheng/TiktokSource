package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.privacy.model.PrivacyConstants;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.PublishImageModel;
import com.ss.android.ugc.aweme.shortvideo.model.VideoCreation;
import com.ss.android.ugc.aweme.shortvideo.publisher.imagegroup.PublishImageBean;
import com.ss.android.ugc.aweme.wavepublish.infini.utils.MaterialUploadEmptyCheck;
import com.ss.bduploader.BDVideoInfo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0TGC, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TGC {
    public static final VideoCreation LJ(BDVideoInfo info) {
        int i;
        Intrinsics.checkNotNullParameter(info, "info");
        int i2 = 0;
        try {
            JSONObject jSONObject = new JSONObject(info.mVideoMediaInfo);
            i = JSONObjectProtectorUtils.getInt(jSONObject, "Width");
            try {
                i2 = JSONObjectProtectorUtils.getInt(jSONObject, "Height");
            } catch (JSONException e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.vid152", "con1vicre", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                VideoCreation videoCreation = new VideoCreation();
                videoCreation.LJJZZIII(info.mVideoId);
                videoCreation.LJJZZI(info.mCoverUri);
                videoCreation.LJLIL(i);
                videoCreation.LJLIIL(i2);
                return videoCreation;
            }
        } catch (JSONException e2) {
            e = e2;
            i = 0;
        }
        VideoCreation videoCreation2 = new VideoCreation();
        videoCreation2.LJJZZIII(info.mVideoId);
        videoCreation2.LJJZZI(info.mCoverUri);
        videoCreation2.LJLIL(i);
        videoCreation2.LJLIIL(i2);
        return videoCreation2;
    }

    public static final List<PublishImageBean> LJFF(VideoCreation videoCreation) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(videoCreation, "<this>");
        List<PublishImageModel> imageGroupModel = videoCreation.imageGroupModel;
        Intrinsics.checkNotNullExpressionValue(imageGroupModel, "imageGroupModel");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageGroupModel, 10));
        for (PublishImageModel publishImageModel : imageGroupModel) {
            MaterialUploadEmptyCheck.LIZ("ResolvePublishImageBean", publishImageModel.getUri());
            String uri = publishImageModel.getUri();
            Intrinsics.checkNotNull(uri);
            int height = publishImageModel.getHeight();
            int width = publishImageModel.getWidth();
            String videoId = publishImageModel.getVideoId();
            boolean readText = publishImageModel.getReadText();
            String imageStickerId = publishImageModel.getImageStickerId();
            String imageTemplateId = publishImageModel.getImageTemplateId();
            String templateType = publishImageModel.getTemplateType();
            if (templateType != null) {
                numValueOf = Integer.valueOf(Integer.parseInt(templateType));
            } else {
                numValueOf = null;
            }
            arrayList.add(new PublishImageBean(uri, height, width, videoId, readText, imageStickerId, imageTemplateId, numValueOf, publishImageModel.getClipType(), publishImageModel.getLivePhotoType(), publishImageModel.isNewTextMode()));
        }
        return arrayList;
    }

    public static final void LIZ(VideoCreation result, LinkedHashMap<String, String> fieldMap) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(result.LJJZ());
        fieldMap.put("video_width", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(result.LJJLL());
        fieldMap.put("video_height", StringBuilderCache.release(sb2));
        String strLJJLJ = result.LJJLJ();
        if (strLJJLJ != null) {
            fieldMap.put("video_cover_uri", strLJJLJ);
        }
        String strLJJLIIJ = result.LJJLIIJ();
        if (strLJJLIIJ != null && strLJJLIIJ.length() != 0) {
            fieldMap.put("cover_text_uri", result.LJJLIIJ());
        }
        String strLJJLIIIJLLLLLLLZ = result.LJJLIIIJLLLLLLLZ();
        if (strLJJLIIIJLLLLLLLZ != null && strLJJLIIIJLLLLLLLZ.length() != 0) {
            fieldMap.put("cover_optimized_uri", result.LJJLIIIJLLLLLLLZ());
        }
        String strLJJLIIIJLJLI = result.LJJLIIIJLJLI();
        if (strLJJLIIIJLJLI != null && strLJJLIIIJLJLI.length() != 0) {
            fieldMap.put("blur_cover_uri", result.LJJLIIIJLJLI());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r8, java.util.LinkedHashMap<java.lang.String, java.lang.String> r9) {
        /*
            java.lang.String r0 = "args"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "fieldmap"
            r3 = r9
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.ss.ugc.aweme.creative.PublishModel r0 = r8.getPublishModel()
            boolean r0 = r0.isFromShortCutPublish()
            if (r0 == 0) goto L81
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            com.ss.ugc.aweme.creative.QuickStoryModel r0 = r8.getQuickStoryModel()
            java.lang.Boolean r0 = r0.is24Story()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L81
            com.ss.android.ugc.aweme.setting.performance.FriendsDailyStoryPermissionChange r0 = com.ss.android.ugc.aweme.setting.performance.FriendsDailyStoryPermissionChange.INSTANCE
            boolean r0 = r0.isOpen()
            if (r0 == 0) goto L81
            com.ss.ugc.aweme.creative.QuickStoryModel r0 = r8.getQuickStoryModel()
            java.lang.Integer r0 = r0.isPermissionRefactor()
            if (r0 == 0) goto L81
            int r0 = r0.intValue()
            r6 = 1
            if (r0 != r6) goto L81
        L3e:
            X.0T5n r2 = new X.0T5n
            if (r6 == 0) goto L7e
            com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene r1 = com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene.APPEND_STORY_CREATE_AWEME_PARAM
        L44:
            X.0T5o r0 = X.C0TDB.LJIILIIL(r8)
            java.lang.String r0 = r0.LIZ
            r2.<init>(r1, r0)
            X.0TJi r1 = X.C748950TJi.LIZIZ
            com.ss.ugc.aweme.creative.QuickStoryModel r4 = r8.getQuickStoryModel()
            java.lang.String r0 = "getQuickStoryModel(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel r5 = r8.getEditPermissionModel()
            java.lang.String r0 = "getEditPermissionModel(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r8.getEditReportModel()
            java.lang.String r7 = r0.getShootWay()
            r1.LJIILLIIL(r2, r3, r4, r5, r6, r7)
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel r0 = r8.getEditPermissionModel()
            int r0 = r0.getAllowRecommend()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "video_hide_search"
            r3.put(r0, r1)
            return
        L7e:
            com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene r1 = com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene.APPEND_NORMAL_CREATE_AWEME_PARAM
            goto L44
        L81:
            r6 = 0
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TGC.LIZJ(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext, java.util.LinkedHashMap):void");
    }

    public static final void LIZLLL(BaseShortVideoContext args, LinkedHashMap<String, String> fieldmap) {
        int iIntValue;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        args.getEditReportModel().setHasReportXGPermission(true);
        Integer xgPrivateType = args.getEditPermissionModel().getXgPrivateType();
        if (xgPrivateType != null) {
            iIntValue = xgPrivateType.intValue();
        } else {
            iIntValue = 0;
        }
        int i = 140;
        if (args.isPublishDyStar()) {
            iIntValue = 140;
        }
        if (!PrivacyConstants.INSTANCE.getSXgPermissionRequestReflectMap().containsKey(Integer.valueOf(iIntValue))) {
            if (args.getEditPermissionModel().getPrivateType() == 0 && !AccountProxyService.userService().getCurUser().isSecret()) {
                i = 102;
            }
            iIntValue = i;
        }
        args.getEditPermissionModel().setXgPrivateType(Integer.valueOf(iIntValue));
        if (ABManager.getInstance().getIntValue(true, "publish_video_sync_xigua_step_2", 31744, 2) != 2) {
            fieldmap.put("xg_last_status", String.valueOf(iIntValue));
        }
        C0TIK currentUser = C2268221DjV.LIZ().getAccountService().getCurrentUser();
        String str = "";
        if (currentUser == null || (string = Long.valueOf(currentUser.LJIIIZ()).toString()) == null) {
            string = "";
        }
        fieldmap.put("xg_user_id", string);
        C0TIK currentUser2 = C2268221DjV.LIZ().getAccountService().getCurrentUser();
        if (currentUser2 != null && (string2 = Integer.valueOf(currentUser2.LIZIZ()).toString()) != null) {
            str = string2;
        }
        fieldmap.put("dx_upgraded", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00b0 A[EDGE_INSN: B:109:0x00b0->B:46:0x00b0 BREAK  A[LOOP:2: B:50:0x00ba->B:111:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fc A[EDGE_INSN: B:66:0x00fc->B:33:0x0085 BREAK  A[LOOP:3: B:62:0x00ea->B:114:?]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(X.InterfaceC744940T3x r5, com.ss.android.ugc.aweme.shortvideo.model.VideoCreation r6, java.util.LinkedHashMap r7) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TGC.LIZIZ(X.0T3x, com.ss.android.ugc.aweme.shortvideo.model.VideoCreation, java.util.LinkedHashMap):void");
    }
}
