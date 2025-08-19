package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0FWe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395570FWe extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C395570FWe(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        if (!(th instanceof CancellationException)) {
            EnsureManager.ensureNotReachHere(th, "consecutiveChatFakeScope error");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("crash at:");
            sb.append(th.getMessage());
            sb.append("--");
            sb.append(Log.getStackTraceString(th));
            String info = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(info, "info");
            IMModuleTag iMModuleTag = IMModuleTag.CONSECUTIVE_CHAT;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Streak_Fake ");
            sb2.append(info);
            C1749990vX0.LIZ(iMModuleTag, StringBuilderCache.release(sb2), null, null, 28);
        }
    }
}
