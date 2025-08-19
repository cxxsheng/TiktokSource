package com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard;

import X.AbstractC1461890o2K;
import X.AbstractC1465370o7w;
import X.C0AE5;
import X.C1461940o2P;
import X.C1469960oFL;
import X.C1471820oIL;
import X.C1616760s47;
import X.C1626410sJg;
import X.InterfaceC1623930sFg;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappaudience.applog.AudienceMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.toolbar.SnowToolbarContextService;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS89S0210000_30;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class AudienceLynxExplainCardContextService extends AbstractC1465370o7w {
    public C1471820oIL a;
    public boolean b;

    public final Disposable LJII() {
        Observable<C1626410sJg> observableLIZ;
        InterfaceC1623930sFg interfaceC1623930sFgCardStateDispatcher = ((IMsgWindowService) ServiceManager.LJIIJ(IMsgWindowService.class)).cardStateDispatcher(getOpenPlatformContext().c);
        C0AE5 c0ae5 = new C0AE5();
        c0ae5.a = 1;
        c0ae5.b = 3;
        C1616760s47<C1626410sJg> c1616760s47LIZ = interfaceC1623930sFgCardStateDispatcher.LIZ(c0ae5, MsgWindowPosition.BOTTOM_RIGHT);
        if (c1616760s47LIZ != null && (observableLIZ = c1616760s47LIZ.LIZ()) != null) {
            return observableLIZ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS937S0100000_53(this, 11), 410));
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceLynxExplainCardContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }

    public static void LJI(AudienceLynxExplainCardContextService audienceLynxExplainCardContextService, boolean z, JSONObject jSONObject, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        ((AudienceMiniAppAppLogContextService) audienceLynxExplainCardContextService.getOpenPlatformContext().LIZIZ(AudienceMiniAppAppLogContextService.class)).reportMpLivePopupCardShowAnimStart(z, true, ExplainCardAnimType.SMALL_CARD);
        audienceLynxExplainCardContextService.getOpenPlatformContext().LIZIZ(SnowToolbarContextService.class);
        AbstractC1461890o2K.d.getClass();
        SnowToolbarContextService.LJIIJ(new ALambdaS89S0210000_30(audienceLynxExplainCardContextService, z, jSONObject, 2), z, C1469960oFL.LIZJ(C1461940o2P.LIZIZ()));
    }
}
