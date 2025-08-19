package X;

import android.view.KeyEvent;
import com.bytedance.android.ui.base.widget.tablayout.ECTabLayout;

/* renamed from: X.0Nr6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611010Nr6 implements ECTabLayout.OnTabSelectedListener {
    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
    public final /* synthetic */ void onTabSelected(ECTabLayout.Tab tab, boolean z) {
        ECTabLayout.BaseOnTabSelectedListener.CC.$default$onTabSelected(this, tab, z);
    }

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
    public final void onTabReselected(ECTabLayout.Tab tab) {
        InterfaceC611180NrN interfaceC611180NrN;
        if (tab == null) {
            return;
        }
        KeyEvent.Callback customView = tab.getCustomView();
        if ((customView instanceof InterfaceC611180NrN) && (interfaceC611180NrN = (InterfaceC611180NrN) customView) != null) {
            interfaceC611180NrN.LIZIZ();
        }
    }

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
    public final void onTabSelected(ECTabLayout.Tab tab) {
        InterfaceC611180NrN interfaceC611180NrN;
        if (tab == null) {
            return;
        }
        KeyEvent.Callback customView = tab.getCustomView();
        if ((customView instanceof InterfaceC611180NrN) && (interfaceC611180NrN = (InterfaceC611180NrN) customView) != null) {
            interfaceC611180NrN.LIZIZ();
        }
    }

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
    public final void onTabUnselected(ECTabLayout.Tab tab) {
        InterfaceC611180NrN interfaceC611180NrN;
        if (tab == null) {
            return;
        }
        KeyEvent.Callback customView = tab.getCustomView();
        if ((customView instanceof InterfaceC611180NrN) && (interfaceC611180NrN = (InterfaceC611180NrN) customView) != null) {
            interfaceC611180NrN.LJ();
        }
    }
}
