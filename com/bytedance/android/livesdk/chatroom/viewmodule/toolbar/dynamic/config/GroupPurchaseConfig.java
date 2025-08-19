package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.config;

import X.AbstractC1941107cE;
import X.AnonymousClass0786;
import X.C078W;
import X.C1888507Lc;
import X.C1940907cC;
import X.InterfaceC2340831GdK;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarGroupPurchaseAudienceBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarGroupPurchaseWidgetBehavior;
import com.bytedance.android.livesdk.room.placeholder.behavior.AudienceGroupPurchaseWrapper;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class GroupPurchaseConfig extends AbstractC1941107cE {
    public final Context LJFF;
    public final DataCenter LJI;
    public final Lazy LJII;

    @Override // X.AbstractC1941107cE
    public final boolean LJIIL() {
        return false;
    }

    @Override // X.AbstractC1941107cE
    public final NewToolbarButtonConstants LJIIJ() {
        return NewToolbarButtonConstants.LifeGroupon.LJ;
    }

    @Override // X.AbstractC1941107cE
    public final C1940907cC LJIIIZ() {
        return new C1940907cC(ToolbarButton.GROUP_PURCHASE_AUDIENCE, null, ToolbarButton.GROUP_PURCHASE, ToolbarButton.GROUP_PURCHASE_MORE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupPurchaseConfig(Context context, DataCenter dataCenter) {
        super(null, null, 7);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LJFF = context;
        this.LJI = dataCenter;
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(214));
        IHostLiveLocalLife iHostLiveLocalLife = (IHostLiveLocalLife) ServiceManager.getService(IHostLiveLocalLife.class);
        if ((iHostLiveLocalLife != null && iHostLiveLocalLife.getLiveLifeIconButtonOptEnable()) || DataCenterExtensionsKt.isAnchor(dataCenter, false)) {
            return;
        }
        Lazy lazy = ToolbarComponentCheckManager.LIZ;
        ToolbarComponentCheckManager.LJ(dataCenter, NewToolbarButtonConstants.LifeGroupon.LJ, new ToolbarComponentCheckInterface() { // from class: X.0sCL
            /* JADX WARN: Removed duplicated region for block: B:109:0x020e A[PHI: r15
              0x020e: PHI (r15v1 long) = (r15v0 long), (r15v3 long), (r15v3 long) binds: [B:107:0x020a, B:71:0x0187, B:73:0x018d] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:98:0x01f1  */
            @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZ(final com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface r32, final kotlin.jvm.functions.Function0<kotlin.Unit> r33, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r34) {
                /*
                    Method dump skipped, instructions count: 568
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1621860sCL.LIZ(com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1):boolean");
            }
        });
    }

    @Override // X.AbstractC1941107cE
    public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(button, "button");
        if (z2) {
            if (AnonymousClass0786.LIZ((LiveMode) this.LJI.get("data_live_mode", (String) LiveMode.VIDEO))) {
                return new ToolbarGroupPurchaseWidgetBehavior(z);
            }
            return null;
        }
        Object obj = button.LJIIJJI.LIZJ;
        IHostLiveLocalLife iHostLiveLocalLife = (IHostLiveLocalLife) ServiceManager.getService(IHostLiveLocalLife.class);
        if (iHostLiveLocalLife != null && iHostLiveLocalLife.getLiveLifeIconButtonOptEnable() && (obj instanceof IExternalButton)) {
            return new AudienceGroupPurchaseWrapper((IExternalButton) obj);
        }
        return new ToolbarGroupPurchaseAudienceBehavior(this.LJFF);
    }

    public final void LJIILLIIL(final boolean z, long j, final ToolbarMatchInterface toolbarMatchInterface, final Function0<Unit> function0, final Function1<? super String, Unit> function1, final boolean z2, String str) {
        String str2;
        IHostLiveLocalLife iHostLiveLocalLife = (IHostLiveLocalLife) this.LJII.getValue();
        if (iHostLiveLocalLife != null) {
            if (z) {
                str2 = "push";
            } else {
                str2 = "enter";
            }
            iHostLiveLocalLife.getLifeComponentInfo(str2, j, new InterfaceC2340831GdK() { // from class: X.0sCK
                @Override // X.InterfaceC2340831GdK
                public final void LIZ(C1618620s77 c1618620s77) {
                    C1484910odS c1484910odSLIZ;
                    List<String> listLIZIZ;
                    toolbarMatchInterface.setExtraDataAfterCheck(c1618620s77);
                    if (DataCenterExtensionsKt.isPortrait(this.LJI, true) && c1618620s77.LIZ() != null && (c1484910odSLIZ = c1618620s77.LIZ()) != null && (listLIZIZ = c1484910odSLIZ.LIZIZ()) != null && !listLIZIZ.isEmpty()) {
                        function0.invoke();
                    } else {
                        function1.invoke("dynamicIconUrl is null");
                    }
                }

                @Override // X.InterfaceC2340831GdK
                public final void onFailed(Throwable th) {
                    String message;
                    if (th != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    if (Intrinsics.areEqual(message, "empty data") && !z) {
                        function1.invoke("req failed");
                        if (z2) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("toolbar_server_ctrl", ProfileManager.VERSION);
                            IHostLiveLocalLife iHostLiveLocalLife2 = (IHostLiveLocalLife) this.LJII.getValue();
                            if (iHostLiveLocalLife2 != null) {
                                iHostLiveLocalLife2.sendLog(DataCenterExtensionsKt.LIZ(null, this.LJI), "live_life_performance_icon_first_abnormal_show", linkedHashMap);
                            }
                        }
                    }
                }
            }, DataCenterExtensionsKt.LIZ(null, this.LJI), str);
        }
    }
}
