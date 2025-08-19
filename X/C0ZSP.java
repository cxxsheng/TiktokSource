package X;

import Y.AActionS585S0100000_22;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0ZSP, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZSP extends C1627510sLS {
    public final Map<Class<? extends InterfaceC1612810rxk>, InterfaceC1612810rxk> b = new ConcurrentHashMap();
    public final CompositeDisposable c;

    public C0ZSP() {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.c = compositeDisposable;
        RxUtilKt.LIZIZ(Yk1().subscribe(new AActionS585S0100000_22(this, 3)), compositeDisposable);
    }
}
