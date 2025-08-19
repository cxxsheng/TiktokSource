package X;

import com.ss.android.ugc.aweme.xtab.newtab.preload.viewholder.AbsLiveTabViewHolderPreloadProvider;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.observers.LambdaObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aGB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932320aGB implements Disposable {
    public final C931970aFc a;
    public LambdaObserver b;
    public final /* synthetic */ AbsLiveTabViewHolderPreloadProvider c;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        LambdaObserver lambdaObserver = this.b;
        if (lambdaObserver != null) {
            return lambdaObserver.isDisposed();
        }
        return true;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        LambdaObserver lambdaObserver = this.b;
        if (lambdaObserver != null) {
            AbsLiveTabViewHolderPreloadProvider absLiveTabViewHolderPreloadProvider = this.c;
            lambdaObserver.dispose();
            absLiveTabViewHolderPreloadProvider.b.remove(lambdaObserver);
        }
        this.b = null;
        this.c.LIZJ(this, true);
    }

    public C932320aGB(AbsLiveTabViewHolderPreloadProvider absLiveTabViewHolderPreloadProvider, C931970aFc config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.c = absLiveTabViewHolderPreloadProvider;
        this.a = config;
    }
}
