package X;

import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LeV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552240LeV extends AbstractCoroutineContextElement {
    public static final C552250LeW b = new CoroutineContext.Key<C552240LeV>() { // from class: X.0LeW
    };
    public final Function0<Unit> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C552240LeV(Function0<Unit> callback) {
        super(b);
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
    }
}
