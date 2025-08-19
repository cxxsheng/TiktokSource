package X;

import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.delete.TeenDetailFeedMineWorkDeleteFragmentVM;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0LS8, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LS8 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ TeenDetailFeedMineWorkDeleteFragmentVM a;
    public final /* synthetic */ String b;

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        this.a.Zk1(this.b, th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0LS8(CoroutineExceptionHandler.Key key, TeenDetailFeedMineWorkDeleteFragmentVM teenDetailFeedMineWorkDeleteFragmentVM, String str) {
        super(key);
        this.a = teenDetailFeedMineWorkDeleteFragmentVM;
        this.b = str;
    }
}
