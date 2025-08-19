package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.RecommendFeedAwemeModelKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.09FR, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09FR extends C09FV implements ByteXGenericLifecycleObserver {
    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public C09FR() {
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    @Subscribe
    public final void onLVideoPayStatusEvent(C09FS event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (U() != null) {
            event.getClass();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onSeriesPayStatusEvent(C0G0Z event) {
        List<Aweme> list;
        Object next;
        Intrinsics.checkNotNullParameter(event, "event");
        HolderRootVM holderRootVMU = U();
        if (holderRootVMU != null && event.LJFF && Intrinsics.areEqual(event.LIZ, RecommendFeedAwemeModelKt.LIZ((C2383509Fm) holderRootVMU.b.getValue())) && (list = event.LJ) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Aweme aweme = (Aweme) next;
                    if (StringExtKt.isNotNullOrEmpty(aweme.getSeriesId()) && Intrinsics.areEqual(aweme.getSeriesId(), RecommendFeedAwemeModelKt.LIZ((C2383509Fm) holderRootVMU.b.getValue()))) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Aweme aweme2 = (Aweme) next;
            if (aweme2 != null) {
                C2383509Fm c2383509Fm = (C2383509Fm) holderRootVMU.b.getValue();
                if (c2383509Fm != null) {
                    c2383509Fm.b = aweme2;
                }
                holderRootVMU.cl1(c2383509Fm);
            }
        }
    }
}
