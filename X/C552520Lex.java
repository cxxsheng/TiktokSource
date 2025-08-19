package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Lex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552520Lex extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C552520Lex(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImStreakPetWidgetManager imPetWidgetCoroutineScope error ");
        sb.append(th.getMessage());
        C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
        C1748600vUl c1748600vUl = C1748600vUl.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ImStreakPetWidgetManager imPetWidgetCoroutineScope error ");
        sb2.append(th.getMessage());
        C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb2), null, 6);
    }
}
