package X;

import com.bytedance.creationkit.domainservice.model.Asset;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0yml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875080yml extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ C1875090ymm a;
    public final /* synthetic */ Asset b;

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C1874860ymP.LIZIZ("recommend_scheduler ", Intrinsics.stringPlus("preload[] error, ", ExceptionsKt__ExceptionsKt.stackTraceToString(th)));
        Iterator it = ((CopyOnWriteArrayList) this.a.LIZIZ).iterator();
        while (it.hasNext()) {
            ((C1875110ymo) it.next()).LIZIZ(this.b, th);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1875080yml(CoroutineExceptionHandler.Key key, C1875090ymm c1875090ymm, Asset asset) {
        super(key);
        this.a = c1875090ymm;
        this.b = asset;
    }
}
