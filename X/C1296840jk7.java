package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jk7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1296840jk7 extends ViewModel implements InterfaceC1296860jk9 {
    public static final /* synthetic */ int b = 0;
    public final List<InterfaceC1296540jjd> a = Collections.synchronizedList(new ArrayList());

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.a.clear();
    }

    @Override // X.InterfaceC1296860jk9
    public final List<InterfaceC1296540jjd> xY0() {
        List<InterfaceC1296540jjd> backPressListeners = this.a;
        Intrinsics.checkNotNullExpressionValue(backPressListeners, "backPressListeners");
        return backPressListeners;
    }

    public final void Yk1(final InterfaceC1296540jjd listener, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0jk6
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                this.a.a.remove(listener);
            }
        });
        this.a.add(listener);
    }
}
