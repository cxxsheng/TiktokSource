package X;

import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.14LA, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14LA extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ HangoutFeedRequestParam a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14LA(CoroutineExceptionHandler.Key key, HangoutFeedRequestParam hangoutFeedRequestParam) {
        super(key);
        this.a = hangoutFeedRequestParam;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C14L9 c14l9LIZIZ = C14L6.LIZIZ();
        if (c14l9LIZIZ != null) {
            c14l9LIZIZ.LJFF(this.a);
        }
    }
}
