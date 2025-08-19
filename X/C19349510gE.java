package X;

import android.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.List;

/* renamed from: X.10gE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19349510gE implements InterfaceC19349710gG, ByteXGenericLifecycleObserver {
    public final Enum a;
    public final LifecycleOwner b;
    public final InterfaceC19349710gG c;
    public final boolean d = true;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        C19349210gB.LIZ.LIZIZ(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        Object obj = this.b;
        if (obj instanceof Fragment) {
            ((Fragment) obj).getTargetFragment().getUserVisibleHint();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        Object obj = this.b;
        if (obj instanceof Fragment) {
            ((Fragment) obj).getTargetFragment().getUserVisibleHint();
        }
    }

    @Override // X.InterfaceC19349710gG
    public final void LIZ(List<Integer> list) {
        InterfaceC19349710gG interfaceC19349710gG = this.c;
        if (interfaceC19349710gG != null) {
            interfaceC19349710gG.LIZ(list);
        }
    }

    @Override // X.InterfaceC19349710gG
    public final void LIZIZ(List list) {
        InterfaceC19349710gG interfaceC19349710gG = this.c;
        if (interfaceC19349710gG != null) {
            interfaceC19349710gG.LIZIZ(list);
        }
    }

    @Override // X.InterfaceC19349710gG
    public final void LIZJ(C19349510gE c19349510gE) {
        InterfaceC19349710gG interfaceC19349710gG = this.c;
        if (interfaceC19349710gG != null) {
            interfaceC19349710gG.LIZJ(this);
        }
    }

    public C19349510gE(C19348810g7 c19348810g7) {
        this.a = c19348810g7.LIZ;
        LifecycleOwner lifecycleOwner = c19348810g7.LIZIZ;
        this.b = lifecycleOwner;
        this.c = c19348810g7.LIZJ;
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
