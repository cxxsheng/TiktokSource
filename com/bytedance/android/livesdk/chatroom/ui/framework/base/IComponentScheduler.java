package com.bytedance.android.livesdk.chatroom.ui.framework.base;

import X.C1556405wN;
import X.InterfaceC1546605un;
import X.InterfaceC1561705xE;
import X.InterfaceC1570705yg;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;

/* loaded from: classes34.dex */
public interface IComponentScheduler {

    public enum LoadBatch {
        BASE,
        FIRST_SCREEN,
        P0,
        P1,
        P2,
        POTHER
    }

    public enum LoadMode {
        DIRECT,
        PREVIEW
    }

    public enum SchedulerType {
        LOAD_TASK_SCHEDULER,
        COMPONENT_X_SCHEDULER
    }

    InterfaceC1570705yg LIZ();

    void LIZIZ(C1556405wN c1556405wN, InterfaceC1546605un interfaceC1546605un, RecyclableWidgetManager recyclableWidgetManager, InterfaceC1561705xE interfaceC1561705xE);

    void LIZJ();

    void LIZLLL(boolean z);

    void LJ();

    void LJFF();

    void LJI();

    void LJII(InteractionComponentManager interactionComponentManager);

    void LJIIIIZZ();

    void LJIIIZ();

    void release();
}
