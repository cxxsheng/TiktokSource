package X;

import com.bytedance.creationkit.domainservice.model.Asset;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0ymk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875070ymk extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ C1875090ymm a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Asset c;

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        ((ConcurrentHashMap) this.a.LIZJ).remove(this.b);
        ((ConcurrentHashMap) this.a.LIZLLL).remove(this.b);
        Iterator it = ((CopyOnWriteArrayList) this.a.LIZIZ).iterator();
        while (it.hasNext()) {
            ((C1875110ymo) it.next()).LIZIZ(this.c, th);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1875070ymk(CoroutineExceptionHandler.Key key, C1875090ymm c1875090ymm, String str, Asset asset) {
        super(key);
        this.a = c1875090ymm;
        this.b = str;
        this.c = asset;
    }
}
