package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;

/* renamed from: X.0sCR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1621920sCR {
    int attachToContainer(int i, View view);

    View createCustomView(int i, ToolbarButton toolbarButton);

    ViewGroup getContainerView();

    LayoutInflater getLayoutInflate();

    void onChildViewChanged(boolean z, int i, View view);

    void putView2ToolbarManager(ToolbarButton toolbarButton, View view);
}
