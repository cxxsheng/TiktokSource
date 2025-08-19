package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0FVa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395270FVa extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ PandaNetApi a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C395270FVa(CoroutineExceptionHandler.Key key, PandaNetApi pandaNetApi) {
        super(key);
        this.a = pandaNetApi;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        String strName = this.a.name();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callProfileApiV2 error, msg: ");
        sb.append(th.getMessage());
        PandaLog.LIZIZ(strName, StringBuilderCache.release(sb));
    }
}
