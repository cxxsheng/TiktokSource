package X;

import com.google.common.base.Function;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import com.ss.android.ugc.aweme.discover.model.TaskDetailLiteStruct;

/* renamed from: X.0kaD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329140kaD implements Function<TaskDetailLiteStruct, CommerceChallengeTask> {
    @Override // com.google.common.base.Function
    public final /* bridge */ /* synthetic */ CommerceChallengeTask apply(TaskDetailLiteStruct taskDetailLiteStruct) {
        return LIZ(taskDetailLiteStruct);
    }

    public static CommerceChallengeTask LIZ(TaskDetailLiteStruct taskDetailLiteStruct) {
        boolean z;
        if (taskDetailLiteStruct == null) {
            return null;
        }
        CommerceChallengeTask commerceChallengeTask = new CommerceChallengeTask();
        commerceChallengeTask.setId(taskDetailLiteStruct.getId());
        commerceChallengeTask.setDesc(taskDetailLiteStruct.getDesc());
        commerceChallengeTask.setName(taskDetailLiteStruct.getName());
        commerceChallengeTask.setExampleAwemes(taskDetailLiteStruct.getExampleAwemes());
        if (taskDetailLiteStruct.getAnchor() == null) {
            z = true;
        } else {
            z = false;
        }
        commerceChallengeTask.setShouldAddAnchor(z);
        commerceChallengeTask.setAnchor(taskDetailLiteStruct.getAnchor());
        return commerceChallengeTask;
    }
}
