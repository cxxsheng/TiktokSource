package X;

import java.util.UUID;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15ZY, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15ZY extends AbstractCoroutineContextElement {
    public static final C20582315Za c = new CoroutineContext.Key<C15ZY>() { // from class: X.15Za
    };
    public final String a;
    public final String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15ZY(String conversationId) {
        super(c);
        String uniqueId = UUID.randomUUID().toString();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        this.a = conversationId;
        this.b = uniqueId;
    }
}
