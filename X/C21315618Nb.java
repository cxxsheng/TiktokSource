package X;

import android.app.Activity;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.BaseChatProfileActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Nb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21315618Nb extends C18GH {
    public static void LIZ(final C18GI c18gi) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ImAtChatBotMethod_atChatbos");
        transmitHandler.postDelayed(new Runnable() { // from class: X.18GJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventBusWrapper.post(new C1710490uVI(c18gi.getConId(), c18gi.getBotUserId()));
            }
        }, C174500ey.LIZ);
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        C18GI params = (C18GI) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(C18GK.class), null, 2, null);
        if (C1846380y2T.LIZIZ.LIZIZ().LIZJ()) {
            Activity ownerActivity = bridgeContext.getOwnerActivity();
            if (ownerActivity instanceof BaseChatProfileActivity) {
                AmeSSActivity ameSSActivity = (AmeSSActivity) ownerActivity;
                ameSSActivity.finish();
                Lifecycle lifecycle2 = ameSSActivity.getLifecycle();
                if (lifecycle2 != null) {
                    lifecycle2.addObserver(new C21323818Qf(this, params, ownerActivity));
                    return;
                }
                return;
            }
            View engineView = bridgeContext.getEngineView();
            if (engineView != null && (lifecycleOwner = ViewTreeLifecycleOwner.get(engineView)) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.addObserver(new C21323718Qe(this, params, bridgeContext));
            } else {
                LIZ(params);
            }
        }
    }
}
