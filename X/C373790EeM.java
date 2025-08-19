package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.internal.sync.UCDataMultiSyncTask;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0EeM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373790EeM extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ UCDataMultiSyncTask a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C373790EeM(CoroutineExceptionHandler.Key key, UCDataMultiSyncTask uCDataMultiSyncTask) {
        super(key);
        this.a = uCDataMultiSyncTask;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sync fail, ");
        sb.append(th.getMessage());
        RelationLog.LIZ("uc_sync_msg", StringBuilderCache.release(sb));
        this.a.LJI(String.valueOf(th.getMessage()), false);
    }
}
