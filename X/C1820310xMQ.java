package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xMQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1820310xMQ {
    public static final C1820310xMQ LIZ = new C1820310xMQ();
    public static final MutableLiveData<List<Effect>> LIZIZ = new MutableLiveData<>();

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized Effect LIZ(String effectId) {
        Effect effect;
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        List<Effect> value = LIZIZ.getValue();
        effect = null;
        if (value != null) {
            Iterator<T> it = value.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((Effect) next).getEffect_id(), effectId)) {
                    effect = next;
                    break;
                }
            }
            effect = effect;
        }
        return effect;
    }

    public final synchronized void LIZIZ(final C843903Bi observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        final MutableLiveData<List<Effect>> mutableLiveData = LIZIZ;
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        C1820300xMP.LIZ.getClass();
        final C1824720xTX<LiveData<?>> c1824720xTX = C1820300xMP.LIZIZ;
        c1824720xTX.add(mutableLiveData);
        mutableLiveData.observeForever(new Observer<T>(mutableLiveData, observer, c1824720xTX) { // from class: X.0xMR
            public final LiveData<T> a;
            public final Observer<T> b;
            public final C1824720xTX<LiveData<?>> c;

            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t2) {
                if (t2 != null) {
                    this.b.onChanged(t2);
                    this.a.removeObserver(this);
                    C1824720xTX<LiveData<?>> c1824720xTX2 = this.c;
                    if (c1824720xTX2 != null) {
                        c1824720xTX2.remove(this.a);
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(mutableLiveData, "liveData");
                Intrinsics.checkNotNullParameter(observer, "delegateObserver");
                this.a = mutableLiveData;
                this.b = observer;
                this.c = c1824720xTX;
            }
        });
    }
}
