package X;

import com.google.common.base.Function;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.TaskDetailLiteStruct;

/* renamed from: X.0kaF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329160kaF implements Function<TaskDetailLiteStruct, Challenge> {
    @Override // com.google.common.base.Function
    public final /* bridge */ /* synthetic */ Challenge apply(TaskDetailLiteStruct taskDetailLiteStruct) {
        return LIZ(taskDetailLiteStruct);
    }

    public static Challenge LIZ(TaskDetailLiteStruct taskDetailLiteStruct) {
        if (taskDetailLiteStruct == null) {
            return null;
        }
        Challenge challenge = new Challenge();
        challenge.setChallengeName(taskDetailLiteStruct.getElasticLayerTitle());
        challenge.setCommerceChallengeTask(C1329140kaD.LIZ(taskDetailLiteStruct));
        challenge.setElasticLayerTitle(taskDetailLiteStruct.getElasticLayerTitle());
        challenge.setChallengeElasticLayers(taskDetailLiteStruct.getTaskElasticLayer());
        return challenge;
    }
}
