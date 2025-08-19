package com.bytedance.android.anniex.lite.flow;

import X.AbstractC1527950pks;
import X.C1527670pkQ;
import X.C1527980pkv;
import X.C1528010pky;
import X.C1528150plC;
import X.InterfaceC1527760pkZ;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.engine.AnnieXLynxEngineManager;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.lynx.tasm.TemplateData;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes26.dex */
public final class AnnieXLynxDispatchManager extends AbstractC1527950pks implements InterfaceC1527760pkZ {
    @Override // X.InterfaceC1526270piA
    public final void onRelease() {
        LIZIZ();
    }

    @Override // X.AbstractC1527950pks
    public final void LIZIZ() {
        super.LIZIZ();
        AnnieXLynxEngineManager.LIZ.LIZ(this.LIZIZ, this.LIZJ);
    }

    @Override // X.InterfaceC1527760pkZ
    public final void m0() {
        if (IConditionCallKt.enableAnniexFlowCancelFix()) {
            CoroutineScopeKt.cancel$default(this.LIZLLL, null, 1, null);
        }
    }

    public final void LIZJ(C1527980pkv loadFlowTask) {
        Intrinsics.checkNotNullParameter(loadFlowTask, "loadFlowTask");
        BuildersKt__Builders_commonKt.launch$default(this.LIZLLL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnnieXLynxDispatchManager$dispatchFlow$1(this, loadFlowTask, null), 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieXLynxDispatchManager(String bid, String sessionId) throws IOException {
        super(bid, sessionId);
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C1528010pky c1528010pky = this.LJ;
        if (c1528010pky != null) {
            c1528010pky.LIZ(C1528150plC.class);
        }
    }

    @Override // X.InterfaceC1527760pkZ
    public final AnnieXLynxModel LIZ(Uri schema, TemplateData templateData, String bid, String sessionId) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C1527670pkQ.LIZ.getClass();
        return C1527670pkQ.LIZIZ(schema, templateData, bid, sessionId);
    }
}
