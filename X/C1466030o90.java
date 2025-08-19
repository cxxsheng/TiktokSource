package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o90, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466030o90 implements InterfaceC1466190o9G {
    public final Map<Class<? extends InterfaceC1390105Pk>, AbstractC1466160o9D<? extends InterfaceC1390105Pk>> LIZ = new LinkedHashMap();
    public final Map<Class<? extends InterfaceC1390105Pk>, List<InterfaceC1466170o9E<? extends InterfaceC1390105Pk>>> LIZIZ = new LinkedHashMap();
    public final List<InterfaceC1466240o9L> LIZJ = new ArrayList();
    public final PublishSubject<InterfaceC1390105Pk> LIZLLL;

    public C1466030o90() {
        PublishSubject<InterfaceC1390105Pk> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZLLL = publishSubjectCreate;
        Intrinsics.checkNotNullExpressionValue(PublishSubject.create(), "create(...)");
    }

    public final void LJ() {
        Iterator it = ((LinkedHashMap) this.LIZIZ).entrySet().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((Iterable) ((Map.Entry) it.next()).getValue()).iterator();
            while (it2.hasNext()) {
                ((InterfaceC1466170o9E) it2.next()).release();
            }
        }
        ((LinkedHashMap) this.LIZIZ).clear();
    }

    public final synchronized void LIZIZ(InterfaceC1466240o9L messageInterceptor) {
        Intrinsics.checkNotNullParameter(messageInterceptor, "messageInterceptor");
        ((ArrayList) this.LIZJ).add(messageInterceptor);
    }

    public final <T extends InterfaceC1390105Pk> Observable<T> LJI(Class<T> messageType) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        if (!this.LIZIZ.containsKey(messageType)) {
            return null;
        }
        return this.LIZLLL.ofType(messageType).observeOn(AndroidSchedulers.mainThread());
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        r2.LIZLLL.onNext(r3);
     */
    @Override // X.InterfaceC1466190o9G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T extends X.InterfaceC1390105Pk> void LIZ(T r3) {
        /*
            r2 = this;
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            monitor-enter(r2)
            java.util.List<X.0o9L> r0 = r2.LIZJ     // Catch: java.lang.Throwable -> L28
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L28
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L28
        Le:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L28
            if (r0 == 0) goto L21
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L28
            X.0o9L r0 = (X.InterfaceC1466240o9L) r0     // Catch: java.lang.Throwable -> L28
            boolean r0 = r0.LIZ(r3)     // Catch: java.lang.Throwable -> L28
            if (r0 == 0) goto Le
            goto L26
        L21:
            io.reactivex.subjects.PublishSubject<X.05Pk> r0 = r2.LIZLLL     // Catch: java.lang.Throwable -> L28
            r0.onNext(r3)     // Catch: java.lang.Throwable -> L28
        L26:
            monitor-exit(r2)
            return
        L28:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1466030o90.LIZ(X.05Pk):void");
    }

    public final <T extends InterfaceC1390105Pk> Observable<C1466150o9C> LJFF(T message) {
        Observable<C1466150o9C> observableLIZ;
        Intrinsics.checkNotNullParameter(message, "message");
        AbstractC1466160o9D abstractC1466160o9D = (AbstractC1466160o9D) ((LinkedHashMap) this.LIZ).get(message.getClass());
        if (abstractC1466160o9D == null || (observableLIZ = abstractC1466160o9D.LIZ(message)) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can't send message type: ");
            sb.append(message.getClass());
            Observable<C1466150o9C> observableError = Observable.error(new Throwable(StringBuilderCache.release(sb)));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        return observableLIZ;
    }

    public final synchronized void LIZLLL(Class messageType, AbstractC1466160o9D messageSender) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        Intrinsics.checkNotNullParameter(messageSender, "messageSender");
        this.LIZ.put(messageType, messageSender);
    }

    public final synchronized void LIZJ(Class messageType, InterfaceC1466170o9E messageReceiver) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        Intrinsics.checkNotNullParameter(messageReceiver, "messageReceiver");
        if (((LinkedHashMap) this.LIZIZ).get(messageType) == null) {
            this.LIZIZ.put(messageType, new ArrayList());
        }
        List list = (List) ((LinkedHashMap) this.LIZIZ).get(messageType);
        if (list != null) {
            list.add(messageReceiver);
        }
        messageReceiver.LIZ(this);
    }
}
