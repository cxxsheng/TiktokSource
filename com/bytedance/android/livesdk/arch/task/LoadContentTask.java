package com.bytedance.android.livesdk.arch.task;

import X.AbstractC1622330sD6;
import X.AbstractC1622700sDh;
import X.C1622070sCg;
import X.C1888507Lc;
import X.InterfaceC1622870sDy;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LoadContentTask extends AbstractC1622700sDh {
    public LoadContentTask() {
        super(TaskId.LoadContent);
    }

    @Override // X.AbstractC1622700sDh
    public final void LJFF(InterfaceC1622870sDy session) {
        C1888507Lc c1888507Lc;
        Intrinsics.checkNotNullParameter(session, "session");
        AbstractC1622330sD6 abstractC1622330sD6LJ = session.LJ();
        ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = abstractC1622330sD6LJ.LIZLLL();
        if (toolbarMatchInterfaceLIZLLL != null && (toolbarMatchInterfaceLIZLLL instanceof C1888507Lc) && (c1888507Lc = (C1888507Lc) toolbarMatchInterfaceLIZLLL) != null) {
            c1888507Lc.LJIIL = false;
        }
        session.LIZJ().TX(((C1622070sCg) abstractC1622330sD6LJ).LJIILL(), new ALambdaS505S0200000_32(abstractC1622330sD6LJ, this, 38));
    }
}
