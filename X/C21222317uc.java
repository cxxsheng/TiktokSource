package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17uc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21222317uc implements C07VH {
    public final InterfaceC21223717uq a;
    public final Lazy b;
    public final Map<Long, BehaviorSubject<C1651100sxV>> c;
    public final CompositeDisposable d;

    @Override // X.C07VH
    public final void onStop() {
        this.d.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        DisposableKt.bind(((Observable) this.b.getValue()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 434), 773)), this.d);
    }

    public C21222317uc(InterfaceC21225517v8 extraRepository, InterfaceC21223717uq logService) {
        Intrinsics.checkNotNullParameter(extraRepository, "extraRepository");
        Intrinsics.checkNotNullParameter(logService, "logService");
        this.a = logService;
        this.b = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(extraRepository, 215));
        this.c = new LinkedHashMap();
        this.d = new CompositeDisposable();
    }
}
