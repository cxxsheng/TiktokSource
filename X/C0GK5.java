package X;

import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0GK5, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GK5 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ InfiniAICreationNewComponent a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0GK5(CoroutineExceptionHandler.Key key, InfiniAICreationNewComponent infiniAICreationNewComponent) {
        super(key);
        this.a = infiniAICreationNewComponent;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendRequest exception ");
        sb.append(th.getMessage());
        log.d("aigc_sync", StringBuilderCache.release(sb));
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("scopeIo receive exception ");
        sb2.append(th.getMessage());
        C1G59.LJIILJJIL(aIGCSyncEffect, "aigc_sync", StringBuilderCache.release(sb2));
        InfiniAICreationNewComponent infiniAICreationNewComponent = this.a;
        MapModeKtxKt.runOnUiThread(infiniAICreationNewComponent, 0L, new ALambdaS840S0100000_9(infiniAICreationNewComponent, 367));
    }
}
