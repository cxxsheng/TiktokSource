package com.bytedance.android.ec.sdk.plugin;

import X.C1033470ctK;
import X.InterfaceC618370O7c;
import X.RunnableC594060NBp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.model.plugin.ECEntryType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class PluginBridgeMethod extends ECBaseBridgeMethod {
    public final String a;
    public final String b;
    public boolean c;
    public boolean d;
    public final TransmitHandler e;
    public final PluginBridgeMethod$task$1 f;
    public ECBaseBridgeMethod.IReturn g;

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    static {
        new Object() { // from class: X.0NCG
        };
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.android.ec.sdk.plugin.PluginBridgeMethod$task$1] */
    public PluginBridgeMethod(String name, String container) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = name;
        this.b = container;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PluginBridgeMethod_<init>_handler");
        this.e = transmitHandler;
        this.f = new Function0<Unit>() { // from class: com.bytedance.android.ec.sdk.plugin.PluginBridgeMethod$task$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                PluginBridgeMethod pluginBridgeMethod = this.this$0;
                if (!pluginBridgeMethod.c) {
                    pluginBridgeMethod.d = true;
                    ECBaseBridgeMethod.IReturn iReturn = pluginBridgeMethod.g;
                    if (iReturn != null) {
                        iReturn.onFailed(0, "Django: plugin init timeout in jsb");
                    }
                }
                return Unit.INSTANCE;
            }
        };
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(final JSONObject params, final ECBaseBridgeMethod.IReturn iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        this.g = iReturn;
        if (!this.c) {
            this.e.postDelayed(new RunnableC594060NBp(this.f), 5000L);
        }
        ECEntryType eCEntryType = ECEntryType.FROM_JS_BRIDGE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append('_');
        sb.append(this.b);
        final C1033470ctK c1033470ctK = new C1033470ctK(eCEntryType, "jsb_call", StringBuilderCache.release(sb), 8);
        final InterfaceC618370O7c interfaceC618370O7c = (InterfaceC618370O7c) ECServiceManager.INSTANCE.getPluginService(InterfaceC618370O7c.class);
        if (interfaceC618370O7c != null) {
            interfaceC618370O7c.onUserTrackStart(c1033470ctK);
        }
        PluginInitializer.INSTANCE.init(c1033470ctK, new Function1<Boolean, Unit>() { // from class: com.bytedance.android.ec.sdk.plugin.PluginBridgeMethod.handle.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:62:0x011b  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x012b  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean r10) {
                /*
                    Method dump skipped, instructions count: 329
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.sdk.plugin.PluginBridgeMethod.AnonymousClass1.invoke(java.lang.Object):java.lang.Object");
            }
        });
    }
}
