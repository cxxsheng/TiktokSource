package X;

import defpackage.DuxComposeApiImplAndroid;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.ScalarSubscription;
import java.util.concurrent.Callable;
import org.reactivestreams.Publisher;

/* renamed from: X.0sSV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631880sSV {
    public static <T, R> boolean LIZ(Publisher<T> publisher, InterfaceC1631510sRu<? super R> interfaceC1631510sRu, Function<? super T, ? extends Publisher<? extends R>> function) throws Throwable {
        if (publisher instanceof Callable) {
            try {
                DuxComposeApiImplAndroid duxComposeApiImplAndroid = (Object) ((Callable) publisher).call();
                if (duxComposeApiImplAndroid == null) {
                    EmptySubscription.complete(interfaceC1631510sRu);
                    return true;
                }
                try {
                    Publisher<? extends R> publisherApply = function.apply(duxComposeApiImplAndroid);
                    ObjectHelper.requireNonNull(publisherApply, "The mapper returned a null Publisher");
                    Publisher<? extends R> publisher2 = publisherApply;
                    if (publisher2 instanceof Callable) {
                        try {
                            Object objCall = ((Callable) publisher2).call();
                            if (objCall == null) {
                                EmptySubscription.complete(interfaceC1631510sRu);
                                return true;
                            }
                            interfaceC1631510sRu.onSubscribe(new ScalarSubscription(interfaceC1631510sRu, objCall));
                            return true;
                        } catch (Throwable th) {
                            C19882812k3.LIZ(th);
                            EmptySubscription.error(th, interfaceC1631510sRu);
                            return true;
                        }
                    }
                    publisher2.subscribe(interfaceC1631510sRu);
                    return true;
                } catch (Throwable th2) {
                    C19882812k3.LIZ(th2);
                    EmptySubscription.error(th2, interfaceC1631510sRu);
                    return true;
                }
            } catch (Throwable th3) {
                C19882812k3.LIZ(th3);
                EmptySubscription.error(th3, interfaceC1631510sRu);
                return true;
            }
        }
        return false;
    }
}
