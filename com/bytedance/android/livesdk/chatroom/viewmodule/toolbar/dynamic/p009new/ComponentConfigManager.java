package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.p009new;

import X.AbstractC1941107cE;
import X.C1623080sEJ;
import X.C1623170sES;
import X.C1888507Lc;
import X.InterfaceC1808906w0;
import android.util.SparseArray;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ErrorReason;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarReasonTag;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ComponentConfigManager implements InterfaceC1808906w0 {
    public final SparseArray<AbstractC1941107cE> a = new SparseArray<>();

    public final void LIZIZ() {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            this.a.valueAt(i).LJIILL();
        }
        this.a.clear();
    }

    @Override // X.InterfaceC1808906w0
    public final AbstractC1941107cE D3(int i) {
        return this.a.get(i);
    }

    @Override // X.InterfaceC1808906w0
    public final void gh(AbstractC1941107cE config) {
        Intrinsics.checkNotNullParameter(config, "config");
        LIZLLL(config);
    }

    public final void LIZJ(String str) {
        String strLLIZ = C1623080sEJ.LIZIZ.LLIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config: ");
        sb.append(str);
        ALogger.i(strLLIZ, StringBuilderCache.release(sb));
    }

    public final void LIZLLL(AbstractC1941107cE config) {
        Intrinsics.checkNotNullParameter(config, "config");
        int id = ((NewToolbarButtonConstants) config.LIZLLL.getValue()).getId();
        String strLLIZ = C1623080sEJ.LIZIZ.LLIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register config id: ");
        sb.append(id);
        ALogger.i(strLLIZ, StringBuilderCache.release(sb));
        this.a.put(id, config);
    }

    public final boolean LIZ(C1888507Lc data, boolean z, boolean z2, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(data, "data");
        int i = data.LIZ;
        AbstractC1941107cE abstractC1941107cE = this.a.get(i);
        ALambdaS476S0200000_3 aLambdaS476S0200000_3 = new ALambdaS476S0200000_3(data, dataCenter, 83);
        if (abstractC1941107cE == null) {
            C1623170sES.LIZ(i, ToolbarReasonTag.CONFIG_ERROR, " can't find config");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(data);
            sb.append(" can't find config");
            LIZJ(StringBuilderCache.release(sb));
            C1623080sEJ c1623080sEJ = C1623080sEJ.LIZIZ;
            c1623080sEJ.LJII(data.LIZ, c1623080sEJ.LJFF(), "NotFoundConfig");
            aLambdaS476S0200000_3.invoke(ErrorReason.NOT_FOUND_CONFIG.getValue());
            return false;
        }
        if (abstractC1941107cE.LJIIJJI(z, false) == null) {
            LIZJ(" button is null.");
            C1623170sES.LIZ(i, ToolbarReasonTag.CONFIG_ERROR, " local button is null");
            aLambdaS476S0200000_3.invoke(ErrorReason.LOCAL_BUTTON_IS_NULL.getValue());
            return false;
        }
        if (!abstractC1941107cE.LIZJ(data, z2, z)) {
            LIZJ("behavior is null");
            C1623170sES.LIZ(i, ToolbarReasonTag.CONFIG_ERROR, " behavior is null");
            aLambdaS476S0200000_3.invoke(ErrorReason.BEHAVIOR_IS_NULL.getValue());
            return false;
        }
        return true;
    }
}
