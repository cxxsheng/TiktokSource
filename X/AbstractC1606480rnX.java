package X;

import Y.AActionS592S0100000_32;
import com.bytedance.live.datacontext.MutableMemberConfig;
import io.reactivex.subjects.PublishSubject;

/* renamed from: X.0rnX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1606480rnX<T> implements InterfaceC1162304Zu<T> {
    public final MutableMemberConfig<T> LIZ;
    public T LIZIZ;
    public boolean LIZJ = true;

    public abstract void LIZ();

    public abstract void LIZIZ(T t2);

    @Override // X.InterfaceC1162304Zu
    public final T getValue() {
        return this.LIZIZ;
    }

    public AbstractC1606480rnX(MutableMemberConfig mutableMemberConfig) throws Throwable {
        this.LIZ = mutableMemberConfig;
        this.LIZIZ = mutableMemberConfig.LIZLLL;
        mutableMemberConfig.LIZ.subscribe(new AActionS592S0100000_32(this, 43));
    }

    @Override // X.InterfaceC1162304Zu
    public final void setValue(T t2) {
        if (this.LIZJ) {
            this.LIZIZ = t2;
            LIZIZ(t2);
        } else {
            PublishSubject<Throwable> publishSubject = C1606490rnY.LIZ;
            C1606490rnY.LIZ.onNext(new IllegalStateException("member is not alive"));
        }
    }
}
