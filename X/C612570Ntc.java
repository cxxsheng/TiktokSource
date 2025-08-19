package X;

import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ntc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C612570Ntc {
    public final int LIZ = 1;
    public final Map<Class<?>, C612600Ntf<? extends Object>> LIZIZ = new LinkedHashMap();

    public final synchronized List LIZIZ(final Class clazz, final Function0 resourceGenerator) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(resourceGenerator, "resourceGenerator");
        arrayList = new ArrayList();
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation(...)");
        for (int i = 0; i < 6; i++) {
            Disposable disposableScheduleDirect = schedulerComputation.scheduleDirect(new Runnable() { // from class: X.0Ntd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ(clazz, resourceGenerator);
                }
            });
            Intrinsics.checkNotNullExpressionValue(disposableScheduleDirect, "scheduleDirect(...)");
            arrayList.add(disposableScheduleDirect);
        }
        return arrayList;
    }

    public final synchronized void LIZJ(View resource, Class clazz) {
        C612600Ntf c612600Ntf;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(resource, "resource");
        Object obj = ((LinkedHashMap) this.LIZIZ).get(clazz);
        if ((obj instanceof C612600Ntf) && (c612600Ntf = (C612600Ntf) obj) != null) {
            c612600Ntf.LIZIZ(resource);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized <T extends View> T LIZ(Class<T> clazz, Function0<? extends T> resourceGenerator) {
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(resourceGenerator, "resourceGenerator");
        if (this.LIZIZ.containsKey(clazz) && ((LinkedHashMap) this.LIZIZ).get(clazz) != null) {
            Object obj = ((LinkedHashMap) this.LIZIZ).get(clazz);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.ec.window.base.utils.window.WindowSimplePool<T of com.bytedance.android.ec.window.base.product.widget.WindowMultiplePools.borrow>");
            t2 = (T) ((C612600Ntf) obj).LIZ(resourceGenerator);
        } else {
            final int i = this.LIZ;
            C612600Ntf<T> c612600Ntf = new C612600Ntf<T>(i) { // from class: X.0Nte
            };
            this.LIZIZ.put(clazz, c612600Ntf);
            t2 = (T) c612600Ntf.LIZ(resourceGenerator);
        }
        return t2;
    }
}
