package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03jm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C968703jm implements InterfaceC1131910fS6 {
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static final C968703jm LIZ = new C968703jm();
    public static final Set<Observer<C03NH>> LIZLLL = new LinkedHashSet();
    public static C03NH LJ = new C03NH(false, false, (String) null, 15);

    @Override // X.InterfaceC1131910fS6
    public final void onPlayCompleted(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LIZIZ(new C03NH(true, false, true, tag));
    }

    public final synchronized void LIZIZ(C03NH c03nh) {
        LJ = c03nh;
        Iterator<Observer<C03NH>> it = LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().onChanged(c03nh);
        }
    }

    @Override // X.InterfaceC1131910fS6
    public final void onStartPlayLive(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (!LIZJ) {
            LIZJ = true;
            LIZIZ(new C03NH(true, true, tag, 4));
        }
    }

    @Override // X.InterfaceC1131910fS6
    public final void onStartPlayVideo(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (!LIZIZ) {
            LIZIZ = true;
            LIZIZ(new C03NH(true, false, tag, 4));
        }
    }

    @Override // X.InterfaceC1131910fS6
    public final void onStopPlayLive(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (LIZJ) {
            LIZJ = false;
            LIZIZ(new C03NH(false, true, tag, 4));
        }
    }

    @Override // X.InterfaceC1131910fS6
    public final void onStopPlayVideo(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (LIZIZ) {
            LIZIZ = false;
            LIZIZ(new C03NH(false, false, tag, 4));
        }
    }

    public final void LIZ(FragmentActivity lifecycleOwner, final C968903jo observer, boolean z) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZLLL.add(observer);
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.03jn
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                C968703jm.LIZLLL.remove(observer);
            }
        });
        if (z) {
            observer.onChanged(LJ);
        }
    }
}
