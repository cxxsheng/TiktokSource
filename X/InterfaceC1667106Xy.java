package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.livesdk.chatroom.replay.player.viewcontrol.ReplayPlayerBackgroundWidget;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplaySpeedUpPlayBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.06Xy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1667106Xy {
    InterfaceC1679906bC LIZ(DataCenter dataCenter);

    C06JD LIZIZ();

    ReplayPlayerBackgroundWidget LIZJ();

    C06JC LIZLLL();

    LayerDescriptor<? extends LayerContext> LJFF(String str);

    C078V LJII();

    ReplaySpeedUpPlayBehavior LJIIIIZZ(ToolbarButton toolbarButton);

    InterfaceC1734406jz provideVSPlayerTipService(DataCenter dataCenter);

    C06YM provideVSPlayerViewControlService(DataCenter dataCenter);

    void releaseService(DataCenter dataCenter);
}
