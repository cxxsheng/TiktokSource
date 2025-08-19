package com.bytedance.android.anniex.lite;

import X.C1526280piB;
import X.C1527670pkQ;
import X.C1527980pkv;
import Y.ACallableS8S2100000_31;
import android.net.Uri;
import bolts.Task;
import com.bytedance.android.anniex.lite.base.IAnnieXLynxProcess;
import com.bytedance.android.anniex.lite.flow.AnnieXLynxDispatchManager;
import com.bytedance.android.anniex.lite.flow.base.dispatch.FlowTaskType;
import com.lynx.tasm.TemplateData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AnnieXLynxProcess implements IAnnieXLynxProcess {
    @Override // com.bytedance.android.anniex.lite.base.IAnnieXLynxProcess
    public final void LJJJI(Uri schema, String bid, String sessionId) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        C1527670pkQ.LIZ.getClass();
        if (C1527670pkQ.LIZIZ.get(sessionId) != null) {
            return;
        }
        Task.callInBackground(new ACallableS8S2100000_31(schema, bid, sessionId, 1));
    }

    @Override // com.bytedance.android.anniex.lite.base.IAnnieXLynxProcess
    public final void LJJII(Uri uri, TemplateData templateData, String bid, String sessionId) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (C1526280piB.LIZ.LIZ(sessionId) == null) {
            AnnieXLynxDispatchManager annieXLynxDispatchManager = new AnnieXLynxDispatchManager(bid, sessionId);
            annieXLynxDispatchManager.LIZJ(new C1527980pkv(FlowTaskType.RouterInitTask, bid, sessionId, uri, templateData));
            annieXLynxDispatchManager.LIZJ(new C1527980pkv(FlowTaskType.EnginePreloadTask, bid, sessionId, uri, templateData));
        }
    }
}
