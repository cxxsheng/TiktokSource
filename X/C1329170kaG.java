package X;

import com.google.common.base.Function;
import com.ss.android.ugc.aweme.discover.model.NationalTask;
import com.ss.android.ugc.aweme.discover.model.TaskDetailLiteStruct;

/* renamed from: X.0kaG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329170kaG implements Function<TaskDetailLiteStruct, NationalTask> {
    public static final /* synthetic */ int a = 0;

    @Override // com.google.common.base.Function
    public final /* bridge */ /* synthetic */ NationalTask apply(TaskDetailLiteStruct taskDetailLiteStruct) {
        return LIZ(taskDetailLiteStruct);
    }

    public static NationalTask LIZ(TaskDetailLiteStruct taskDetailLiteStruct) {
        if (taskDetailLiteStruct == null) {
            return null;
        }
        NationalTask nationalTask = new NationalTask();
        nationalTask.setId(taskDetailLiteStruct.getId());
        nationalTask.setStickerIds(taskDetailLiteStruct.getStickerIds());
        nationalTask.setMvIds(taskDetailLiteStruct.getMvIds());
        nationalTask.setMusicIds(taskDetailLiteStruct.getMusicIds());
        nationalTask.setChallengeNames(taskDetailLiteStruct.getChallengeNames());
        nationalTask.setConnectMusic(taskDetailLiteStruct.getConnectMusic());
        nationalTask.setAnchor(taskDetailLiteStruct.getAnchor());
        nationalTask.setMentionedUsers(taskDetailLiteStruct.getMentionedUsers());
        nationalTask.setOptionalMaterials(taskDetailLiteStruct.getOptionalMaterials());
        nationalTask.setDuetAwemes(taskDetailLiteStruct.getDuetAwemes());
        nationalTask.setMissionId(taskDetailLiteStruct.getId());
        nationalTask.setMissionName(taskDetailLiteStruct.getMissionName());
        nationalTask.setMissionType(taskDetailLiteStruct.getMissionType());
        nationalTask.setAnchor(taskDetailLiteStruct.getAnchor());
        nationalTask.setStickerText(taskDetailLiteStruct.getStickerText());
        nationalTask.setDynamicActivityInfo(taskDetailLiteStruct.getDynamicActivityInfo());
        nationalTask.setFlashId(taskDetailLiteStruct.getFlashId());
        return nationalTask;
    }
}
