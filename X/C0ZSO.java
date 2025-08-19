package X;

import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZSO, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZSO {
    public static final <T> void LIZ(Collection<T> collection, T t2, Function0<Boolean> predicate) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if (predicate.invoke().booleanValue()) {
            collection.add(t2);
        }
    }

    public static final void LIZIZ(IMessageManager iMessageManager, Collection<String> methods, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(iMessageManager, "<this>");
        Intrinsics.checkNotNullParameter(methods, "methods");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator<T> it = methods.iterator();
        while (it.hasNext()) {
            iMessageManager.addMessageListener((String) it.next(), listener);
        }
    }
}
