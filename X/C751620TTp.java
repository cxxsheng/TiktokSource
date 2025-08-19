package X;

import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.resize.StickerBitmapResizeHelperKt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.FileTrackNode;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.live.LiveModel;
import java.io.File;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0TTp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751620TTp {
    public final void LIZ() {
        FileUtils.LJIJ(C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(null));
    }

    public final void LIZIZ(AwemeDraft draft, String source) {
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(source, "source");
        String strLJJIII = draft.LJJIII();
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
        if (strLJJIII.length() == 0) {
            return;
        }
        FileTrackNode fileTrackNode = FileTrackNode.CLEAN;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete by draft, ");
        sb.append(source);
        C426860Ghl.LIZLLL(draft, fileTrackNode, "dir", StringBuilderCache.release(sb));
        DraftPathService draftPathServiceLIZ = DraftPathService.Companion.LIZ(draft);
        C2268221DjV.LIZ().LJJIIZ();
        String filePath = null;
        LIZJ(DraftServiceOld.LIZ.LJIILJJIL().LIZ(draft, null), "do_not_log");
        List<EditVideoSegment> listLJIIJJI = AwemeDraftExtension.LJIIJJI(draft);
        if (listLJIIJJI != null && (true ^ listLJIIJJI.isEmpty())) {
            for (EditVideoSegment editVideoSegment : listLJIIJJI) {
                LIZLLL(draftPathServiceLIZ, editVideoSegment.getVideoPath(), "segment.video");
                LIZLLL(draftPathServiceLIZ, editVideoSegment.getAudioPath(), "segment.audio");
            }
        }
        InfoStickerModel infoStickerModelLJJLIIIJ = draft.LJJLIIIJ();
        if (infoStickerModelLJJLIIIJ != null && !CollectionUtils.isEmpty(infoStickerModelLJJLIIIJ.stickers)) {
            for (StickerItemModel stickerItemModel : infoStickerModelLJJLIIIJ.stickers) {
                if (stickerItemModel.isPin) {
                    LIZLLL(draftPathServiceLIZ, stickerItemModel.pinAlgorithmFile, "pin");
                }
            }
        }
        LIZLLL(draftPathServiceLIZ, C0RUV.LIZ(draft.LJJIII()), "");
        C0RUV.LIZIZ(ShortVideoContext.LJLLL(draft.LLILII()));
        C715310Ruw.LJ("", new ALambdaS543S0200000_18(draft, draftPathServiceLIZ, 35));
        if (draft.LLJJI()) {
            LiveModel liveModelLJJLIIIJLLLLLLLZ = draft.LJJLIIIJLLLLLLLZ();
            if (liveModelLJJLIIIJLLLLLLLZ != null) {
                filePath = liveModelLJJLIIIJLLLLLLLZ.getFilePath();
            }
            LIZLLL(draftPathServiceLIZ, filePath, "live");
        }
        if (draft.LLJ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C1FEY.LIZJ);
            sb2.append("duet/");
            sb2.append(draft.LJJIII());
            LIZLLL(draftPathServiceLIZ, StringBuilderCache.release(sb2), "duet");
        }
        C420520GUd.LIZJ(draft.LJJIII());
        C2268221DjV.LIZ().LJLJL().LIZJ().LJIIIZ(draft);
        LIZLLL(draftPathServiceLIZ, StickerBitmapResizeHelperKt.LIZIZ, "");
        LIZLLL(draftPathServiceLIZ, StickerBitmapResizeHelperKt.LIZ, "");
        if (draft.LLJJIJIIJIL()) {
            LIZLLL(draftPathServiceLIZ, draft.LJJLJ(), "");
        }
        if (draft.LLIILZL() != null) {
            LIZLLL(draftPathServiceLIZ, draft.LLIILZL().getCoverPath(), "");
        }
        InterfaceC751640TTr businessGoodsService = C2268221DjV.LIZ().getBusinessGoodsService();
        String strLJJIJIIJI = draft.LJJIJIIJI();
        Intrinsics.checkNotNullExpressionValue(strLJJIJIIJI, "getDraftPrimaryKey(...)");
        businessGoodsService.getClass();
        C1027220cjF.LIZIZ().businessGoodsDraftInfoRemoveUserSetting(strLJJIJIIJI);
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
            String strLJJIJIIJI2 = draft.LJJIJIIJI();
            Intrinsics.checkNotNullExpressionValue(strLJJIJIIJI2, "getDraftPrimaryKey(...)");
            AICreationTaskInfo aICreationTaskInfoByDraftId = iAICreationQueueServiceAiCreationQueueService.getAICreationTaskInfoByDraftId(strLJJIJIIJI2);
            if (aICreationTaskInfoByDraftId != null) {
                iAICreationQueueServiceAiCreationQueueService.clearTaskInfo(CollectionsKt__CollectionsJVMKt.listOf(aICreationTaskInfoByDraftId.getTaskId()));
            }
        }
    }

    public final void LIZJ(VideoPublishEditModel model, String source) {
        List<EditVideoSegment> videoList;
        String audioPath;
        LiveModel liveModel;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(source, "source");
        String creationId = model.getEditContextModel().getCreationId();
        if (creationId != null && creationId.length() != 0) {
            String draftDir = null;
            if (!Intrinsics.areEqual(source, "do_not_log")) {
                FileTrackNode fileTrackNode = FileTrackNode.CLEAN;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delete by model, ");
                sb.append(source);
                sb.append(", creationId=");
                sb.append(model.getEditContextModel().getCreationId());
                C426860Ghl.LIZLLL(null, fileTrackNode, "dir", StringBuilderCache.release(sb));
            }
            String creationId2 = model.getEditContextModel().getCreationId();
            Intrinsics.checkNotNull(creationId2);
            DraftPathService draftPathServiceLIZIZ = DraftPathService.Companion.LIZIZ(model);
            LIZLLL(draftPathServiceLIZIZ, C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(model.getEditContextModel().getCreationId()), "new_draft");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C1FEY.LIZJ);
            sb2.append(new File(model.legacyWorkDir()).getName());
            LIZLLL(draftPathServiceLIZIZ, StringBuilderCache.release(sb2), "old_draft");
            if (model.getCurMultiEditVideoRecordData() != null && model.getEditImportModel().getFromCut()) {
                LIZLLL(draftPathServiceLIZIZ, model.legacyWorkDir(), "workdir");
            } else if (model.isFastImport()) {
                LIZLLL(draftPathServiceLIZIZ, model.legacyWorkDir(), "workdir");
                EditPreviewInfo previewInfo = model.getPreviewInfo();
                if (previewInfo != null) {
                    draftDir = previewInfo.getDraftDir();
                }
                LIZLLL(draftPathServiceLIZIZ, draftDir, "");
            } else if (model.isImageEditMode()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(VideoPublishEditModel.getImageEditRootDir());
                sb3.append("synthetic_pic");
                LIZLLL(draftPathServiceLIZIZ, StringBuilderCache.release(sb3), "image_edit_synthetic_dir");
            } else {
                EditPreviewInfo previewInfo2 = model.getPreviewInfo();
                if (previewInfo2 != null && (videoList = previewInfo2.getVideoList()) != null) {
                    for (EditVideoSegment editVideoSegment : videoList) {
                        if (!StringsKt__StringsKt.contains$default((CharSequence) editVideoSegment.getVideoPath(), (CharSequence) "files/tmp", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) editVideoSegment.getVideoPath(), (CharSequence) creationId2, false, 2, (Object) null)) {
                            LIZLLL(draftPathServiceLIZIZ, editVideoSegment.getVideoPath(), "preview");
                        }
                        String audioPath2 = editVideoSegment.getAudioPath();
                        if (audioPath2 != null && !StringsKt__StringsKt.contains$default((CharSequence) audioPath2, (CharSequence) "files/tmp", false, 2, (Object) null) && (audioPath = editVideoSegment.getAudioPath()) != null && StringsKt__StringsKt.contains$default((CharSequence) audioPath, (CharSequence) creationId2, false, 2, (Object) null)) {
                            LIZLLL(draftPathServiceLIZIZ, editVideoSegment.getAudioPath(), "preview");
                        }
                    }
                }
                LIZLLL(draftPathServiceLIZIZ, model.legacyWorkDir(), "workdir");
            }
            if (model.publishFromLive() && (liveModel = model.livePublishModel) != null) {
                LIZLLL(draftPathServiceLIZIZ, liveModel.getFilePath(), "live");
            }
            EditPreviewInfo previewInfo3 = model.getPreviewInfo();
            if (previewInfo3 != null) {
                String[] reverseVideoArray = previewInfo3.getReverseVideoArray();
                if (reverseVideoArray != null) {
                    for (String str : reverseVideoArray) {
                        LIZLLL(draftPathServiceLIZIZ, str, "reverseVideoArray");
                    }
                }
                String[] reverseAudioArray = previewInfo3.getReverseAudioArray();
                if (reverseAudioArray != null) {
                    for (String str2 : reverseAudioArray) {
                        FileUtils.LJIJI(str2);
                        LIZLLL(draftPathServiceLIZIZ, str2, "reverseAudioArray");
                    }
                }
                String[] tempVideoArray = previewInfo3.getTempVideoArray();
                if (tempVideoArray != null) {
                    for (String str3 : tempVideoArray) {
                        LIZLLL(draftPathServiceLIZIZ, str3, "tempVideoArray");
                    }
                }
            }
        }
    }

    public static void LIZLLL(DraftPathService draftPathService, String str, String str2) {
        if (str != null && !Intrinsics.areEqual(str, C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(null))) {
            File file = new File(str);
            if (!draftPathService.LJIIIIZZ(file)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[DeleteDraftTask] ");
                sb.append(str2);
                sb.append(" Cannot delete a user file: ");
                sb.append(file.getPath());
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[DeleteDraftTask] ");
            sb2.append(str2);
            sb2.append(" delete file: ");
            sb2.append(str);
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
            if (file.isDirectory()) {
                FileUtils.LJIIZILJ(file);
            } else {
                FileUtils.LJIJI(file.getAbsolutePath());
            }
        }
    }
}
