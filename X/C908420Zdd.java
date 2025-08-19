package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0Zdd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C908420Zdd<T> extends LiveData<T> {
    public final List<C908420Zdd<T>.a<? super T>> a = new ArrayList();

    public final int LIZIZ() {
        try {
            return getVersion();
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            try {
                Method declaredMethod = LiveData.class.getDeclaredMethod("getVersion", new Class[0]);
                Intrinsics.checkNotNullExpressionValue(declaredMethod, "liveDataClass.getDeclaredMethod(\"getVersion\")");
                declaredMethod.setAccessible(true);
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, this, new Object[0]);
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                    return ((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            } catch (Throwable th2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                return -1;
            }
        }
    }

    /* renamed from: X.0Zdd$a */
    public final class a<T> implements Observer<T> {
        public final Observer<T> a;
        public final int b;
        public final /* synthetic */ C908420Zdd c;

        @Override // androidx.lifecycle.Observer
        public final void onChanged(T t2) {
            if (this.b <= this.c.LIZIZ()) {
                this.a.onChanged(t2);
            }
        }

        public a(C908420Zdd c908420Zdd, Observer<T> delegate, int i) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.c = c908420Zdd;
            this.a = delegate;
            this.b = i;
        }
    }

    public final Observer<? super T> LIZ(Observer<? super T> observer) {
        C908420Zdd<T>.a<? super T> next;
        Iterator<C908420Zdd<T>.a<? super T>> it = this.a.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.a, observer)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    @Override // androidx.lifecycle.LiveData
    public final void observeForever(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (LIZ(observer) != null) {
            return;
        }
        a aVar = new a(this, observer, LIZIZ() + 1);
        ((ArrayList) this.a).add(aVar);
        super.observeForever(aVar);
    }

    @Override // androidx.lifecycle.LiveData
    public final void removeObserver(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Observer<? super T> observerLIZ = LIZ(observer);
        if (observerLIZ != null) {
            List<C908420Zdd<T>.a<? super T>> list = this.a;
            if (list != null) {
                TypeIntrinsics.asMutableCollection(list).remove(observerLIZ);
                super.removeObserver(observerLIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final void observe(LifecycleOwner owner, Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (LIZ(observer) != null) {
            return;
        }
        a aVar = new a(this, observer, LIZIZ() + 1);
        ((ArrayList) this.a).add(aVar);
        super.observe(owner, aVar);
    }
}
