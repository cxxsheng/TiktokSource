package X;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.timon.permission_keeper.PermissionKeeperBusinessService;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0g0G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1153090g0G extends AbstractC1153100g0H {
    public CompletionBlock<InterfaceC1153080g0F> d;
    public Lifecycle.Event e;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(final IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) throws Resources.NotFoundException {
        ComponentActivity componentActivity;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
            return;
        }
        GenericLifecycleObserver genericLifecycleObserver = new GenericLifecycleObserver() { // from class: X.0g0E
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                ComponentActivity componentActivity2;
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                C1153090g0G c1153090g0G = this.a;
                IBDXBridgeContext iBDXBridgeContext = bridgeContext;
                Lifecycle.Event event2 = Lifecycle.Event.ON_RESUME;
                if (event != event2 && event != Lifecycle.Event.ON_PAUSE) {
                    return;
                }
                if (c1153090g0G.e == Lifecycle.Event.ON_PAUSE && event == event2) {
                    c1153090g0G.e = null;
                    Activity ownerActivity2 = iBDXBridgeContext.getOwnerActivity();
                    if (ownerActivity2 == null) {
                        CompletionBlock<InterfaceC1153080g0F> completionBlock = c1153090g0G.d;
                        if (completionBlock != null) {
                            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "Context not provided in host", null, 4, null);
                            return;
                        }
                        return;
                    }
                    if ((ownerActivity2 instanceof FragmentActivity) && (componentActivity2 = (ComponentActivity) ownerActivity2) != null) {
                        componentActivity2.getLifecycle().removeObserver(this);
                    }
                    SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
                    if (companion.isLocationEnabled()) {
                        CompletionBlock<InterfaceC1153080g0F> completionBlock2 = c1153090g0G.d;
                        if (completionBlock2 != null) {
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1153080g0F.class));
                            ((InterfaceC1153080g0F) xBaseModelCreateXModel).setStatus("permitted");
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }
                        c1153090g0G.d = null;
                        return;
                    }
                    if (!companion.isLocationServiceEnabled()) {
                        CompletionBlock<InterfaceC1153080g0F> completionBlock3 = c1153090g0G.d;
                        if (completionBlock3 != null) {
                            XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1153080g0F.class));
                            ((InterfaceC1153080g0F) xBaseModelCreateXModel2).setStatus("restricted");
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock3, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                        }
                        c1153090g0G.d = null;
                        return;
                    }
                    CompletionBlock<InterfaceC1153080g0F> completionBlock4 = c1153090g0G.d;
                    if (completionBlock4 != null) {
                        XBaseModel xBaseModelCreateXModel3 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1153080g0F.class));
                        ((InterfaceC1153080g0F) xBaseModelCreateXModel3).setStatus("denied");
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock4, (XBaseResultModel) xBaseModelCreateXModel3, null, 2, null);
                    }
                    c1153090g0G.d = null;
                    return;
                }
                c1153090g0G.e = event;
            }
        };
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        if (companion.isLocationEnabled()) {
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1153080g0F.class));
            ((InterfaceC1153080g0F) xBaseModelCreateXModel).setStatus("permitted");
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            return;
        }
        this.d = callback;
        if ((ownerActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) ownerActivity) != null) {
            componentActivity.getLifecycle().addObserver(genericLifecycleObserver);
        }
        if (!companion.isLocationServiceEnabled()) {
            Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
            intent.addFlags(268435456);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(ownerActivity, intent);
        } else {
            if (PermissionKeeperBusinessService.LIZ().isEnable()) {
                Intent intentLIZIZ = PermissionKeeperBusinessService.LIZ().LIZIZ();
                if (intentLIZIZ != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(ownerActivity, intentLIZIZ);
                    return;
                } else {
                    C0HDC.LIZIZ.getClass();
                    C0HDC.LJFF(ownerActivity);
                    return;
                }
            }
            C0HDC.LIZIZ.getClass();
            C0HDC.LJFF(ownerActivity);
        }
    }
}
