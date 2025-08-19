package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0FQB, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FQB extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ String a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0FQB(CoroutineExceptionHandler.Key key, String str) {
        super(key);
        this.a = str;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        if (!(th instanceof CancellationException)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a);
            sb.append(" error");
            EnsureManager.ensureNotReachHere(th, StringBuilderCache.release(sb));
            IMModuleTag iMModuleTag = IMModuleTag.ERROR;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("crash at:");
            sb2.append(th.getMessage());
            sb2.append("--");
            sb2.append(Log.getStackTraceString(th));
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb2));
            C559630LqQ.LJI(th, false, false, 14);
        }
    }
}
