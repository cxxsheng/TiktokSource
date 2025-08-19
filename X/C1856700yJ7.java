package X;

import java.util.UUID;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yJ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856700yJ7 extends AbstractCoroutineContextElement {
    public static final C1856710yJ8 b = new CoroutineContext.Key<C1856700yJ7>() { // from class: X.0yJ8
    };
    public final String a;

    public C1856700yJ7() {
        this(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1856700yJ7(String uniqueId) {
        super(b);
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        this.a = uniqueId;
    }

    public /* synthetic */ C1856700yJ7(int i) {
        this(UUID.randomUUID().toString());
    }
}
