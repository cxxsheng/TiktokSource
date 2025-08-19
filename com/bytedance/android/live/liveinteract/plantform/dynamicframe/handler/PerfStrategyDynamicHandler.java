package com.bytedance.android.live.liveinteract.plantform.dynamicframe.handler;

import X.AbstractC312010C4u;
import X.C286750B5q;
import X.C286760B5r;
import X.InterfaceC314510CEk;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PerfStrategyDynamicHandler extends AbstractC312010C4u {
    public final InterfaceC314510CEk LIZLLL;
    public final Function1<Map<String, C286750B5q>, Unit> LJ;

    @Override // X.AbstractC312010C4u
    public final void LIZLLL() {
        C286760B5r multiLinkPerfAbilityManager;
        ALogger.i("MultiLinkDynamicWidget", "MultiLinkAtomicAbility onDestroy unRegisterPerfAbilityCBForAllAbility");
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (multiLinkPerfAbilityManager = iInteractService.getMultiLinkPerfAbilityManager(false)) != null) {
            multiLinkPerfAbilityManager.LJ(this.LJ);
        }
        super.LIZLLL();
    }

    public final void LJI(JsonElement jsonElement) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("strategy_biz", "multi_link");
        jsonObject.add("strategy_config", jsonElement);
        this.LIZLLL.X3("root", jsonObject, "performance_strategy", false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerfStrategyDynamicHandler(Context context, DataCenter dataCenter, InterfaceC314510CEk service) {
        super(context, dataCenter);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZLLL = service;
        this.LJ = new ALambdaS890S0100000_6(this, 291);
    }
}
