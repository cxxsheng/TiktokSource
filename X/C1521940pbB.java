package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.anniex.ability.service.IAnnieXContextProvider;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.service.AnnieXServiceCenter;
import com.bytedance.android.anniex.lite.utils.AnnieXSettings;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.anniex.web.model.AnnieXWebModel;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.kit.service.BaseBridgeService;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.deprecate.fake.ContainerBidParam;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBDXBridge;
import com.bytedance.sdk.xbridge.cn.platform.web.WebBDXBridge;
import com.bytedance.sdk.xbridge.cn.protocol.BDXBridge;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.service.IContainerInstance;
import defpackage.v5;
import kotlin.Lazy;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS607S0200000_31;
import kotlin.jvm.internal.ALambdaS968S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pbB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521940pbB {
    public static void LIZJ(AnnieXWebModel annieXWebModel, SSWebView view, WebBDXBridge webBDXBridge, ContextProviderFactory providerFactory, AnnieXWebKit annieXWebKit) {
        Intrinsics.checkNotNullParameter(annieXWebModel, "annieXWebModel");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(annieXWebKit, "annieXWebKit");
        LIZ(view, webBDXBridge, providerFactory, annieXWebModel.d, annieXWebModel.c, new ALambdaS968S0100000_31(annieXWebKit, 0));
    }

    public final void LIZLLL(BulletContext bulletContext, View view, LynxBDXBridge lynxBDXBridge, ContextProviderFactory providerFactory, C1526530pia eventHandler) {
        String sessionId;
        Uri EMPTY;
        ISchemaData schemaData;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        ALambdaS607S0200000_31 aLambdaS607S0200000_31 = new ALambdaS607S0200000_31(eventHandler, view, 0);
        if (bulletContext == null || (sessionId = bulletContext.getSessionId()) == null) {
            sessionId = "";
        }
        if (bulletContext == null || (schemaData = bulletContext.getSchemaData()) == null || (EMPTY = schemaData.getOriginUrl()) == null) {
            EMPTY = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        }
        getClass();
        LIZ(view, lynxBDXBridge, providerFactory, sessionId, EMPTY, aLambdaS607S0200000_31);
    }

    public final void LJ(BulletContext bulletContext, View view, WebBDXBridge webBDXBridge, ContextProviderFactory providerFactory, C1521040pZj eventHandler) {
        String sessionId;
        Uri EMPTY;
        ISchemaData schemaData;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        ALambdaS607S0200000_31 aLambdaS607S0200000_31 = new ALambdaS607S0200000_31(eventHandler, view, 1);
        if (bulletContext == null || (sessionId = bulletContext.getSessionId()) == null) {
            sessionId = "";
        }
        if (bulletContext == null || (schemaData = bulletContext.getSchemaData()) == null || (EMPTY = schemaData.getOriginUrl()) == null) {
            EMPTY = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        }
        getClass();
        LIZ(view, webBDXBridge, providerFactory, sessionId, EMPTY, aLambdaS607S0200000_31);
    }

    public static void LIZ(View view, Object obj, ContextProviderFactory providerFactory, String sessionId, Uri uri, Function2 sendEvent) {
        Context context;
        BDXBridge bDXBridge;
        IAnnieXContextProvider iAnnieXContextProvider;
        BDXBridge bDXBridge2;
        BDXBridge bDXBridge3;
        BDXBridge bDXBridge4;
        MethodFinder methodFinderCreateEndMethodFinder;
        BDXBridge bDXBridge5;
        BDXBridge bDXBridge6;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(sendEvent, "sendEvent");
        ServiceCenter.Companion companion = ServiceCenter.Companion;
        IBridgeService iBridgeService = (IBridgeService) companion.instance().get("default_bid", IBridgeService.class);
        if (iBridgeService != null && (iBridgeService instanceof BaseBridgeService) && (methodFinderCreateEndMethodFinder = ((BaseBridgeService) iBridgeService).createEndMethodFinder(providerFactory)) != null) {
            if ((obj instanceof LynxBDXBridge) && (bDXBridge6 = (BDXBridge) obj) != null) {
                bDXBridge6.addCustomMethodFinder(methodFinderCreateEndMethodFinder);
            }
            if ((obj instanceof WebBDXBridge) && (bDXBridge5 = (BDXBridge) obj) != null) {
                bDXBridge5.addCustomMethodFinder(methodFinderCreateEndMethodFinder);
            }
        }
        boolean z = obj instanceof LynxBDXBridge;
        if (!z || (bDXBridge4 = (BDXBridge) obj) == null || (context = bDXBridge4.getContext()) == null) {
            if ((obj instanceof WebBDXBridge) && (bDXBridge = (BDXBridge) obj) != null) {
                context = bDXBridge.getContext();
            } else {
                context = view.getContext();
            }
        }
        v5 v5Var = new v5(sessionId, context, view, uri, sendEvent);
        if (z && (bDXBridge3 = (BDXBridge) obj) != null) {
            bDXBridge3.registerService(IContainerInstance.class, v5Var);
        }
        if ((obj instanceof WebBDXBridge) && (bDXBridge2 = (BDXBridge) obj) != null) {
            bDXBridge2.registerService(IContainerInstance.class, v5Var);
        }
        providerFactory.registerWeakHolder(IContainerInstance.class, v5Var);
        if (IConditionCallKt.enableCardBidParamRegister()) {
            providerFactory.registerHolder(ContainerBidParam.class, new ContainerBidParam("webcast"));
        }
        Lazy lazy = AnnieXSettings.LIZ;
        if (AnnieXSettings.LIZIZ()) {
            AnnieXServiceCenter.LIZ.getClass();
            iAnnieXContextProvider = (IAnnieXContextProvider) AnnieXServiceCenter.LIZLLL(IAnnieXContextProvider.class, "webcast");
        } else {
            AnnieX.INSTANCE.getClass();
            iAnnieXContextProvider = (IAnnieXContextProvider) AnnieX.LJI(IAnnieXContextProvider.class, "webcast");
            if (iAnnieXContextProvider == null) {
                iAnnieXContextProvider = (IAnnieXContextProvider) companion.instance().get("webcast", IAnnieXContextProvider.class);
            }
            Intrinsics.checkNotNullExpressionValue(context, "context");
            iAnnieXContextProvider.LJJIL(v5Var, context, providerFactory);
            iAnnieXContextProvider.LJIIJ("webcast");
        }
        if (iAnnieXContextProvider == null) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(context, "context");
        iAnnieXContextProvider.LJJIL(v5Var, context, providerFactory);
        iAnnieXContextProvider.LJIIJ("webcast");
    }
}
