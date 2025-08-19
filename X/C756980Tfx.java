package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.model.VideoBindMaterial;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.cut_ui.CutResultData;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creative.PublishModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tfx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756980Tfx {
    public static final /* synthetic */ int LIZ = 0;

    public static PublishModel LIZIZ(ShortVideoContext shortVideoContext) {
        List<String> challengeNames;
        String str;
        List<TaskMentionedUser> mentionedUsers;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        PublishModel publishModel = shortVideoContext.getPublishModel();
        Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
        C755540Tdd c755540Tdd = new C755540Tdd(publishModel);
        c755540Tdd.LJ(shortVideoContext.k4);
        c755540Tdd.LIZLLL(shortVideoContext.s);
        AVNationalTask aVNationalTask = C701690RXo.LJ().LIZLLL;
        List<TaskMentionedUser> mentionedUsers2 = null;
        if (aVNationalTask == null || (challengeNames = aVNationalTask.getChallengeNames()) == null) {
            VideoBindMaterial videoBindMaterial = C701690RXo.LJ().LJ;
            if (videoBindMaterial != null) {
                challengeNames = videoBindMaterial.getChallengeNames();
            } else {
                challengeNames = null;
            }
        }
        AVChallenge aVChallenge = C701580RXd.LIZ;
        if (aVChallenge != null) {
            str = aVChallenge.challengeName;
        } else {
            str = null;
        }
        c755540Tdd.LIZJ(str, challengeNames);
        AVNationalTask aVNationalTask2 = C701690RXo.LJ().LIZLLL;
        if (aVNationalTask2 != null && (mentionedUsers = aVNationalTask2.getMentionedUsers()) != null) {
            mentionedUsers2 = mentionedUsers;
        } else {
            VideoBindMaterial videoBindMaterial2 = C701690RXo.LJ().LJ;
            if (videoBindMaterial2 != null) {
                mentionedUsers2 = videoBindMaterial2.getMentionedUsers();
            }
        }
        c755540Tdd.LJFF(mentionedUsers2);
        return c755540Tdd.LIZ();
    }

    public static EditChallengeModel LIZ(ShortVideoContext shortVideoContext, List list) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        EditChallengeModel editChallengeModel = new EditChallengeModel();
        editChallengeModel.setChallengeCenter(shortVideoContext.P0);
        List<AVChallenge> listLIZ = C701500RWv.LIZ(shortVideoContext);
        if (list != null && !list.isEmpty()) {
            listLIZ.addAll(list);
        }
        editChallengeModel.setChallengeList(listLIZ);
        return editChallengeModel;
    }

    public static void LJFF(Intent intent, CutSameEditData cutSameEditData, long j) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(cutSameEditData, "cutSameEditData");
        int size = 0;
        if (!intent.getBooleanExtra("is_from_music_beat_anchor", false)) {
            return;
        }
        cutSameEditData.setMusicBeatTemplate(true);
        cutSameEditData.setMusicBeatTemplateSyncType(intent.getStringExtra("sync_type"));
        cutSameEditData.setMusicBeatTemplateSyncDuration(intent.getLongExtra("sync_duration", 0L));
        cutSameEditData.setMusicBeatTemplateMaterialCnt(intent.getIntExtra("sync_material_cnt", 0));
        List<EditVideoSegment> videoSegmentDataList = cutSameEditData.getVideoSegmentDataList();
        if (videoSegmentDataList != null) {
            size = videoSegmentDataList.size();
        }
        cutSameEditData.setMusicBeatTemplateMaterialUse(size);
        cutSameEditData.setMusicBeatTemplateDurationUse(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LJ(int r10, int r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C756980Tfx.LJ(int, int, java.lang.String):kotlin.Pair");
    }

    public static Intent LIZJ(Activity context, CutResultData compileData, NewMvItem newMvItem, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(compileData, "compileData");
        String str = compileData.a;
        if (!FileUtils.LIZJ(str)) {
            return null;
        }
        Workspace workspaceLIZ = C1FEZ.LIZ();
        FileHelper.LIZIZ(str, workspaceLIZ.sv().getAbsolutePath());
        C701970RYq c701970RYq = new C701970RYq(0, 0, 15);
        String path = workspaceLIZ.sv().getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        EditPreviewInfo editPreviewInfoLIZ = c701970RYq.LIZ(new EditVideoSegment(path, "", EditPageModelExtension.LJIIL(workspaceLIZ.sv().getPath())));
        Intent intent = new Intent();
        intent.putExtra("workspace", workspaceLIZ);
        Intrinsics.checkNotNull(editPreviewInfoLIZ, "null cannot be cast to non-null type android.os.Parcelable");
        intent.putExtra("extra_edit_preview_info", (Parcelable) editPreviewInfoLIZ);
        int[] iArr = new int[11];
        Intrinsics.checkNotNull(str);
        if (VEUtils.getVideoFileInfo(str, iArr) == 0) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            int i = iArr[0];
            int i2 = iArr[1];
            int i3 = iArr[6];
            int i4 = iArr[8];
            long j = iArr[3];
            arrayList.add(new ImportVideoInfo(i, i2, i3, i4, str, j, j, null, null, null, null, iArr[7], 1.0f, str, null, false));
            intent.putParcelableArrayListExtra("extra_import_video_info_list", arrayList);
        }
        LIZLLL(context, compileData, newMvItem, shortVideoContext, intent, null, null, null);
        intent.putExtra("extra_edit_start_activity_time", System.currentTimeMillis());
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f9 A[PHI: r2
      0x01f9: PHI (r2v3 java.lang.String) = (r2v7 java.lang.String), (r2v9 java.lang.String) binds: [B:84:0x01f7, B:81:0x01ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ff A[PHI: r2
      0x01ff: PHI (r2v5 java.lang.String) = (r2v3 java.lang.String), (r2v7 java.lang.String) binds: [B:86:0x01fd, B:84:0x01f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0224  */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(android.app.Activity r46, com.ss.android.ugc.cut_ui.CutResultData r47, com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem r48, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r49, android.content.Intent r50, java.util.List r51, com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r52, com.ss.ugc.aweme.creative.FlashMobExtraData r53) {
        /*
            Method dump skipped, instructions count: 844
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C756980Tfx.LIZLLL(android.app.Activity, com.ss.android.ugc.cut_ui.CutResultData, com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext, android.content.Intent, java.util.List, com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct, com.ss.ugc.aweme.creative.FlashMobExtraData):void");
    }
}
