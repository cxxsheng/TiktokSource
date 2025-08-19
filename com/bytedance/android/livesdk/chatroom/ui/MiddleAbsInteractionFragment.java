package com.bytedance.android.livesdk.chatroom.ui;

import X.C0PWF;
import X.C15821061g;
import X.InterfaceC1561705xE;
import X.InterfaceC1564405xf;
import X.InterfaceC639450Ovs;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;

/* loaded from: classes34.dex */
public abstract class MiddleAbsInteractionFragment extends DialogFragment implements C0PWF, SceneInterface {
    public boolean isKtvLoaded;
    public InterfaceC1561705xE mComponentManager;
    public InterfaceC639450Ovs mLiveStream;
    public RecyclableWidgetManager mWidgetManager;

    public abstract /* synthetic */ DataCenter getDataCenter();

    @Override // X.C0PWF
    public Fragment getFragment() {
        return this;
    }

    public abstract /* synthetic */ MiddlewareRoomWidget getKtvControlWidget();

    public abstract /* synthetic */ MiddlewareBaseLayerContext getLiveLayerContext();

    public abstract /* synthetic */ MiddlewareRoomContext getMiddlewareDataContext();

    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/ui/MiddleAbsInteractionFragment";
    }

    public String getSceneSimpleName() {
        return "MiddleAbsInteractionFragment";
    }

    public abstract /* synthetic */ void setKtvControlWidget(MiddlewareRoomWidget middlewareRoomWidget);

    public abstract /* synthetic */ void updatePublicScreenWidth(String str);

    @Override // X.C0PWF
    public InterfaceC639450Ovs getLiveStream() {
        return this.mLiveStream;
    }

    public boolean getMIsKtvLoaded() {
        return this.isKtvLoaded;
    }

    @Override // X.C0PWF
    public RecyclableWidgetManager getWidgetManager() {
        return this.mWidgetManager;
    }

    @Override // X.C0PWF
    public InterfaceC1564405xf getLayerManager() {
        InterfaceC1561705xE interfaceC1561705xE = this.mComponentManager;
        if (interfaceC1561705xE != null) {
            return interfaceC1561705xE.tj(C15821061g.LJ);
        }
        return null;
    }

    @Override // X.C0PWF
    public void setMIsKtvLoaded(boolean z) {
        this.isKtvLoaded = z;
    }
}
