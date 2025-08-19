package Y;

import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes18.dex */
public class AContinuationS1S0100200_24 implements Continuation {
    public final int $t;
    public long j1;
    public long j2;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS1S0100200_24 aContinuationS1S0100200_24, Task task) throws JSONException {
        if (task.isFaulted()) {
            CommentFetchModel commentFetchModel = (CommentFetchModel) aContinuationS1S0100200_24.l0;
            long j = aContinuationS1S0100200_24.j1;
            commentFetchModel.getClass();
            CommentFetchModel.LJJIJIIJIL(j);
            CommentFetchModel commentFetchModel2 = (CommentFetchModel) aContinuationS1S0100200_24.l0;
            Exception error = task.getError();
            Intrinsics.checkNotNullExpressionValue(error, "getError(...)");
            commentFetchModel2.LJJI(error);
            return task;
        }
        ((CommentFetchModel) aContinuationS1S0100200_24.l0).LJJII(task, Long.valueOf(aContinuationS1S0100200_24.j2), Long.valueOf(aContinuationS1S0100200_24.j1));
        return task;
    }

    public static final Object then$1(AContinuationS1S0100200_24 aContinuationS1S0100200_24, Task task) throws Exception {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!task.isFaulted()) {
            CommentFetchModel commentFetchModel = (CommentFetchModel) aContinuationS1S0100200_24.l0;
            CommentItemList commentItemList = (CommentItemList) task.getResult();
            commentFetchModel.LJJIIZI(commentItemList, aContinuationS1S0100200_24.j2, aContinuationS1S0100200_24.j1);
            return commentItemList;
        }
        CommentFetchModel commentFetchModel2 = (CommentFetchModel) aContinuationS1S0100200_24.l0;
        long j = aContinuationS1S0100200_24.j1;
        commentFetchModel2.getClass();
        CommentFetchModel.LJJIJIIJIL(j);
        throw task.getError();
    }

    public AContinuationS1S0100200_24(CommentFetchModel commentFetchModel, long j, long j2, int i) {
        this.$t = i;
        this.l0 = commentFetchModel;
        this.j1 = j;
        this.j2 = j2;
    }
}
