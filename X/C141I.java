package X;

import Y.AConsumerS127S0100000_40;
import Y.AFunctionS472S0100000_40;
import com.ss.android.ugc.aweme.feed.skylight.biz.live.FollowSkyLightLiveBiz;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SecType;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS263S0300000_40;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.141I, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C141I extends AbstractC202426142j {
    public final C141S LIZIZ;
    public final List<SecType> LIZJ;
    public final CompositeDisposable LIZLLL;
    public boolean LJ;

    public C141I(C141S bizConfig) {
        Intrinsics.checkNotNullParameter(bizConfig, "bizConfig");
        this.LIZIZ = bizConfig;
        this.LIZJ = CollectionsKt___CollectionsKt.toMutableList((Collection) SecType.LIZLLL.getValue());
        this.LIZLLL = new CompositeDisposable();
    }

    public static boolean LIZ(C141R c141r, C141A c141a) {
        if (!(c141r instanceof FollowSkyLightLiveBiz) || !c141a.LIZ.LIZIZ()) {
            return false;
        }
        C141J.LIZ.getClass();
        if (C141J.LIZIZ != 2) {
            return false;
        }
        return true;
    }

    public final void LIZIZ(C141H view, C141A params) {
        Observable<C141T> observableLJIIJJI;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJ = true;
        ArrayList arrayList = new ArrayList();
        for (C141R<Object> c141r : this.LIZIZ.LIZ()) {
            if (!LIZ(c141r, params) && (observableLJIIJJI = c141r.LJIIJJI(params)) != null) {
                arrayList.add(observableLJIIJJI);
            }
        }
        this.LIZLLL.add(Observable.zip(arrayList, new AFunctionS472S0100000_40(new ALambdaS513S0200000_40(this, params, 17), 9)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS263S0300000_40(this, view, params, 6), 42), new AConsumerS127S0100000_40((Function1) new ALambdaS263S0300000_40(this, view, params, 7), 42)));
    }
}
