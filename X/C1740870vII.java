package X;

import androidx.lifecycle.MutableLiveData;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.model.XEmojiRawData;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourcesListAggregationResponse;
import com.ss.android.ugc.aweme.emoji.xemoji.model.XEmojiResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.concurrent.Callable;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vII, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740870vII extends AbstractC1740950vIQ {
    public Function1<? super XEmojiRawData, Unit> LIZJ;

    @Override // X.AbstractC1740950vIQ
    public final String LIZIZ() {
        return "XMOJI";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1740870vII(EmojiChooseParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.AbstractC1740950vIQ
    public final void LJFF(C1742290vKa reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!Intrinsics.areEqual(reason, C1742270vKY.LIZ) && !Intrinsics.areEqual(reason, C1742290vKa.LIZ)) {
            throw new NoWhenBranchMatchedException();
        }
        Function1<? super XEmojiRawData, Unit> function1 = this.LIZJ;
        if (function1 != null) {
            ReentrantReadWriteLock reentrantReadWriteLock = C1741630vJW.LIZ;
            C1741630vJW.LIZIZ.removeObserver(new C509230JrK(function1));
        }
        this.LIZJ = null;
        ReentrantReadWriteLock reentrantReadWriteLock2 = C1741630vJW.LIZ;
        IMLog.i("EmoticonSourceManager", "清理自拍表情数据");
        C1741630vJW.LIZIZ.postValue(null);
        C1741630vJW.LIZIZ = new MutableLiveData<>();
    }

    @Override // X.AbstractC1740950vIQ
    public final void LJI(AbstractC1741360vJ5 fetchReason) {
        Intrinsics.checkNotNullParameter(fetchReason, "fetchReason");
        if (!Intrinsics.areEqual(fetchReason, C1741960vK3.LIZ) && !Intrinsics.areEqual(fetchReason, C1741990vK6.LIZ) && !Intrinsics.areEqual(fetchReason, C0LTS.LIZ)) {
            if (Intrinsics.areEqual(fetchReason, C1741940vK1.LIZ)) {
                ReentrantReadWriteLock reentrantReadWriteLock = C1741630vJW.LIZ;
                EmojiChooseParams params = this.LIZ;
                Intrinsics.checkNotNullParameter(params, "params");
                if (C1737630vD4.LIZ(params) && C1739920vGl.LIZ().LIZ.getBoolean("key_xemoji_need_req_from_net", false)) {
                    C1739920vGl.LIZ().LIZ.edit().putBoolean("key_xemoji_need_req_from_net", false).apply();
                    C1741630vJW.LIZLLL();
                    return;
                }
                return;
            }
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock2 = C1741630vJW.LIZ;
        EmojiChooseParams params2 = this.LIZ;
        Intrinsics.checkNotNullParameter(params2, "params");
        if (!C1737630vD4.LIZ(params2)) {
            return;
        }
        if (C1741630vJW.LIZIZ.getValue() == null) {
            Task.call(new Callable() { // from class: X.0vJ6
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return C1741630vJW.LIZJ();
                }
            }, Task.BACKGROUND_EXECUTOR).continueWith((Continuation) new Continuation() { // from class: X.0vIn
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    XEmojiRawData xEmojiRawData;
                    if (task != null && (xEmojiRawData = (XEmojiRawData) task.getResult()) != null) {
                        C1741630vJW.LIZ(xEmojiRawData);
                    }
                    if (C1741630vJW.LIZIZ()) {
                        C1741630vJW.LIZLLL();
                    }
                    return null;
                }
            }, Task.UI_THREAD_EXECUTOR);
        } else {
            if (!C1741630vJW.LIZIZ()) {
                return;
            }
            C1741630vJW.LIZLLL();
        }
    }

    @Override // X.AbstractC1740950vIQ
    public final Integer LJ(ResourcesListAggregationResponse resourcesListAggregationResponse, boolean z) {
        XEmojiResponse xemojiData;
        if (resourcesListAggregationResponse != null) {
            xemojiData = resourcesListAggregationResponse.getXemojiData();
        } else {
            xemojiData = null;
        }
        return Integer.valueOf(C1741630vJW.LJII(xemojiData, z));
    }
}
