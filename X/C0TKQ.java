package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.effectmanager.common.utils.MD5Utils;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TKQ, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TKQ {
    public static final boolean LIZ(VideoPublishEditModel editModel) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        int i = editModel.uploadContinueResult;
        if (i == 1) {
            return true;
        }
        if (i != 2) {
            File file = new File(editModel.mParallelUploadOutputFile);
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UploadContinueFromBreakPoint, isRePublish: ");
            sb.append(editModel.isRetryPublish);
            sb.append(", afterSynthesis: ");
            sb.append(editModel.isCurrentPublishCompileFinish);
            sb.append(", videoExist: ");
            sb.append(file.exists());
            sb.append(", draft-md5: ");
            sb.append(editModel.synthesisFileHash);
            sb.append(", productmd5: ");
            sb.append(MD5Utils.getMD5String(editModel.mParallelUploadOutputFile));
            sb.append(" Switch: ");
            sb.append(C0TKR.LIZ());
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
            if (editModel.isRetryPublish && editModel.isCurrentPublishCompileFinish && Intrinsics.areEqual(editModel.synthesisFileHash, MD5Utils.getMD5String(editModel.mParallelUploadOutputFile)) && file.exists() && C0TKR.LIZ()) {
                editModel.uploadContinueResult = 1;
                return true;
            }
            editModel.uploadContinueResult = 2;
        }
        return false;
    }

    public static final boolean LIZIZ(CreationData creationData, InfiniPackData packData) {
        boolean zIsRetryPublish;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(packData, "packData");
        int uploadContinueResult = packData.getSyntheticData().getUploadContinueResult();
        if (uploadContinueResult == 1) {
            return true;
        }
        if (uploadContinueResult != 2) {
            File file = new File(packData.getSyntheticData().getParallelUploadOutputFile());
            if (ABManager.getInstance().getBooleanValue(true, "enable_upload_continue_from_breakpoint_infini", 31744, false)) {
                zIsRetryPublish = creationData.getPublishMobData().isRetryPublish();
            } else {
                zIsRetryPublish = creationData.getTodoData().isRetryPublish();
            }
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UploadContinueFromBreakPoint, isRePublish: ");
            sb.append(zIsRetryPublish);
            sb.append(", afterSynthesis: ");
            sb.append(creationData.getPublishModel().getPublishPhaseIsAfterSynthesis());
            sb.append(", videoExist: ");
            sb.append(file.exists());
            sb.append(", draft-md5: ");
            sb.append(creationData.getPublishModel().getSynthesisProductHash());
            sb.append(", productmd5: ");
            sb.append(MD5Utils.getMD5String(creationData.getEditorData().getPackData().get(0).getSyntheticData().getParallelUploadOutputFile()));
            sb.append(" Switch: ");
            sb.append(C0TKR.LIZ());
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
            if (zIsRetryPublish && creationData.getPublishModel().getPublishPhaseIsAfterSynthesis() && Intrinsics.areEqual(creationData.getPublishModel().getSynthesisProductHash(), MD5Utils.getMD5String(packData.getSyntheticData().getParallelUploadOutputFile())) && file.exists() && C0TKR.LIZ()) {
                packData.getSyntheticData().setUploadContinueResult(1);
                return true;
            }
            packData.getSyntheticData().setUploadContinueResult(2);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(X.C0TTS r4, java.lang.String r5) {
        /*
            java.lang.String r0 = "record"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "netId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.shortvideo.publish.PublishModel r0 = r4.LIZIZ
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r1 = r0.getEditModel()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel
            if (r0 == 0) goto L88
            com.ss.android.ugc.aweme.shortvideo.publish.PublishModel r0 = r4.LIZIZ
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r2 = r0.getEditModel()
            java.lang.String r1 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r1)
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r2 = (com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel) r2
            r0 = 0
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt.LIZJ(r2, r0)
            if (r0 != 0) goto Lab
            com.ss.android.ugc.aweme.shortvideo.publish.PublishModel r0 = r4.LIZIZ
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r0 = r0.getEditModel()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            java.lang.String r0 = r0.getDraftPrimaryKey()
        L35:
            com.ss.android.ugc.aweme.scheduler.PublishScheduler r3 = com.ss.android.ugc.aweme.scheduler.PublishScheduler.INSTANCE
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "setRecoverKey "
            r2.append(r1)
            r2.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r3.log(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L87
            X.0TMa r1 = X.C749650TMa.LIZ
            r1.getClass()
            X.C749650TMa.LJIIJ(r0)
            com.ss.android.ugc.aweme.PublishStartRecord r4 = new com.ss.android.ugc.aweme.PublishStartRecord
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r4.<init>(r5, r0)
            X.0TFw r0 = X.C748050TFw.LIZ
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0JWy r0 = r0.getAccountService()
            java.lang.String r3 = r0.getCurrentUserID()
            com.bytedance.keva.Keva r2 = X.C748050TFw.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "PUBLISH_START_RECORD-"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = X.C2325508x8.LIZJ(r4)
            r2.storeString(r1, r0)
        L87:
            return
        L88:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.shortvideo.infini.CreationData
            if (r0 == 0) goto Lab
            com.ss.android.ugc.aweme.shortvideo.publish.PublishModel r0 = r4.LIZIZ
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r1 = r0.getEditModel()
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.CreationData"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = r1.getDraftPrimaryKey()
            if (r0 != 0) goto L35
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r1.getEditContextModel()
            java.lang.String r0 = r0.getCreationId()
            goto L35
        Lab:
            r0 = 0
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TKQ.LIZJ(X.0TTS, java.lang.String):void");
    }
}
