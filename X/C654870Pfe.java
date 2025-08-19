package X;

import android.view.KeyEvent;
import com.google.android.material.tabs.TabLayout;

/* renamed from: X.0Pfe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654870Pfe extends AbstractC654880Pff {
    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabSelected(TabLayout.Tab tab) {
        InterfaceC654860Pfd interfaceC654860Pfd;
        KeyEvent.Callback customView = null;
        if (tab != null) {
            customView = tab.getCustomView();
        }
        if ((customView instanceof InterfaceC654860Pfd) && (interfaceC654860Pfd = (InterfaceC654860Pfd) customView) != null) {
            interfaceC654860Pfd.onSelected(false);
        }
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabUnselected(TabLayout.Tab tab) {
        InterfaceC654860Pfd interfaceC654860Pfd;
        KeyEvent.Callback customView = null;
        if (tab != null) {
            customView = tab.getCustomView();
        }
        if ((customView instanceof InterfaceC654860Pfd) && (interfaceC654860Pfd = (InterfaceC654860Pfd) customView) != null) {
            interfaceC654860Pfd.LLL(false);
        }
    }
}
