package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl;
import com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl$loadExceptionHandler$1$1;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* renamed from: X.0GqR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432240GqR extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ GeneralPostServiceImpl a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C432240GqR(CoroutineExceptionHandler.Key key, GeneralPostServiceImpl generalPostServiceImpl) {
        super(key);
        this.a = generalPostServiceImpl;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load failed, error=");
        sb.append(th.getMessage());
        C0LCI.LIZ(StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new GeneralPostServiceImpl$loadExceptionHandler$1$1(th, this.a, null), 3, null);
    }
}
