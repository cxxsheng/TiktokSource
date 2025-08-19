package com.bytedance.android.livesdk.chatroom.viewmodule;

import X.C1631560sRz;
import X.InterfaceC1429805bx;
import X.InterfaceC1530705sE;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* loaded from: classes52.dex */
public interface IWidget extends InterfaceC1530705sE, InterfaceC1429805bx {
    <T> C1631560sRz<T> getAutoUnbindTransformer();

    Context getContext();

    DataCenter getDataCenter();

    String getLogTag();

    void logThrowable(Throwable th);

    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.IWidget$-CC, reason: invalid class name */
    /* loaded from: classes34.dex */
    public final /* synthetic */ class CC {
        /* renamed from: com_bytedance_android_livesdk_chatroom_viewmodule_IWidget_-1508123212_android_view_WindowManager_addView, reason: not valid java name */
        public static void m303xf92f7fe6(WindowManager windowManager, View view, ViewGroup.LayoutParams layoutParams) {
            WindowViewHook.onWindowViewAdded(new Object[]{view, layoutParams});
            windowManager.addView(view, layoutParams);
        }

        /* renamed from: com_bytedance_android_livesdk_chatroom_viewmodule_IWidget_-1698608082_android_view_WindowManager_removeView, reason: not valid java name */
        public static void m304x1f96302c(WindowManager windowManager, View view) {
            WindowViewHook.onWindowViewRemoved(new Object[]{view});
            windowManager.removeView(view);
        }
    }
}
