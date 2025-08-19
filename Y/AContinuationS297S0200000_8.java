package Y;

import X.C1740710vI2;
import X.C1754310vdy;
import X.C1835810xlQ;
import android.app.Activity;
import androidx.lifecycle.LiveData;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.preload.Preloader;
import com.ss.android.ugc.aweme.im.sdk.group.utils.CreateGroupHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes54.dex */
public class AContinuationS297S0200000_8 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            default:
                return null;
        }
    }

    public static final Object then$2(AContinuationS297S0200000_8 aContinuationS297S0200000_8, Task task) {
        Activity activityLJ;
        CheckMsgInfo checkMsgInfo = (CheckMsgInfo) GsonUtil.LJ(CheckMsgInfo.class, ((C1835810xlQ) aContinuationS297S0200000_8.l0).LJ);
        if (checkMsgInfo != null) {
            Conversation conversation = (Conversation) aContinuationS297S0200000_8.l1;
            Integer statusCode = checkMsgInfo.getStatusCode();
            if ((statusCode == null || statusCode.intValue() != 0) && (activityLJ = C1740710vI2.LJ()) != null) {
                CreateGroupHelper createGroupHelper = C1754310vdy.LIZ;
                String conversationId = conversation.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                createGroupHelper.getClass();
                CreateGroupHelper.LJ(checkMsgInfo, activityLJ, conversationId);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$0(AContinuationS297S0200000_8 aContinuationS297S0200000_8, Task task) {
        if (task.isFaulted()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Preloader ");
            sb.append(((Preloader) aContinuationS297S0200000_8.l0).LIZIZ());
            sb.append(" ran into an Exception from ");
            sb.append(task.getError());
            AccountLog.LIZJ("AccountPreloader", StringBuilderCache.release(sb));
            if (((CancellableContinuation) aContinuationS297S0200000_8.l1).isActive() && !((CancellableContinuation) aContinuationS297S0200000_8.l1).isCancelled()) {
                CancellableContinuation cancellableContinuation = (CancellableContinuation) aContinuationS297S0200000_8.l1;
                Result.m1866constructorimpl(null);
                cancellableContinuation.resumeWith(null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    public static final Object then$1(AContinuationS297S0200000_8 aContinuationS297S0200000_8, Task task) {
        ?? arrayList;
        if (task.isCompleted()) {
            LiveData liveData = ((RelationMemberListViewModel) aContinuationS297S0200000_8.l0).i;
            boolean z = ((Ref.BooleanRef) aContinuationS297S0200000_8.l1).element;
            Object result = task.getResult();
            if (z) {
                Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                HashSet hashSet = new HashSet();
                arrayList = new ArrayList();
                for (Object obj : (Iterable) result) {
                    if (hashSet.add(((IMContact) obj).getUidS())) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = result;
            }
            liveData.postValue(arrayList);
        }
        return Unit.INSTANCE;
    }

    public AContinuationS297S0200000_8(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
