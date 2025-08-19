package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.ml.train.ByteNNAITrainer;
import com.ss.android.ugc.aweme.services.external.plugin.IToolsByteNNAITrainer;
import com.ss.ugc.clientai.train.TrainResult;
import com.ss.ugc.clientai.train.TrainStatus;
import com.ss.ugc.clientai.train.TrainTaskInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13AA, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C13AA {
    public final TrainResult LIZ(TrainTaskInfo taskInfo) {
        TrainResult trainResultDoTrain;
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        long jUptimeMillis = SystemClock.uptimeMillis();
        IToolsByteNNAITrainer iToolsByteNNAITrainer = (IToolsByteNNAITrainer) ((ByteNNAITrainer) this).LIZ.getValue();
        if (iToolsByteNNAITrainer != null && (trainResultDoTrain = iToolsByteNNAITrainer.doTrain(taskInfo)) != null) {
            trainResultDoTrain.LIZ = new C2008407n5(SystemClock.uptimeMillis() - jUptimeMillis);
            return trainResultDoTrain;
        }
        return new TrainResult(TrainStatus.ErrorEngine, null, null, null);
    }
}
