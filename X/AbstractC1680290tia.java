package X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.INitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.exception.NitaRuntimeException;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1680290tia extends AbstractC1680280tiZ implements ByteXGenericLifecycleObserver {
    public Activity b;
    public int c = 1;
    public LifecycleOwner d;

    @Override // com.bytedance.nita.api.INitaView
    public final void onAllContextReplaced(View view, Activity activity, int i) {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.bytedance.nita.api.INitaView
    public final int theme() {
        return 0;
    }

    @Override // com.bytedance.nita.api.INitaView
    public NitaSchdulerType schdulerType() {
        return NitaSchdulerType.AT_ONCE;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        Nita nita = Nita.INSTANCE;
        String strViewTag = viewTag();
        Activity activity = this.b;
        if (activity == null) {
            Intrinsics.throwNpe();
        }
        nita.getClass();
        Nita.LJ(activity, strViewTag);
        this.b = null;
        this.d = null;
    }

    public final void LIZ() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        ComponentCallbacks2 componentCallbacks2 = this.b;
        if (componentCallbacks2 != null) {
            if (this.d == null) {
                LifecycleOwner lifecycleOwner2 = (LifecycleOwner) componentCallbacks2;
                this.d = lifecycleOwner2;
                Lifecycle lifecycle2 = lifecycleOwner2.getLifecycle();
                if (lifecycle2 != null) {
                    lifecycle2.addObserver(this);
                }
            }
            INitaView iNitaView = C1F6X.LIZ.get(viewTag());
            if (iNitaView != null && (iNitaView instanceof LifecycleObserver) && (lifecycleOwner = this.d) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.removeObserver((LifecycleObserver) iNitaView);
            }
            Nita nita = Nita.INSTANCE;
            nita.addNitaView(this);
            nita.preCreateView(viewTag(), this.c, this.b);
            return;
        }
        throw new NitaRuntimeException(" dynamic use , please invoke withActivity first ");
    }

    public final void LIZIZ(int i) {
        this.a.add(Integer.valueOf(i));
    }
}
