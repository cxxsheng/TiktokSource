package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Arrays;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0ijT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1258000ijT<T> implements ReadWriteProperty<Object, T> {
    public T a;
    public volatile boolean b;

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final T getValue(Object thisRef, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        if (!this.b && this.a == null) {
            synchronized (this) {
                if (!this.b && this.a == null) {
                    T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool(new ThreadFactory() { // from class: X.0Gye
                        public final AtomicInteger a = new AtomicInteger(0);

                        @Override // java.util.concurrent.ThreadFactory
                        public final Thread newThread(Runnable runnable) {
                            TransmitThread transmitThread = new TransmitThread(runnable);
                            String str = String.format("pop_view_thread_%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.a.getAndIncrement())}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            ThreadMethodProxy.setName(transmitThread, str);
                            return transmitThread;
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(t2, "newCachedThreadPool(...)");
                    this.a = t2;
                    this.b = true;
                    T t3 = this.a;
                    Intrinsics.checkNotNull(t3);
                    return t3;
                }
                T t4 = this.a;
                Intrinsics.checkNotNull(t4);
                return t4;
            }
        }
        T t5 = this.a;
        Intrinsics.checkNotNull(t5);
        return t5;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object thisRef, KProperty<?> property, T t2) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        synchronized (this) {
            this.a = t2;
            this.b = true;
        }
    }
}
