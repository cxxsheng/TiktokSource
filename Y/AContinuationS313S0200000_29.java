package Y;

import X.C1385110m2U;
import X.C1385200m2d;
import X.C1396660mL7;
import X.InterfaceC2264641Ddj;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.detail.operators.ExtDetailChatOperatorImpl;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tag.datasource.TagPanelDataCenter;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import io.reactivex.ObservableEmitter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes24.dex */
public class AContinuationS313S0200000_29 implements Continuation {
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
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS313S0200000_29 aContinuationS313S0200000_29, Task task) {
        IMLog.i("delay refresh");
        ExtDetailChatOperatorImpl extDetailChatOperatorImpl = (ExtDetailChatOperatorImpl) aContinuationS313S0200000_29.l0;
        InterfaceC2264641Ddj interfaceC2264641Ddj = extDetailChatOperatorImpl.callback;
        if (interfaceC2264641Ddj != null) {
            interfaceC2264641Ddj.onRefreshResult(extDetailChatOperatorImpl.getData(), !((List) aContinuationS313S0200000_29.l1).isEmpty());
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object then$1(AContinuationS313S0200000_29 aContinuationS313S0200000_29, Task task) {
        if (!task.isCancelled() && !CreativeLoginDSLKt.LJIIIIZZ()) {
            if (task.isFaulted()) {
                ((ObservableEmitter) aContinuationS313S0200000_29.l0).onError(task.getError());
                return null;
            }
            List<User> list = ((C1385110m2U) task.getResult()).LIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (User user : list) {
                arrayList.add(new C1396660mL7(user.getAvatarThumb(), user.getFollowStatus(), user.getNickname(), user.getEnterpriseVerifyReason(), user.getSecUid(), 0, user.getUid()));
            }
            List listTake = CollectionsKt___CollectionsKt.take(arrayList, 20);
            TagPanelDataCenter tagPanelDataCenter = (TagPanelDataCenter) aContinuationS313S0200000_29.l1;
            listTake.size();
            tagPanelDataCenter.getClass();
            ((ObservableEmitter) aContinuationS313S0200000_29.l0).onNext(new C1385200m2d(listTake, ((C1385110m2U) task.getResult()).LIZIZ));
            return null;
        }
        ((ObservableEmitter) aContinuationS313S0200000_29.l0).onNext(new C1385200m2d(CollectionsKt__CollectionsKt.emptyList(), false));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AContinuationS313S0200000_29(Object obj, ExtDetailChatOperatorImpl extDetailChatOperatorImpl, List<Aweme> list) {
        this.$t = list;
        this.l0 = obj;
        this.l1 = extDetailChatOperatorImpl;
    }
}
