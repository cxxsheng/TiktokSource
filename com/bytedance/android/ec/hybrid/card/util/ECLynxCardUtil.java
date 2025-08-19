package com.bytedance.android.ec.hybrid.card.util;

import X.C0JY7;
import X.C0N0Q;
import X.C0N0T;
import X.C0N0Y;
import X.C0N10;
import X.C0N5R;
import X.C0N5V;
import X.C0N5W;
import X.C593800NAp;
import android.view.View;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.bridge.AppendEntranceInfoBridge;
import com.bytedance.android.ec.hybrid.card.bridge.BstSendBstExposureEventBridge;
import com.bytedance.android.ec.hybrid.card.bridge.CreateBtmChainBridge;
import com.bytedance.android.ec.hybrid.card.bridge.LynxSubscribeEventBridge;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardUtil;
import com.bytedance.lynx.hybrid.base.IKitView;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECLynxCardUtil {
    public static final ECLynxCardUtil LIZ = new ECLynxCardUtil();

    public static Map LIZ(final C593800NAp processParams) {
        String str;
        Intrinsics.checkNotNullParameter(processParams, "processParams");
        ECLynxLoadParam eCLynxLoadParam = processParams.LJIIL;
        if (eCLynxLoadParam != null) {
            str = eCLynxLoadParam.LJIJ;
        } else {
            str = null;
        }
        return LIZIZ(new C0N5V(str, processParams.LJ, null, processParams.LJIIIZ, null, processParams.LJIIIIZZ, new C0N5W<IKitView>() { // from class: X.0N5S
            @Override // X.C0N5W
            public final IKitView LIZ() {
                return processParams.LIZIZ;
            }
        }, 20));
    }

    public static void LIZJ(C593800NAp processParams) {
        String str;
        Intrinsics.checkNotNullParameter(processParams, "processParams");
        IKitView iKitView = processParams.LIZIZ;
        if (iKitView != null && processParams.LJIILJJIL == null) {
            ECLynxCardUtil eCLynxCardUtil = LIZ;
            ECLynxLoadParam eCLynxLoadParam = processParams.LJIIL;
            String str2 = null;
            if (eCLynxLoadParam != null) {
                str = eCLynxLoadParam.LIZLLL;
            } else {
                str = null;
            }
            eCLynxCardUtil.getClass();
            C0N5R c0n5r = new C0N5R(iKitView, str);
            ECLynxLoadParam eCLynxLoadParam2 = processParams.LJIIL;
            if (eCLynxLoadParam2 != null) {
                str2 = eCLynxLoadParam2.LJIJ;
            }
            ECEventCenter eCEventCenter = ECEventCenter.LIZ;
            if (str2 == null) {
                str2 = "";
            }
            ECEventCenter.registerJsEventSubscriber$default("ec.updateGlobalProps", c0n5r, str2, 0L, null, 24, null);
            processParams.LJIILJJIL = c0n5r;
        }
    }

    public static Map LIZIZ(final C0N5V bridgeNeedParams) {
        Intrinsics.checkNotNullParameter(bridgeNeedParams, "bridgeNeedParams");
        String str = bridgeNeedParams.LIZ;
        if (str == null) {
            str = "";
        }
        String str2 = bridgeNeedParams.LIZIZ;
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ec.publishEvent", new C0N0Y(str)), TuplesKt.to("ec.clearEvent", new C0N0T(str)), TuplesKt.to("ec.subscribeEvent", new LynxSubscribeEventBridge(new C0JY7() { // from class: X.0N5U
            @Override // X.C0JY7
            public final void LIZ(String eventName, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                C0N5V c0n5v = bridgeNeedParams;
                c0n5v.LJ = map;
                c0n5v.LIZJ = eventName;
                ECLynxCardUtil eCLynxCardUtil = ECLynxCardUtil.LIZ;
                C0N5V params = bridgeNeedParams;
                eCLynxCardUtil.getClass();
                Intrinsics.checkNotNullParameter(params, "params");
                IKitView iKitViewLIZ = params.LJI.LIZ();
                if (iKitViewLIZ != null) {
                    iKitViewLIZ.sendEventByMap(params.LIZJ, params.LJ);
                }
            }
        }, str, str2)), TuplesKt.to("ec.unsubscribeEvent", new C0N0Q(str, str2)), TuplesKt.to("setBcmParams", new C0N10(new Function0<View>() { // from class: com.bytedance.android.ec.hybrid.card.util.ECLynxCardUtil$makeOriginBridge$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                IKitView iKitViewLIZ = bridgeNeedParams.LJI.LIZ();
                if (iKitViewLIZ != null) {
                    return iKitViewLIZ.realView();
                }
                return null;
            }
        })), TuplesKt.to("createBtmChain", new CreateBtmChainBridge(new Function0<View>() { // from class: com.bytedance.android.ec.hybrid.card.util.ECLynxCardUtil$makeOriginBridge$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                IKitView iKitViewLIZ = bridgeNeedParams.LJI.LIZ();
                if (iKitViewLIZ != null) {
                    return iKitViewLIZ.realView();
                }
                return null;
            }
        })), TuplesKt.to("appendEntranceInfo", new AppendEntranceInfoBridge(new Function0<View>() { // from class: com.bytedance.android.ec.hybrid.card.util.ECLynxCardUtil$makeOriginBridge$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                IKitView iKitViewLIZ = bridgeNeedParams.LJI.LIZ();
                if (iKitViewLIZ != null) {
                    return iKitViewLIZ.realView();
                }
                return null;
            }
        })), TuplesKt.to("sendBstExposureMethod", new BstSendBstExposureEventBridge(new ALambdaS845S0100000_14(bridgeNeedParams, 17))));
    }
}
