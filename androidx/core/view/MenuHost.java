package androidx.core.view;

import X.InterfaceC2280681E8p;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;

/* loaded from: classes46.dex */
public interface MenuHost {
    void addMenuProvider(InterfaceC2280681E8p interfaceC2280681E8p);

    void addMenuProvider(InterfaceC2280681E8p interfaceC2280681E8p, LifecycleOwner lifecycleOwner);

    void addMenuProvider(InterfaceC2280681E8p interfaceC2280681E8p, LifecycleOwner lifecycleOwner, Lifecycle.State state);

    void invalidateMenu();

    void removeMenuProvider(InterfaceC2280681E8p interfaceC2280681E8p);
}
