package X;

import X.InterfaceC1406270mac;
import X.InterfaceC19346010ff;
import X.InterfaceC19371610jn;
import X.InterfaceC19374810kJ;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.userview.avatar.j;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10kD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19374210kD<VIEW extends InterfaceC19371610jn, CONFIG extends InterfaceC19346010ff, DATA extends InterfaceC1406270mac, STATE extends InterfaceC19374810kJ<DATA>, LOGIC extends j<STATE, DATA, CONFIG>> implements InterfaceC19374910kK<VIEW>, ByteXGenericLifecycleObserver {
    public final C19368510jI a;
    public final VIEW b;
    public final LOGIC c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.InterfaceC19374910kK
    public final VIEW view() {
        return this.b;
    }

    public final CONFIG LIZ() {
        return (CONFIG) this.c.getConfig();
    }

    public final STATE LIZJ() {
        return (STATE) this.c.getState();
    }

    public final LiveData<STATE> LIZLLL() {
        return this.c.LJ();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        this.c.onCreate();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        this.c.onPause();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        this.c.onResume();
    }

    public final DATA LIZIZ() {
        return (DATA) this.c.getState().getData();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.c.onDestroy();
        this.a.LIZIZ.getLifecycle().removeObserver(this);
    }

    public AbstractC19374210kD(C19368510jI context, VIEW view, LOGIC logic) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(logic, "logic");
        this.a = context;
        this.b = view;
        this.c = logic;
        context.LIZIZ.getLifecycle().addObserver(this);
    }
}
