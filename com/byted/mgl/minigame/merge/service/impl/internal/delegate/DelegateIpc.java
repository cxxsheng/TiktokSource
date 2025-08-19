package com.byted.mgl.minigame.merge.service.impl.internal.delegate;

import X.C486560Ivr;
import android.content.Context;
import com.byted.mgl.merge.base.api.internal.delegate.IDelegateIpc;
import com.bytedance.bdp.bdpbase.ipc.BdpIPC;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.minigame.merge.appbase.ipc.MiniGameIPCCenter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class DelegateIpc implements IDelegateIpc {
    @Override // com.byted.mgl.merge.base.api.internal.delegate.IDelegateIpc
    public BdpIPC getMainBdpIPC() {
        return C486560Ivr.LIZ.LIZIZ;
    }

    @Override // com.byted.mgl.merge.base.api.internal.delegate.IDelegateIpc
    public void registerToHolder(List<? extends IpcInterface> list) {
        MiniGameIPCCenter.getInst().registerToHolder(list);
    }

    @Override // com.byted.mgl.merge.base.api.internal.delegate.IDelegateIpc
    public BdpIPC.Builder getBdpIpcBuilder(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new BdpIPC.Builder(context);
    }
}
