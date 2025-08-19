package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0GEz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416580GEz extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ Function1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C416580GEz(CoroutineExceptionHandler.Key key, Function1 function1) {
        super(key);
        this.a = function1;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scopeIo receive exception ");
        sb.append(th.getMessage());
        C1G59.LJIILIIL(aigcCore, StringBuilderCache.release(sb));
        Function1 function1 = this.a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("uploadFileToTos receive exception ");
        sb2.append(th.getMessage());
        function1.invoke(StringBuilderCache.release(sb2));
    }
}
